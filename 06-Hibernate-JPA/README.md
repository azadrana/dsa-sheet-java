# 06 · Hibernate & JPA

Learn how Java objects are saved to a relational database, from basic mapping to performance tuning.
Every concept is backed by a passing test in [`jpa-playground`](jpa-playground/).

## Study order
| # | Lesson | You will learn |
|---|---|---|
| 01 | [ORM, JPA, Hibernate basics](01-ORM-JPA-Hibernate-Basics/) | JPA vs Hibernate vs Spring Data, EntityManager, ddl-auto |
| 02 | [Entity mapping](02-Entity-Mapping/) | @Entity, ids, enums, embeddables, inheritance, equals/hashCode |
| 03 | [Relationships](03-Relationships/) | 1-1, 1-N, N-1, N-N, owning side, cascade, orphanRemoval |
| 04 | [Lifecycle & persistence context](04-Entity-Lifecycle-Persistence-Context/) | entity states, first-level cache, dirty checking, flush, merge |
| 05 | [Fetching & N+1](05-Fetching-N-Plus-One/) | LAZY/EAGER, proxies, N+1 fixes, LazyInitializationException |
| 06 | [Querying](06-Querying/) | derived queries, JPQL, projections, native, Criteria, bulk updates, paging |
| 07 | [Caching, locking, performance](07-Caching-Locking-Performance/) | L2 cache, optimistic/pessimistic locking, batching, checklist |
| 08 | [Interview questions](08-Interview-Questions/) | 50 short Q&A for revision |

## Run the playground
```bash
cd jpa-playground
./mvnw verify
```

## 1-minute revision
- JPA = spec, Hibernate = implementation, Spring Data = repositories.
- Owning side has the FK; `mappedBy` is the mirror. Sync both sides with helper methods.
- Managed entities are dirty-checked: change the object and the UPDATE happens at flush.
- Make everything LAZY; kill N+1 with JOIN FETCH / EntityGraph / batch size / DTOs.
- `@Version` for optimistic locking; `PESSIMISTIC_WRITE` for hot rows.
- Production: `ddl-auto=validate` + Flyway, `open-in-view=false`, `readOnly` transactions.
