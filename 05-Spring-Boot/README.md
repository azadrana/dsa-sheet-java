# 05 - Spring Boot (Basic → Advanced)

> Learn Spring Boot from the core ideas to production features, with a **real runnable
> project** that uses everything.

## Runnable project

**[student-api](student-api/)** is a layered REST API: Spring Boot 3.5, Java 17, Spring Data JPA, H2, validation, global
error handling, pagination, Actuator and **16 tests** (unit, web slice, JPA slice, integration).
CI builds and tests it on every push.

```bash
cd 05-Spring-Boot/student-api && ./mvnw spring-boot:run
```

## Lessons

| # | Topic | Covers |
|---|-------|--------|
| 01 | [Spring Core: IoC & DI](01-Spring-Core-IoC-DI/) | IoC container, injection types, stereotypes, `@Bean`, `@Primary`/`@Qualifier`, scopes, lifecycle |
| 02 | [Spring Boot Fundamentals](02-Spring-Boot-Fundamentals/) | auto-configuration, starters, `@SpringBootApplication`, properties, profiles, project structure |
| 03 | [REST API Development](03-REST-API-Development/) | HTTP methods/status codes, MVC flow, annotations, DTOs, validation, exception handling, pagination, API design |
| 04 | [Data Access & Transactions](04-Data-Access-Transactions/) | Spring Data JPA queries, `@Transactional` internals and pitfalls, propagation, isolation, locking |
| 05 | [Spring Security & JWT](05-Spring-Security-JWT/) | filter chain, authentication vs authorization, JWT flow and config, CORS, CSRF, OAuth2 |
| 06 | [Testing](06-Testing/) | testing pyramid, JUnit 5, Mockito, `@WebMvcTest`, `@DataJpaTest`, `@SpringBootTest`, Testcontainers |
| 07 | [Production Features](07-Production-Features/) | AOP, caching, async, scheduling, events, Actuator, logging, Docker |
| 08 | [Interview Questions](08-Interview-Questions/) | 65 questions: basic, intermediate, advanced, scenarios |

## Suggested order

1. Read 01 → 03 and run student-api. Call every endpoint with curl/Postman.
2. Read the code in this order: entity → repository → service → controller → exception handler.
3. Read 04 and 06, then run `./mvnw test` and read each test.
4. Read 05 and 07, then do the exercises in the [student-api README](student-api/README.md).
5. Revise with 08.

Next: [06-Hibernate-JPA](../06-Hibernate-JPA/) for ORM internals.
