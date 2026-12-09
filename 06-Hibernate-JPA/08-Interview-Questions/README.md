# 08 · Hibernate / JPA Interview Questions (50)

Short answers for revision. The lesson number is in brackets.

## Basics
1. **What is ORM?** Mapping Java objects to relational tables so you work with objects instead of hand-written JDBC. [01]
2. **JPA vs Hibernate?** JPA is a specification (interfaces and annotations). Hibernate is an implementation of it, with extra features. [01]
3. **JPA vs Spring Data JPA?** Spring Data JPA is an abstraction on top of JPA that generates repository implementations (`JpaRepository`, derived queries). [01]
4. **EntityManagerFactory vs EntityManager?** EMF is heavy, thread-safe, one per app. EM is light, not thread-safe, one per transaction, and holds the persistence context. [01]
5. **Session vs SessionFactory?** The Hibernate names for EntityManager and EntityManagerFactory. [01]
6. **What is a dialect?** A class that tells Hibernate how to generate SQL for a specific database. [01]
7. **ddl-auto values?** none, validate, update, create, create-drop. Production uses validate/none plus Flyway/Liquibase. [01]
8. **Requirements for an entity class?** `@Entity`, `@Id`, no-arg constructor (public/protected), not final, no final persistent methods. [02]
9. **Id generation strategies?** IDENTITY, SEQUENCE, TABLE, AUTO, UUID. SEQUENCE is best for batching. IDENTITY disables insert batching. [02]
10. **Why EnumType.STRING?** ORDINAL stores positions; reordering or inserting enum constants corrupts existing data. [02]
11. **@Transient?** The field is not persisted. [02]
12. **@Embeddable?** A value object whose fields are stored in the owning entity's table. [02]
13. **Inheritance strategies?** SINGLE_TABLE (fast, nullable columns), JOINED (normalized, joins), TABLE_PER_CLASS (unions), plus @MappedSuperclass (shared fields, no table). [02]
14. **How to write equals/hashCode for entities?** Use a business key, or id with a constant hashCode. Never include lazy relations. [02]

## Relationships
15. **Owning side?** The side with the foreign key (`@JoinColumn`). Only its changes are persisted. [03]
16. **What does mappedBy do?** Marks the inverse side and names the owning field, so no extra FK or join table is created. [03]
17. **Default fetch types?** ToOne = EAGER, ToMany = LAZY. [03]
18. **Cascade types?** PERSIST, MERGE, REMOVE, REFRESH, DETACH, ALL. [03]
19. **orphanRemoval vs CascadeType.REMOVE?** Both delete children when the parent is deleted. orphanRemoval also deletes a child removed from the collection. [03]
20. **Why helper methods like addBook()?** To keep both sides of a bidirectional association in sync. [03]
21. **Set or List for @ManyToMany?** Set. A List (bag) makes Hibernate delete and reinsert all join rows on change. [03]
22. **Many-to-many with extra columns?** Create an entity for the join table with two @ManyToOne. [03]
23. **Infinite recursion in JSON?** Bidirectional entities serialize each other. Return DTOs (or use @JsonIgnore/@JsonManagedReference). [03]

## Lifecycle and persistence context
24. **Entity states?** Transient, Managed, Detached, Removed. [04]
25. **What is the persistence context?** The set of managed entities in an EM, a first-level cache keyed by type + id. [04]
26. **First-level cache?** Per-EM cache. The same id is loaded once per transaction and returns the same instance. Always enabled. [04]
27. **Dirty checking?** Hibernate compares managed entities with their snapshots at flush and updates changed ones automatically. [04]
28. **flush vs commit?** Flush sends SQL to the DB inside the transaction. Commit makes it permanent. Flush happens before commit and before affected queries. [04]
29. **persist vs merge?** persist makes a new object managed (same instance). merge copies a detached object's state into a managed instance and returns it. [04]
30. **save() in Spring Data?** persist if new (id/version null), else merge. Use the returned instance. [04]
31. **get vs load (Hibernate) / find vs getReference (JPA)?** find hits the DB (or cache) and returns null if missing. getReference returns a lazy proxy and throws on access if missing. [04]
32. **What is open-in-view?** It keeps the EM open during view rendering. It is enabled by default in Spring Boot (with a warning); disable it to avoid hidden queries. [04]

## Fetching
33. **What is the N+1 problem?** One query loads N parents and then one query per parent loads the lazy children. [05]
34. **How to fix N+1?** JOIN FETCH, @EntityGraph, @BatchSize / default_batch_fetch_size, DTO projections. [05]
35. **LazyInitializationException?** Accessing an uninitialized lazy relation after the session is closed. Fetch inside the transaction. [05]
36. **What is a proxy?** A runtime subclass placeholder holding only the id. It loads data on first access. [05]
37. **MultipleBagFetchException?** JOIN FETCHing two List collections at once. Use Sets or separate queries. [05]
38. **JOIN FETCH with pagination?** Hibernate paginates in memory. Page the ids first, then fetch. [05]

## Querying
39. **JPQL vs SQL?** JPQL uses entity/field names and is portable. SQL uses table/column names. [06]
40. **Derived query methods?** Spring builds the query from the method name, e.g. `findByEmailAndActiveTrue`. [06]
41. **Projections?** Select only needed fields into a DTO (constructor expression/record) or an interface. Faster and no lazy issues. [06]
42. **When native queries?** DB-specific features, complex reporting, performance tuning. [06]
43. **Criteria API / Specification?** Type-safe programmatic queries for dynamic filters. [06]
44. **@Modifying?** Marks update/delete queries. Bulk operations bypass the persistence context, so use clearAutomatically. [06]
45. **Page vs Slice?** Page runs a count query for totals. Slice only knows whether there is a next page. [06]

## Caching, locking, performance
46. **Second-level cache?** An app-wide cache shared across sessions (Ehcache/Caffeine/Infinispan), opt-in per entity with @Cacheable. Good for read-mostly data. [07]
47. **Query cache?** Caches query result ids. Needs L2 and is invalidated on any change to the tables involved. [07]
48. **Optimistic vs pessimistic locking?** Optimistic: @Version, conflict detected at update, no DB lock. Pessimistic: SELECT ... FOR UPDATE, conflicts prevented with a lock. [07]
49. **How to speed up bulk inserts?** jdbc.batch_size + order_inserts, SEQUENCE ids, flush/clear every N rows, or bulk/native SQL. [07]
50. **Why @Transactional(readOnly = true)?** Hibernate skips dirty-checking snapshots and flushes, and the driver/DB may optimize. [07]
