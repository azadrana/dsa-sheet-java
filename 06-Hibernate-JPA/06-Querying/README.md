# 06 · Querying

Code: [`BookRepository`](../jpa-playground/src/main/java/com/learning/jpa/repository/BookRepository.java) · Tests: [`QueryTest`](../jpa-playground/src/test/java/com/learning/jpa/QueryTest.java)

## Which tool when?
| Need | Use |
|---|---|
| Simple filters (1–3 conditions) | **Derived query methods** `findByGenreAndPriceLessThan` |
| Joins, aggregation, readable custom query | **JPQL** with `@Query` |
| Only some columns, read-only | **DTO / interface projection** |
| DB-specific features (window functions, JSON, hints) | **Native query** |
| Filters built at runtime (search screens) | **Criteria API** / Spring Data `Specification` / Querydsl |
| Mass update/delete | **`@Modifying` bulk query** |

## 1. Derived queries
Spring parses the method name:
```java
List<Book> findByGenreAndPriceLessThanOrderByPriceAsc(Genre genre, BigDecimal max);
Page<Book> findByAuthorName(String name, Pageable pageable);   // follows relation: book.author.name
boolean existsByTitle(String title);
long countByGenre(Genre genre);
List<Book> findTop3ByOrderByPriceDesc();
```
Keywords: `And, Or, Between, LessThan, GreaterThanEqual, Like, Containing, StartingWith, In, IsNull, OrderBy, Top/First, Distinct, IgnoreCase`.
Downside: long names become unreadable → switch to `@Query`.

## 2. JPQL (Java Persistence Query Language)
SQL-like, but uses **entity and field names**, not table and column names.
```java
@Query("select b from Book b join b.tags t where t.name = :tag")
List<Book> findByTag(@Param("tag") String tag);
```

## 3. Projections
```java
// Constructor expression → record DTO
@Query("select new com.learning.jpa.repository.BookSummary(b.title, a.name, b.price) " +
       "from Book b join b.author a order by b.price desc")
List<BookSummary> findSummaries();

// Interface projection: Spring creates the implementation
interface TitleOnly { String getTitle(); }
List<TitleOnly> findByGenre(Genre genre);
```
Projections are faster (fewer columns, no dirty-checking snapshot) and safe (no lazy loading).

## 4. Aggregation
```java
@Query("select b.genre, count(b), avg(b.price) from Book b group by b.genre order by b.genre")
List<Object[]> statsByGenre();
```

## 5. Native SQL
```java
@Query(value = "select * from book where price > :min", nativeQuery = true)
List<Book> findExpensiveNative(@Param("min") BigDecimal min);
```
Uses real table and column names. Not portable between databases.

## 6. Criteria API (dynamic, type-safe)
```java
CriteriaBuilder cb = em.getCriteriaBuilder();
CriteriaQuery<Book> q = cb.createQuery(Book.class);
Root<Book> book = q.from(Book.class);
q.select(book).where(cb.greaterThan(book.get("price"), new BigDecimal("250")));
List<Book> result = em.createQuery(q).getResultList();
```
In Spring Data, wrap this into `Specification<Book>` and extend `JpaSpecificationExecutor<Book>`, then combine filters with `.and()`.

## 7. Bulk update / delete
```java
@Modifying(clearAutomatically = true)
@Query("update Book b set b.price = b.price * :factor where b.genre = :genre")
int applyPriceFactor(@Param("genre") Genre genre, @Param("factor") BigDecimal factor);
```
- Runs **directly in the DB**: one statement for many rows, but it **skips** the persistence context, `@Version`, lifecycle callbacks and cascades.
- `clearAutomatically = true` clears the persistence context so you don't read stale objects afterwards.
- Needs a transaction.

## 8. Pagination and sorting
```java
Page<Book> page = repo.findByAuthorName("George Orwell", PageRequest.of(0, 10, Sort.by("title")));
page.getContent(); page.getTotalElements(); page.getTotalPages();
```
`Page` runs an extra COUNT query. Use `Slice` when you only need "is there a next page?".

## SQL injection
Always use parameters (`:name`, `?1`). **Never** concatenate user input into JPQL/SQL strings.

## Quick revision
- Derived → simple. JPQL → entity names, joins. Native → table names, DB features.
- DTO projections for read screens. Criteria/Specification for dynamic filters.
- Bulk `@Modifying` skips the persistence context → clear it.
- Page = data + count query. Slice = no count.
