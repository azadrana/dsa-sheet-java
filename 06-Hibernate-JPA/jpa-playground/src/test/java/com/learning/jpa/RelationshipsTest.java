package com.learning.jpa;

import com.learning.jpa.entity.*;
import com.learning.jpa.repository.AuthorRepository;
import com.learning.jpa.repository.BookRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/** One-to-one, one-to-many / many-to-one, many-to-many, cascade, orphanRemoval, owning side. */
@DataJpaTest
class RelationshipsTest {

    @Autowired AuthorRepository authors;
    @Autowired BookRepository books;
    @Autowired EntityManager em;
    @Autowired EntityManagerFactory emf;
    SqlCounter sql;

    @BeforeEach
    void setUp() { sql = new SqlCounter(emf); sql.reset(); }

    @Test
    void cascadeAllPersistsAuthorWithProfileAndBooks() {
        Author author = new Author("Robert Martin");
        author.setProfile(new AuthorProfile("Uncle Bob"));
        author.addBook(new Book("Clean Code", new BigDecimal("450"), Genre.TECH));
        author.addBook(new Book("Clean Architecture", new BigDecimal("520"), Genre.TECH));

        authors.save(author);                     // ONE save call...
        em.flush();

        assertThat(sql.inserts()).isEqualTo(4);   // ...4 rows: profile + author + 2 books
    }

    @Test
    void orphanRemovalDeletesBookRemovedFromTheCollection() {
        Author author = new Author("Martin Fowler");
        Book refactoring = new Book("Refactoring", new BigDecimal("600"), Genre.TECH);
        author.addBook(refactoring);
        author.addBook(new Book("UML Distilled", new BigDecimal("300"), Genre.TECH));
        authors.save(author);
        em.flush();
        sql.reset();

        author.removeBook(refactoring);           // only removed from the Java list
        em.flush();

        assertThat(sql.deletes()).isEqualTo(1);   // orphanRemoval turned it into a DELETE
        assertThat(books.count()).isEqualTo(1);
    }

    @Test
    void onlyTheOwningSideIsWrittenToTheDatabase() {
        Author author = new Author("Kent Beck");
        Book book = new Book("TDD by Example", new BigDecimal("400"), Genre.TECH);
        author.getBooks().add(book);              // WRONG: sets only the inverse side (mappedBy)
        authors.save(author);                     // the book is inserted by cascade...
        em.flush();
        em.clear();

        Book reloaded = books.findById(book.getId()).orElseThrow();
        assertThat(reloaded.getAuthor()).isNull(); // ...but author_id is NULL: Book.author owns the FK
        // Fix: always use author.addBook(book), which sets both sides.
    }

    @Test
    void manyToManyIsStoredInAJoinTable() {
        Tag java = new Tag("java");
        Tag bestseller = new Tag("bestseller");
        em.persist(java);
        em.persist(bestseller);

        Book effectiveJava = new Book("Effective Java", new BigDecimal("700"), Genre.TECH);
        effectiveJava.getTags().add(java);
        effectiveJava.getTags().add(bestseller);
        Book jcip = new Book("Java Concurrency in Practice", new BigDecimal("650"), Genre.TECH);
        jcip.getTags().add(java);
        books.save(effectiveJava);
        books.save(jcip);
        em.flush();
        em.clear();

        assertThat(books.findByTag("java")).hasSize(2);           // rows in book_tags
        assertThat(books.findByTag("bestseller")).extracting(Book::getTitle).containsExactly("Effective Java");
    }

    @Test
    void deletingAuthorCascadesToBooks() {
        Author author = new Author("Joshua Bloch");
        author.addBook(new Book("Effective Java", new BigDecimal("700"), Genre.TECH));
        authors.save(author);
        em.flush();

        authors.delete(author);
        em.flush();

        assertThat(books.count()).isZero();
    }
}
