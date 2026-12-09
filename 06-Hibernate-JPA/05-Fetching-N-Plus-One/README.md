# 05 · Fetching Strategies and the N+1 Problem

Tests: [`NPlusOneTest`](../jpa-playground/src/test/java/com/learning/jpa/NPlusOneTest.java) and
[`NoSurroundingTransactionTest`](../jpa-playground/src/test/java/com/learning/jpa/NoSurroundingTransactionTest.java). The tests **count SQL statements** with Hibernate Statistics ([`SqlCounter`](../jpa-playground/src/test/java/com/learning/jpa/SqlCounter.java)).

## LAZY vs EAGER
| | LAZY | EAGER |
|---|---|---|
| When loaded | On first access | Immediately with the parent |
| Default for | `@OneToMany`, `@ManyToMany` | `@ManyToOne`, `@OneToOne` |
| Risk | N+1, LazyInitializationException | Loads too much, hidden N+1 for queries |

**Best practice:** make everything LAZY, then decide per use case what to fetch (JOIN FETCH / EntityGraph / DTO).

A lazy `@ManyToOne` is a **proxy**: a subclass placeholder with only the id. The first real getter call triggers a SELECT (`lazyManyToOneIsAProxyUntilYouUseIt`).

## The N+1 problem
```java
List<Author> authors = authorRepository.findAll();      // 1 query
for (Author a : authors) {
    a.getBooks().size();                                // 1 query PER author → N queries
}
```
With 3 authors: **4** statements (verified in the test). With 1,000 authors: 1,001. That's the classic performance bug in JPA apps.

> Real-life example: N+1 is like going to the shop once for a list of 10 items and then going back 10 more times, once per item, to buy them.

## Fixes
### 1. JOIN FETCH (JPQL)
```java
@Query("select distinct a from Author a left join fetch a.books")
List<Author> findAllWithBooks();          // 1 query
```
`distinct` removes duplicate Author rows created by the join (Hibernate 6 does this automatically for entities, but writing it makes the intent clear).

### 2. @EntityGraph (no JPQL needed)
```java
@EntityGraph(attributePaths = "books")
@Query("select a from Author a")
List<Author> findAllWithBooksGraph();    // 1 query
```

### 3. Batch fetching
`@BatchSize(size = 50)` on the collection or `spring.jpa.properties.hibernate.default_batch_fetch_size=50`.
It loads lazy collections for 50 parents at once with `WHERE author_id IN (...)`. N+1 becomes 1 + N/50.

### 4. DTO projection
Select only the columns you need (`new BookSummary(b.title, a.name, b.price)`). No entities, no lazy loading. Best for read-only screens.

### Limits of JOIN FETCH
- Fetching **two `List` collections** at once → `MultipleBagFetchException`. Use `Set`, or fetch them in two queries.
- JOIN FETCH + **pagination** on a collection → Hibernate pages in memory (warning HHH90003004). Page the parent ids first, then fetch.

## LazyInitializationException
Thrown when you touch a lazy relation **after** the persistence context is closed (the entity is detached).
```
could not initialize proxy - no Session
```
Fixes (good → bad):
1. Fetch what you need inside the transaction (JOIN FETCH / EntityGraph / DTO). ✅
2. Do the work inside a `@Transactional` service method. ✅
3. `Hibernate.initialize(entity.getBooks())` inside the transaction. OK.
4. Open-in-view = true or `enable_lazy_load_no_trans`. ❌ hides the problem.
5. Switch to EAGER. ❌ makes every query heavier.

## How to detect N+1
- `spring.jpa.show-sql=true` or `logging.level.org.hibernate.SQL=debug` and watch for repeated SELECTs.
- `hibernate.generate_statistics=true` (enabled in this project) and check the statement counts.
- Tools: Hypersistence Optimizer, datasource-proxy, APM tools in production.

## Quick revision
- Default everything to LAZY.
- N+1 = 1 parent query + N child queries. Fix with JOIN FETCH, EntityGraph, batch size, or DTOs.
- LazyInitializationException = lazy access after the session closed → fetch inside the transaction.
