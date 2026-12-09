# jpa-playground

A small Spring Boot 3 + Hibernate 6 project that **proves** each JPA concept with a test.
It uses an in-memory H2 database, so there's nothing to install except Java 17.

## Domain
```
AuthorProfile 1──1 Author 1──* Book *──* Tag
                                 └ @Version (optimistic locking)
```

## Run
```bash
./mvnw verify          # Windows: mvnw.cmd verify
```
To see the generated SQL, change `org.hibernate.SQL` to `debug` in `src/test/resources/application.properties`.

## What each test shows
| Test class | Concepts |
|---|---|
| `EntityLifecycleTest` | transient → managed → detached → merged → removed, first-level cache, dirty checking |
| `RelationshipsTest` | cascade ALL, orphanRemoval, owning side vs mappedBy, many-to-many join table |
| `NPlusOneTest` | N+1 (4 statements) vs JOIN FETCH / EntityGraph (1 statement), lazy proxies |
| `NoSurroundingTransactionTest` | LazyInitializationException, fetching up front, optimistic locking conflict |
| `QueryTest` | derived queries, paging, DTO projection, GROUP BY, native SQL, Criteria API, bulk update |

`SqlCounter` reads Hibernate `Statistics` so tests can assert **how many SQL statements** ran.

## Structure
```
src/main/java/com/learning/jpa
├── entity/       Author, AuthorProfile, Book, Tag, Genre
└── repository/   AuthorRepository, BookRepository, BookSummary (DTO)
src/test/java/com/learning/jpa   one test class per topic
```
