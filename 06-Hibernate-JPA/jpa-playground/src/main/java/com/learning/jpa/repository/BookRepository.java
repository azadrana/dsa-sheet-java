package com.learning.jpa.repository;

import com.learning.jpa.entity.Book;
import com.learning.jpa.entity.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Derived query
    List<Book> findByGenreAndPriceLessThanOrderByPriceAsc(Genre genre, BigDecimal maxPrice);

    // Derived query across a relationship (author.name) with paging
    Page<Book> findByAuthorName(String authorName, Pageable pageable);

    // JPQL with a join and named parameter
    @Query("SELECT b FROM Book b JOIN b.tags t WHERE t.name = :tag")
    List<Book> findByTag(@Param("tag") String tag);

    // JPQL constructor expression -> DTO projection
    @Query("SELECT new com.learning.jpa.repository.BookSummary(b.title, a.name, b.price) " +
           "FROM Book b JOIN b.author a ORDER BY b.price DESC")
    List<BookSummary> findSummaries();

    // Aggregation
    @Query("SELECT b.genre, COUNT(b), AVG(b.price) FROM Book b GROUP BY b.genre ORDER BY b.genre")
    List<Object[]> statsByGenre();

    // Native SQL (table and column names)
    @Query(value = "SELECT * FROM book WHERE price > :minPrice", nativeQuery = true)
    List<Book> findExpensiveNative(@Param("minPrice") BigDecimal minPrice);

    // Bulk update: runs directly in the DB, bypasses the persistence context
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Book b SET b.price = b.price * :factor WHERE b.genre = :genre")
    int applyPriceFactor(@Param("genre") Genre genre, @Param("factor") BigDecimal factor);
}
