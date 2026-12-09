package com.learning.jpa;

import com.learning.jpa.entity.Author;
import com.learning.jpa.entity.Book;
import com.learning.jpa.entity.Genre;
import com.learning.jpa.repository.AuthorRepository;
import com.learning.jpa.repository.BookRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The N+1 select problem: 1 query loads N parents, then accessing each parent's LAZY
 * collection fires 1 more query per parent → 1 + N queries. And how to fix it.
 */
@DataJpaTest
class NPlusOneTest {

    @Autowired AuthorRepository authors;
    @Autowired BookRepository books;
    @Autowired EntityManager em;
    @Autowired EntityManagerFactory emf;
    SqlCounter sql;

    @BeforeEach
    void setUp() {
        for (int i = 1; i <= 3; i++) {                        // 3 authors x 2 books
            Author author = new Author("Author " + i);
            author.addBook(new Book("Book " + i + "A", new BigDecimal("100"), Genre.FICTION));
            author.addBook(new Book("Book " + i + "B", new BigDecimal("200"), Genre.FICTION));
            authors.save(author);
        }
        em.flush();
        em.clear();
        sql = new SqlCounter(emf);
        sql.reset();
    }

    private int countBooks(List<Author> list) {
        return list.stream().mapToInt(a -> a.getBooks().size()).sum();   // touches every lazy collection
    }

    @Test
    void lazyCollectionsInALoopCauseNPlusOneQueries() {
        List<Author> list = authors.findAll();                // 1 query
        int total = countBooks(list);                         // + 1 query PER author

        assertThat(total).isEqualTo(6);
        assertThat(sql.statements()).isEqualTo(1 + 3);        // N+1 = 4 statements
    }

    @Test
    void joinFetchLoadsParentsAndChildrenInOneQuery() {
        List<Author> list = authors.findAllWithBooks();
        int total = countBooks(list);

        assertThat(list).hasSize(3);                          // DISTINCT removes duplicate parents
        assertThat(total).isEqualTo(6);
        assertThat(sql.statements()).isEqualTo(1);
    }

    @Test
    void entityGraphAlsoLoadsEverythingInOneQuery() {
        int total = countBooks(authors.findAllWithBooksGraph());

        assertThat(total).isEqualTo(6);
        assertThat(sql.statements()).isEqualTo(1);
    }

    @Test
    void lazyManyToOneIsAProxyUntilYouUseIt() {
        Book book = books.findAll().get(0);                   // 1 query (books only)
        Author author = book.getAuthor();

        assertThat(Hibernate.isInitialized(author)).isFalse();   // just a placeholder proxy
        assertThat(sql.statements()).isEqualTo(1);

        author.getName();                                     // first real access → SELECT author
        assertThat(Hibernate.isInitialized(author)).isTrue();
        assertThat(sql.statements()).isEqualTo(2);
    }
}
