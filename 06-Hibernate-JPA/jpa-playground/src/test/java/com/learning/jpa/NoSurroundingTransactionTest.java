package com.learning.jpa;

import com.learning.jpa.entity.Author;
import com.learning.jpa.entity.Book;
import com.learning.jpa.entity.Genre;
import com.learning.jpa.repository.AuthorRepository;
import com.learning.jpa.repository.BookRepository;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * These tests run WITHOUT a surrounding test transaction, so every repository call commits
 * on its own and returned entities are DETACHED, just like in a real web request
 * with open-in-view=false.
 */
@DataJpaTest
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class NoSurroundingTransactionTest {

    @Autowired AuthorRepository authors;
    @Autowired BookRepository books;

    @AfterEach
    void cleanUp() {
        authors.deleteAll();                     // data is really committed, so clean it up
        books.deleteAll();
    }

    private Long saveAuthorWithOneBook() {
        Author author = new Author("Herbert Schildt");
        author.addBook(new Book("Java: The Complete Reference", new BigDecimal("900"), Genre.TECH));
        return authors.save(author).getId();
    }

    @Test
    void lazyCollectionOutsideTransactionThrowsLazyInitializationException() {
        Long id = saveAuthorWithOneBook();
        Author detached = authors.findById(id).orElseThrow();   // session closed after this call

        assertThatThrownBy(() -> detached.getBooks().size())
                .isInstanceOf(LazyInitializationException.class);
    }

    @Test
    void fetchingTheCollectionUpFrontAvoidsTheException() {
        saveAuthorWithOneBook();
        Author withBooks = authors.findAllWithBooks().get(0);    // JOIN FETCH while the session was open

        assertThat(withBooks.getBooks()).hasSize(1);             // already loaded, no session needed
    }

    @Test
    void optimisticLockingRejectsAStaleUpdate() {
        Long authorId = saveAuthorWithOneBook();
        Long bookId = authors.findAllWithBooks().get(0).getBooks().get(0).getId();

        Book userA = books.findById(bookId).orElseThrow();      // both users read version 0
        Book userB = books.findById(bookId).orElseThrow();

        userA.setPrice(new BigDecimal("850"));
        books.save(userA);                                       // version 0 → 1

        userB.setPrice(new BigDecimal("950"));                   // still thinks it's version 0
        assertThatThrownBy(() -> books.save(userB))
                .isInstanceOf(ObjectOptimisticLockingFailureException.class);

        Book current = books.findById(bookId).orElseThrow();
        assertThat(current.getPrice()).isEqualByComparingTo("850");
        assertThat(current.getVersion()).isEqualTo(1);
        assertThat(authorId).isNotNull();
    }
}
