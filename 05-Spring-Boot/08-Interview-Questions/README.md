# 08 - Spring Boot Interview Questions (Basic → Advanced)

## A. Basic (fresher)

1. **What is Spring Boot?** An opinionated layer on Spring: auto-configuration, starters, embedded server, Actuator.
2. **Spring vs Spring Boot?** Manual configuration and external server vs auto-config, starters and an embedded server.
3. **What is `@SpringBootApplication`?** `@SpringBootConfiguration` + `@EnableAutoConfiguration` + `@ComponentScan`.
4. **What is IoC / DI?** The container creates objects and injects their dependencies.
5. **Types of DI? Which is best?** Constructor (best), setter, field.
6. **What is a bean? Default scope?** An object managed by Spring. Singleton.
7. **`@Component` vs `@Service` vs `@Repository` vs `@Controller`?** All are beans; layer semantics; Repository translates exceptions.
8. **`@Controller` vs `@RestController`?** Views vs JSON (`@ResponseBody`).
9. **`@RequestParam` vs `@PathVariable`?** Query string vs URL path segment.
10. **What is a starter?** A dependency bundle with compatible versions.
11. **application.properties vs application.yml?** Same purpose, different format (yml is hierarchical).
12. **How do you change the port?** `server.port=8081`.
13. **What is the embedded server?** Tomcat inside the jar, so the app runs with `java -jar`.
14. **What is Spring Data JPA?** Repository interfaces with generated implementations over JPA/Hibernate.
15. **What is `@Autowired`?** Asks Spring to inject a dependency (optional on a single constructor).
16. **What is `@Bean`?** A method in a `@Configuration` class whose return value becomes a bean.
17. **What are profiles?** Environment-specific config (`application-dev.yml`) and beans (`@Profile`).
18. **What is Actuator?** Health, metrics and info endpoints.
19. **How do you validate a request body?** Constraint annotations on the DTO + `@Valid`.
20. **How do you handle exceptions globally?** `@RestControllerAdvice` + `@ExceptionHandler`.

## B. Intermediate (1–3 years)

21. **How does auto-configuration work?** Conditional configuration classes (`@ConditionalOnClass`, `@ConditionalOnMissingBean`) listed in `AutoConfiguration.imports`.
22. **How do you exclude an auto-configuration?** `@SpringBootApplication(exclude = …)` or `spring.autoconfigure.exclude`.
23. **Bean lifecycle?** Instantiate → inject → post-processors → `@PostConstruct` → use → `@PreDestroy`.
24. **Two beans of the same type, what happens?** `NoUniqueBeanDefinitionException`. Fix with `@Primary`/`@Qualifier`.
25. **Singleton bean thread safety?** Not automatic: keep beans stateless.
26. **Prototype bean inside a singleton?** Injected once. Use `ObjectProvider`/`@Lookup` for fresh instances.
27. **`@Value` vs `@ConfigurationProperties`?** Single value vs type-safe groups.
28. **How does `@Transactional` work?** An AOP proxy manages begin/commit/rollback.
29. **When does `@Transactional` NOT work?** Self-invocation, private methods, a caught exception, checked exceptions (no rollback by default).
30. **Propagation REQUIRED vs REQUIRES_NEW?** Join vs always new.
31. **What is the N+1 problem? Fix?** 1 query for parents + N for children. `JOIN FETCH`, `@EntityGraph`, batch size (see 06-Hibernate-JPA).
32. **Derived queries vs `@Query`?** Method-name parsing vs explicit JPQL/native SQL.
33. **How do you implement pagination?** `Pageable` parameter + `Page<T>` result.
34. **Why DTOs?** Security, decoupling, validation, avoiding lazy-loading issues.
35. **PUT vs PATCH vs POST?** Replace / partial / create (not idempotent).
36. **How do you secure a REST API?** Spring Security + JWT/OAuth2, HTTPS, role checks, input validation, rate limiting.
37. **How does JWT authentication work in Spring?** A filter validates the bearer token, loads the user and sets the SecurityContext.
38. **What is CORS? How do you configure it?** Cross-origin browser rule; `http.cors()` + CorsConfigurationSource or `@CrossOrigin`.
39. **How do you test controllers?** `@WebMvcTest` + MockMvc + `@MockitoBean` services.
40. **`@SpringBootTest` vs slice tests?** Full context vs a partial context (faster).
41. **How do you call another REST service?** RestClient / WebClient / OpenFeign (RestTemplate is legacy).
42. **How do you schedule tasks?** `@EnableScheduling` + `@Scheduled(cron = …)`.
43. **How do you run code at startup?** CommandLineRunner / ApplicationRunner / `@EventListener(ApplicationReadyEvent.class)`.
44. **How do you log in Spring Boot?** SLF4J + Logback; levels via properties.
45. **How do you manage DB schema changes?** Flyway / Liquibase migrations.

