# 07 - Production Features: AOP, Caching, Async, Scheduling, Actuator, Logging, Docker

> What turns a working API into a **production-ready** service. Each topic is short and
> frequently asked.

## 1. AOP (Aspect-Oriented Programming)

Puts **cross-cutting concerns** (logging, security, transactions, metrics) in one place instead of repeating them in every method.

| Term | Meaning |
|------|---------|
| Aspect | the class holding the cross-cutting logic (`@Aspect`) |
| Advice | what to run: `@Before`, `@After`, `@AfterReturning`, `@AfterThrowing`, `@Around` |
| Pointcut | where to run it (an expression that matches methods) |
| Join point | a point in execution (a method call in Spring AOP) |
| Weaving | applying aspects; Spring does it at runtime with **proxies** |

```java
@Aspect
@Component
public class TimingAspect {
    @Around("execution(* com.learning..service.*.*(..))")      // every service method
    public Object time(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return pjp.proceed();                                // call the real method
        } finally {
            log.info("{} took {} ms", pjp.getSignature(), System.currentTimeMillis() - start);
        }
    }
}
```
`@Transactional`, `@Cacheable`, `@Async` and `@PreAuthorize` all work through AOP proxies, so the
**self-invocation** pitfall applies to all of them.

## 2. Caching

```java
@EnableCaching                                   // on a @Configuration class
@Cacheable(value = "students", key = "#id")      // first call hits the DB, later calls use the cache
public StudentResponse getById(Long id) { ... }

@CachePut(value = "students", key = "#id")       // update the cache with the new value
@CacheEvict(value = "students", key = "#id")     // remove from the cache (on delete/update)
```
Default store: a ConcurrentHashMap. Production: **Redis** (`spring-boot-starter-data-redis`, shared across instances)
or **Caffeine** (local, with TTL/size limits). Cache data that is read often and changes rarely, and plan for invalidation.

## 3. Async methods

```java
@EnableAsync
@Async                                           // runs in a thread pool; the caller doesn't wait
public CompletableFuture<Void> sendWelcomeEmail(String to) { ... }
```
Configure a dedicated `ThreadPoolTaskExecutor` bean (the default can create unbounded threads). Exceptions in
`void` async methods are lost unless you add an `AsyncUncaughtExceptionHandler`.

## 4. Scheduling

```java
@EnableScheduling
@Scheduled(fixedRate = 60_000)                   // every 60 s
@Scheduled(cron = "0 0 2 * * *")                 // every day at 02:00 (sec min hour day month weekday)
public void cleanupExpiredTokens() { ... }
```
With several instances every instance runs the job. Use **ShedLock** or a job scheduler (Quartz) to run it once.

## 5. Events (Observer pattern)

```java
publisher.publishEvent(new StudentRegisteredEvent(student.getId()));   // ApplicationEventPublisher

@EventListener                                   // or @TransactionalEventListener(phase = AFTER_COMMIT)
public void onRegistered(StudentRegisteredEvent e) { emailService.sendWelcome(e.studentId()); }
```
Decouples modules inside one app. Between services, use Kafka/RabbitMQ (see [08-Microservices](../../08-Microservices/)).

## 6. Actuator (monitoring)

| Endpoint | Shows |
|----------|-------|
| `/actuator/health` | UP/DOWN, including DB, disk and custom indicators (used by load balancers / Kubernetes probes) |
| `/actuator/info` | app version and git info |
| `/actuator/metrics` | JVM memory, HTTP request timings, pool usage |
| `/actuator/prometheus` | metrics for Prometheus + Grafana (needs `micrometer-registry-prometheus`) |
| `/actuator/loggers` | view/change log levels at runtime |
| `/actuator/env`, `/beans`, `/mappings` | debugging (**never expose publicly**) |

Expose with `management.endpoints.web.exposure.include=health,info,metrics`, and secure the rest.

## 7. Logging

```java
private static final Logger log = LoggerFactory.getLogger(StudentService.class);   // or Lombok @Slf4j
log.info("Created student id={}", id);       // {} placeholders: no string building when the level is off
log.error("Payment failed for order {}", orderId, exception);   // pass the exception last
```
Levels: TRACE < DEBUG < INFO < WARN < ERROR. Configure with `logging.level.com.learning=DEBUG`.
Production: JSON logs + a **correlation/trace id** in every line (MDC, Micrometer Tracing), shipped to ELK/Loki.
Never log passwords, tokens or full card numbers.

## 8. Other production essentials

| Topic | Tip |
|-------|-----|
| **Docker** | `FROM eclipse-temurin:17-jre` + `COPY target/app.jar app.jar` + `ENTRYPOINT ["java","-jar","/app.jar"]`, or `./mvnw spring-boot:build-image` (buildpacks) |
| Externalized config | env vars, Kubernetes ConfigMaps/Secrets, Spring Cloud Config |
| DB migrations | Flyway (`V1__create_students.sql`) or Liquibase |
| API docs | springdoc-openapi → Swagger UI |
| Graceful shutdown | `server.shutdown=graceful` (finish in-flight requests) |
| Health probes | `management.endpoint.health.probes.enabled=true` → liveness/readiness for Kubernetes |
| Resilience | timeouts, retries, circuit breakers (Resilience4j, in Microservices) |
| Virtual threads | `spring.threads.virtual.enabled=true` on Java 21 |

## 9. Interview questions

1. **What is AOP? Give examples.** Separating cross-cutting concerns: logging, transactions, security, caching.
2. **Advice types?** Before, After, AfterReturning, AfterThrowing, Around.
3. **How does Spring implement AOP?** Runtime proxies: JDK dynamic proxies for interfaces, CGLIB for classes.
4. **`@Cacheable` vs `@CachePut` vs `@CacheEvict`?** Read through the cache / always run and update the cache / remove an entry.
5. **How do you run code asynchronously?** `@EnableAsync` + `@Async`, returning a CompletableFuture, on a configured executor.
6. **How do you schedule a job? Problems with multiple instances?** `@Scheduled` (fixedRate/cron). Every instance runs it, so use ShedLock/Quartz.
7. **What is Actuator?** Production endpoints for health, metrics and info, used for monitoring and k8s probes.
8. **How do you change log levels without a restart?** The `/actuator/loggers` endpoint.
9. **How do you containerize a Spring Boot app?** A Dockerfile with a JRE base image and the fat jar, or `spring-boot:build-image`.

## 10. Quick revision

- AOP: aspect, advice (@Around …), pointcut; proxies, so self-invocation is a problem.
- `@Cacheable/@CachePut/@CacheEvict` + Redis/Caffeine.
- `@Async` + executor; `@Scheduled` + ShedLock; `@EventListener`.
- Actuator health/metrics/prometheus; SLF4J logging with placeholders + trace ids.
- Docker, Flyway, graceful shutdown, probes.
