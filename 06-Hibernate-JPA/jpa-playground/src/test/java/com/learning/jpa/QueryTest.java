package com.learning.jpa;

import com.learning.jpa.entity.Author;
import com.learning.jpa.entity.Book;
import com.learning.jpa.entity.Genre;
import com.learning.jpa.repository.AuthorRepository;
import com.learning.jpa.repository.BookRepository;
import com.learning.jpa.repository.BookSummary;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Derived queries, JPQL, DTO projections, aggregation, native SQL, Criteria API, paging, bulk updates. */
@DataJpaTest
class QueryTest {

    @Autowired AuthorRepository authors;
    @Autowired BookRepository books;
    @Autowired EntityManager em;

    @BeforeEach
    void setUp() {
        Author orwell = new Author("George Orwell");
        orwell.addBook(new Book("1984", new BigDecimal("300"), Genre.FICTION));
        orwell.addBook(new Book("Animal Farm", new BigDecimal("150"), Genre.FICTION));
        Author harari = new Author("Yuval Harari");
        harari.addBook(new Book("Sapiens", new BigDecimal("500"), Genre.HISTORY));
        Author hawking = new Author("Stephen Hawking");
        hawking.addBook(new Book("A Brief History of Time", new BigDecimal("400"), Genre.SCIENCE));
        authors.saveAll(List.of(orwell, harari, hawking));
        em.flush();
        em.clear();
    }

    @Test
    void derivedQueryFiltersAndSorts() {
        List<Book> cheapFiction = books.findByGenreAndPriceLessThanOrderByPriceAsc(Genre.FICTION, new BigDecimal("400"));
        assertThat(cheapFiction).extracting(Book::getTitle).containsExactly("Animal Farm", "1984");
    }

    @Test
    void derivedQueryAcrossARelationshipWithPaging() {
        Page<Book> page = books.findByAuthorName("George Orwell", PageRequest.of(0, 1, Sort.by("title")));
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getTotalPages()).isEqualTo(2);
        assertThat(page.getContent()).extracting(Book::getTitle).containsExactly("1984");
    }

    @Test
    void constructorExpressionReturnsDtoProjection() {
        List<BookSummary> summaries = books.findSummaries();
        assertThat(summaries.get(0)).isEqualTo(new BookSummary("Sapiens", "Yuval Harari", new BigDecimal("500.00")));
    }

    @Test
    void groupByAggregation() {
        List<Object[]> stats = books.statsByGenre();          // [genre, count, avgPrice]
        Object[] fiction = stats.get(0);
        assertThat(fiction[0]).isEqualTo(Genre.FICTION);
        assertThat(fiction[1]).isEqualTo(2L);
        assertThat(((Number) fiction[2]).doubleValue()).isEqualTo(225.0);
    }

    @Test
    void nativeQueryUsesTableAndColumnNames() {
        assertThat(books.findExpensiveNative(new BigDecimal("350"))).hasSize(2);   // Sapiens, Brief History
    }

    @Test
    void criteriaApiBuildsTypeSafeDynamicQueries() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        query.select(book).where(cb.greaterThan(book.get("price"), new BigDecimal("250")))
             .orderBy(cb.desc(book.get("price")));

        List<Book> result = em.createQuery(query).getResultList();
        assertThat(result).extracting(Book::getTitle).containsExactly("Sapiens", "A Brief History of Time", "1984");
    }

    @Test
    void bulkUpdateRunsInTheDatabaseAndClearsTheContext() {
        int updated = books.applyPriceFactor(Genre.FICTION, new BigDecimal("2"));
        assertThat(updated).isEqualTo(2);
        assertThat(books.findByGenreAndPriceLessThanOrderByPriceAsc(Genre.FICTION, new BigDecimal("1000")))
                .extracting(b -> b.getPrice().intValue()).containsExactly(300, 600);
    }
}
