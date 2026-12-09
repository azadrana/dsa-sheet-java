# 07 · Caching, Locking and Performance

## Caching levels
| | First-level cache | Second-level cache (L2) | Query cache |
|---|---|---|---|
| Scope | One `EntityManager` (transaction) | Whole application (`SessionFactory`) | Whole application |
| Default | Always on | **Off** | **Off** |
| Stores | Entity objects | Entity data by id (dehydrated) | Ids returned by a query |
| Provider | Built in | Ehcache, Caffeine (JCache), Infinispan, Hazelcast | same |

Enable L2 for **read-mostly** data (countries, categories, config):
```properties
spring.jpa.properties.hibernate.cache.use_second_level_cache=true
spring.jpa.properties.hibernate.cache.region.factory_class=jcache
```
```java
@Entity @Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Country { ... }
```
Cache strategies: `READ_ONLY` (never changes), `NONSTRICT_READ_WRITE`, `READ_WRITE` (soft locks), `TRANSACTIONAL`.
In multi-instance deployments, a local L2 cache can serve stale data → use a distributed cache, or cache at the service level (Spring `@Cacheable` + Redis).

## Locking: two users edit the same row
> Real-life example: two people book the last train seat at the same moment. Without locking, both get "success" (a **lost update**).

### Optimistic locking (`@Version`), the default choice
```java
@Version
private int version;
```
- Every UPDATE becomes `update book set ..., version = 1 where id = ? and version = 0`.
- If 0 rows are updated, someone changed it first → `OptimisticLockException`
  (Spring: `ObjectOptimisticLockingFailureException`). See the test `optimisticLockingRejectsAStaleUpdate`.
- No DB locks are held, which makes it great for web apps with low conflict.
- Handle it: show "data changed, reload" or retry.

### Pessimistic locking, for high conflict or must-not-fail cases
```java
@Lock(LockModeType.PESSIMISTIC_WRITE)            // SELECT ... FOR UPDATE
@Query("select s from Seat s where s.id = :id")
Optional<Seat> findForUpdate(@Param("id") Long id);
```
- Holds a DB row lock until the transaction ends. Others wait.
- Risk: deadlocks and lower throughput. Keep transactions short and set lock timeouts.

| | Optimistic | Pessimistic |
|---|---|---|
| How | Version check at update | DB lock at read |
| Conflicts | Detected at commit | Prevented |
| Best for | Read-heavy, rare conflicts | Hot rows (inventory, wallet balance) |

## Performance checklist
1. **Everything LAZY** and fetch per use case (lesson 05). Watch for N+1.
2. **DTO projections** for read-only screens.
3. **`@Transactional(readOnly = true)`** on read services: skips dirty-checking snapshots and flush.
4. **JDBC batching** for many inserts/updates:
   ```properties
   spring.jpa.properties.hibernate.jdbc.batch_size=50
   spring.jpa.properties.hibernate.order_inserts=true
   spring.jpa.properties.hibernate.order_updates=true
   ```
   Doesn't work with `IDENTITY` ids for inserts → use `SEQUENCE`.
5. In long batch loops: `flush()` + `clear()` every N items.
6. **Bulk JPQL** (`@Modifying`) for mass updates instead of loading entities.
7. **Indexes** on FK and filter columns (`@Table(indexes = ...)` or migrations).
8. **Pagination** for lists, never `findAll()` on big tables.
9. Connection pool (HikariCP, the Spring Boot default): tune `maximum-pool-size`.
10. Measure: SQL logs, `generate_statistics`, slow query log, `EXPLAIN`.

## Transactions recap (`@Transactional`)
- Put it on the **service layer**.
- Works through a proxy: **self-invocation** (`this.method()`) and `private` methods bypass it.
- Rolls back on unchecked exceptions by default. For checked ones, use `rollbackFor = Exception.class`.
- Propagation: `REQUIRED` (default, join or create), `REQUIRES_NEW` (suspend and start new, e.g. audit log), `NESTED`, `SUPPORTS`, `NOT_SUPPORTED`, `MANDATORY`, `NEVER`.

## Quick revision
- L1 cache: per transaction, always on. L2: app-wide, opt-in, for read-mostly entities.
- `@Version` = optimistic (detect conflicts). `PESSIMISTIC_WRITE` = `FOR UPDATE` (prevent).
- Performance: LAZY + fetch plans, DTOs, readOnly, batching with SEQUENCE, flush/clear, bulk queries, indexes, pagination.