## C. Advanced (3+ years)

46. **Explain the request lifecycle in Spring MVC.** Filters → DispatcherServlet → HandlerMapping → HandlerAdapter → argument resolvers → controller → message converters → response; exceptions → HandlerExceptionResolver/advice.
47. **JDK dynamic proxy vs CGLIB?** Interface-based vs subclass-based. Boot defaults to CGLIB (`proxyTargetClass=true`).
48. **How would you write a custom starter / auto-configuration?** A `@AutoConfiguration` class with conditions + a `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` file + `@ConfigurationProperties`.
49. **How do you handle distributed transactions across services?** Avoid 2PC. Use the Saga pattern (choreography/orchestration) + outbox pattern (see 08-Microservices).
50. **How do you make an API idempotent?** Idempotency keys, unique constraints, upserts.
51. **Optimistic vs pessimistic locking in JPA?** `@Version` vs `@Lock(PESSIMISTIC_WRITE)`.
52. **How do you improve the performance of a slow endpoint?** Profile first; then fix N+1 queries, add indexes, cache (Redis), paginate, make calls async/parallel, tune the connection pool, use projections.
53. **How do you handle a huge file upload/download?** Streaming (`StreamingResponseBody`, multipart limits), object storage (S3) with pre-signed URLs.
54. **Spring WebFlux vs MVC?** Reactive non-blocking (Netty, Mono/Flux) vs thread-per-request. Virtual threads now give MVC much of WebFlux's scalability with simpler code.
55. **How do you implement rate limiting?** API gateway, Bucket4j, Redis token bucket.
56. **How do you secure secrets?** Env vars, Vault, AWS Secrets Manager, k8s Secrets; never in git.
57. **How do you trace a request across microservices?** Micrometer Tracing (trace/span ids) + Zipkin/Jaeger/OpenTelemetry; correlation ids in logs.
58. **What is graceful shutdown?** `server.shutdown=graceful`: stop taking requests, finish in-flight ones.
59. **How does Spring Boot support Kubernetes?** Liveness/readiness probes, config via env/ConfigMaps, layered jars, buildpacks.
60. **Explain `open-in-view` and why disable it.** It keeps the session open through view rendering, which hides N+1/lazy issues and holds connections longer.

## D. Scenario questions

61. **An endpoint returns 500 for a missing record. How do you fix the design?** Throw a ResourceNotFoundException and map it to 404 in the global handler.
62. **Users can see each other's orders. Fix?** Authorization check on ownership (`@PreAuthorize("#userId == principal.id")` or check in the service). Never trust ids from the client.
63. **The same scheduled job runs 3 times (3 pods). Fix?** ShedLock (DB/Redis lock) or a single scheduler service/k8s CronJob.
64. **Emails are sent even when the order transaction rolls back. Fix?** `@TransactionalEventListener(phase = AFTER_COMMIT)` or the outbox pattern.
65. **The app runs out of DB connections under load. Why and fix?** Long transactions, open-in-view, N+1, slow queries, pool too small. Fix the queries, shorten transactions, tune Hikari.
