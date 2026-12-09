# 04 - Data Access & Transactions (Spring Data JPA, @Transactional)

> How Spring Boot talks to a database, and how `@Transactional` keeps data consistent.
> JPA/Hibernate internals (mappings, relationships, N+1, caching) are covered in depth in
> [06-Hibernate-JPA](../../06-Hibernate-JPA/).

## 1. The stack

```
Your code → Spring Data JPA repository (interface) → JPA API → Hibernate (implementation)
          → JDBC → HikariCP connection pool → Database
```

## 2. Spring Data JPA repositories

```java
public interface StudentRepository extends JpaRepository<Student, Long> { }
```
You write only the interface; Spring generates the implementation at runtime.

| Interface | Gives you |
|-----------|-----------|
| `CrudRepository` | save, findById, findAll, delete, count, existsById |
| `PagingAndSortingRepository` | findAll(Pageable), findAll(Sort) |
| **`JpaRepository`** | all of the above + flush, saveAndFlush, deleteAllInBatch, returns `List` |

### Query methods: 4 ways

```java
// 1. Derived from the method name
List<Student> findByCourseAndAgeGreaterThan(String course, int age);
Optional<Student> findByEmail(String email);
List<Student> findTop3ByOrderByAgeDesc();
boolean existsByEmail(String email);
long countByCourse(String course);

// 2. JPQL (entity/field names)
@Query("SELECT s FROM Student s WHERE s.age BETWEEN :min AND :max")
List<Student> findByAgeRange(@Param("min") int min, @Param("max") int max);

// 3. Native SQL (table/column names)
@Query(value = "SELECT * FROM students WHERE created_at > NOW() - INTERVAL '7 days'", nativeQuery = true)
List<Student> findRecent();

// 4. Updates
@Modifying
@Query("UPDATE Student s SET s.course = :course WHERE s.id = :id")
int updateCourse(@Param("id") Long id, @Param("course") String course);   // needs @Transactional
```
Also available: **Specifications** / Criteria API for dynamic filters, **projections** (interfaces or DTOs with only some
columns), and `@EntityGraph` to fetch relations in one query.

### Pagination
```java
Page<Student> page = repository.findAll(PageRequest.of(0, 10, Sort.by("name").descending()));
page.getContent(); page.getTotalElements(); page.getTotalPages();
```
`Slice` skips the extra count query when you only need "is there a next page?".

## 3. Configuration

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/school
    username: ${DB_USER}
    password: ${DB_PASSWORD}
    hikari:
      maximum-pool-size: 10
  jpa:
    hibernate:
      ddl-auto: validate      # none | validate | update | create | create-drop
    show-sql: false
    open-in-view: false
```
`ddl-auto`: `update`/`create` are fine for learning. In production use **Flyway/Liquibase** migrations + `validate`.

## 4. Transactions

A transaction groups operations so that **all succeed or all fail** (ACID; details in [07-SQL](../../07-SQL/)).

```java
@Service
public class TransferService {
    @Transactional
    public void transfer(Long from, Long to, BigDecimal amount) {
        accountRepo.debit(from, amount);
        accountRepo.credit(to, amount);      // if this throws → the debit is rolled back too
    }
}
```

### How `@Transactional` works
Spring wraps the bean in a **proxy**. The proxy opens a transaction, calls your method, then commits or rolls back.

```
caller → [proxy: begin tx] → your method → [proxy: commit / rollback]
```

### Pitfalls (asked a lot)

1. **Self-invocation**: calling a `@Transactional` method from **another method in the same class** bypasses
   the proxy, so no transaction starts. Move it to another bean.
2. **Rollback rules**: by default, rollback only on **unchecked** exceptions (`RuntimeException`, `Error`).
   Checked exceptions **commit**! Use `@Transactional(rollbackFor = Exception.class)` if needed.
3. **Only public methods** are proxied in the classic setup.
4. Catching the exception inside the method means no rollback, because the proxy never sees it.
5. `readOnly = true` for queries: an optimization hint (no dirty checking, possible read replica routing).

### Propagation (what happens when a transactional method calls another)

| Propagation | Behaviour |
|-------------|-----------|
| **REQUIRED** (default) | join the existing transaction, or start a new one |
| **REQUIRES_NEW** | always start a new one; suspend the outer (audit logs that must persist even if the outer fails) |
| NESTED | savepoint inside the outer transaction |
| SUPPORTS | join if one exists, else run without |
| MANDATORY | must already be in a transaction, else exception |
| NOT_SUPPORTED | run without a transaction (suspend the outer) |
| NEVER | exception if a transaction exists |

### Isolation levels
`@Transactional(isolation = Isolation.READ_COMMITTED)`: READ_UNCOMMITTED, READ_COMMITTED (default in
PostgreSQL/Oracle), REPEATABLE_READ (default in MySQL InnoDB), SERIALIZABLE.
What each one prevents (dirty reads, non-repeatable reads, phantoms) is in [07-SQL](../../07-SQL/).

### Locking
- **Optimistic**: a `@Version` column; an update fails with `OptimisticLockException` if someone else changed the row first.
  Best for low contention.
- **Pessimistic**: `@Lock(LockModeType.PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE`. For high contention (seat booking).

## 5. Interview questions

1. **CrudRepository vs JpaRepository?** JpaRepository adds paging/sorting, flush and batch operations.
2. **How do derived queries work?** Spring parses the method name (`findBy`, `And`, `GreaterThan`, `OrderBy`) into JPQL.
3. **JPQL vs native query?** Entity-based and portable vs raw SQL with DB-specific features.
4. **How does `@Transactional` work internally?** An AOP proxy begins/commits/rolls back around the method using a PlatformTransactionManager.
5. **Why doesn't `@Transactional` work when called from the same class?** Self-invocation skips the proxy.
6. **Which exceptions cause rollback?** Unchecked ones by default; configure `rollbackFor` for checked ones.
7. **REQUIRED vs REQUIRES_NEW?** Join the existing transaction vs always start a separate one.
8. **Optimistic vs pessimistic locking?** Version check at commit vs DB row lock up front.
9. **What does `ddl-auto` do? What do you use in production?** Schema generation. In production use Flyway/Liquibase + validate.
10. **What is `open-in-view` and why disable it?** It keeps the Hibernate session open through the web layer, which hides lazy-loading problems and holds connections longer.

## 6. Quick revision

- JpaRepository + derived queries / `@Query` / native / `@Modifying`.
- Pageable for lists. Flyway + `ddl-auto=validate` in production.
- `@Transactional` = proxy; self-invocation breaks it; rolls back on unchecked exceptions only.
- REQUIRED (default) vs REQUIRES_NEW. Optimistic `@Version` vs pessimistic lock.
