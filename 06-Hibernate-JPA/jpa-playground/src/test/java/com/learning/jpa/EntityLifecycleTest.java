package com.learning.jpa;

import com.learning.jpa.entity.Book;
import com.learning.jpa.entity.Genre;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Entity states: TRANSIENT → (persist) → MANAGED → (detach/clear/close) → DETACHED → (merge) → MANAGED
 *                MANAGED → (remove) → REMOVED
 * plus the persistence context (first-level cache) and dirty checking.
 * Each @DataJpaTest method runs inside one transaction = one persistence context.
 */
@DataJpaTest
class EntityLifecycleTest {

    @Autowired EntityManager em;
    @Autowired EntityManagerFactory emf;
    SqlCounter sql;

    @BeforeEach
    void setUp() { sql = new SqlCounter(emf); }

    private Long saveBookAndStartFresh(String title) {
        Book book = new Book(title, new BigDecimal("500"), Genre.TECH);
        em.persist(book);
        em.flush();          // send the INSERT now
        em.clear();          // empty the persistence context (like starting a new request)
        sql.reset();
        return book.getId();
    }

    @Test
    void persistMovesTransientEntityToManagedAndAssignsId() {
        Book book = new Book("Clean Code", new BigDecimal("450"), Genre.TECH);   // TRANSIENT: plain Java object
        assertThat(book.getId()).isNull();
        assertThat(em.contains(book)).isFalse();

        em.persist(book);                                                         // MANAGED

        assertThat(em.contains(book)).isTrue();
        assertThat(book.getId()).isNotNull();   // IDENTITY strategy inserts immediately to get the id
    }

    @Test
    void firstLevelCacheReturnsSameInstanceWithoutASecondQuery() {
        Long id = saveBookAndStartFresh("Refactoring");

        Book first = em.find(Book.class, id);     // SELECT runs
        Book second = em.find(Book.class, id);    // served from the persistence context, no SQL

        assertThat(sql.statements()).isEqualTo(1);
        assertThat(first).isSameAs(second);       // same object, not just equal
    }

    @Test
    void dirtyCheckingSavesChangesWithoutCallingSave() {
        Long id = saveBookAndStartFresh("Old Title");

        Book book = em.find(Book.class, id);
        book.setTitle("New Title");               // just change the managed object...
        em.flush();                               // ...Hibernate compares it with its snapshot and runs UPDATE

        assertThat(sql.updates()).isEqualTo(1);
        em.clear();
        assertThat(em.find(Book.class, id).getTitle()).isEqualTo("New Title");
    }

    @Test
    void changesToDetachedEntityAreNotSaved() {
        Long id = saveBookAndStartFresh("Original");

        Book book = em.find(Book.class, id);
        em.detach(book);                          // DETACHED: no longer tracked
        book.setTitle("Lost Change");
        em.flush();

        assertThat(sql.updates()).isZero();
        em.clear();
        assertThat(em.find(Book.class, id).getTitle()).isEqualTo("Original");
    }

    @Test
    void mergeCopiesDetachedStateIntoAManagedInstance() {
        Long id = saveBookAndStartFresh("Before Merge");

        Book detached = em.find(Book.class, id);
        em.detach(detached);
        detached.setTitle("After Merge");

        Book managed = em.merge(detached);        // returns a DIFFERENT, managed instance
        em.flush();

        assertThat(managed).isNotSameAs(detached);
        assertThat(em.contains(managed)).isTrue();
        assertThat(em.contains(detached)).isFalse();
        assertThat(sql.updates()).isEqualTo(1);
    }

    @Test
    void removeDeletesTheRowAtFlush() {
        Long id = saveBookAndStartFresh("To Delete");

        Book book = em.find(Book.class, id);
        em.remove(book);                          // REMOVED (DELETE runs at flush/commit)
        em.flush();

        assertThat(sql.deletes()).isEqualTo(1);
        assertThat(em.find(Book.class, id)).isNull();
    }
}
