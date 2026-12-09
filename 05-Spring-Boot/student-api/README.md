# student-api: a runnable Spring Boot REST API

A small but **production-style** project that puts every Spring Boot lesson into practice:
layered architecture, DTOs, validation, global exception handling, Spring Data JPA, pagination,
Actuator, and tests at four levels.

## Run it

Needs only **Java 17+** (the Maven wrapper downloads Maven for you).

```bash
cd 05-Spring-Boot/student-api
./mvnw spring-boot:run          # Windows: mvnw.cmd spring-boot:run
./mvnw test                     # run all 16 tests
./mvnw package && java -jar target/student-api-1.0.0.jar   # build and run the fat jar
```

The app starts on http://localhost:8080 with 4 sample students.
H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:studentdb`, user `sa`, empty password).

## Try the API

```bash
curl localhost:8080/api/v1/students                          # list (paginated)
curl "localhost:8080/api/v1/students?course=java&size=2&sort=name,desc"
curl localhost:8080/api/v1/students/1                        # one student
curl "localhost:8080/api/v1/students/age?min=22&max=25"      # custom JPQL query
curl -i -X POST localhost:8080/api/v1/students -H "Content-Type: application/json" \
     -d '{"name":"Zoya","email":"zoya@example.com","age":24,"course":"SQL"}'      # 201 + Location
curl -X PUT localhost:8080/api/v1/students/1 -H "Content-Type: application/json" \
     -d '{"name":"Asha V","email":"asha@example.com","age":22,"course":"Java"}'
curl -X DELETE localhost:8080/api/v1/students/1               # 204
curl localhost:8080/actuator/health                           # {"status":"UP"}
```

Error responses always have the same shape:
```json
{"timestamp":"...","status":400,"error":"Bad Request","message":"Validation failed",
 "path":"/api/v1/students","fieldErrors":{"name":"name is required","email":"email must be valid"}}
```

## Structure (layered architecture)

```
src/main/java/com/learning/studentapi
├── StudentApiApplication.java      @SpringBootApplication entry point
├── controller/StudentController    HTTP layer: paths, status codes, @Valid
├── service/StudentService(+Impl)   business rules, @Transactional
├── repository/StudentRepository    Spring Data JPA: derived queries + @Query
├── entity/Student                  @Entity mapped to the "students" table
├── dto/StudentRequest, Response    what clients send / receive (records + validation)
├── exception/                      custom exceptions + @RestControllerAdvice handler
└── config/DataSeeder               sample data on startup (CommandLineRunner)

Request flow:  Client → Controller → Service → Repository → Database
               JSON ← DTO ←──────── Entity ←───────────────┘
```

## Tests (16): the testing pyramid

| Test | Type | Loads | Checks |
|------|------|-------|--------|
| `StudentServiceImplTest` | unit (Mockito) | nothing from Spring | business rules: duplicates, not found, update |
| `StudentControllerTest` | `@WebMvcTest` slice | MVC layer only, service mocked | URLs, status codes, JSON, validation errors |
| `StudentRepositoryTest` | `@DataJpaTest` slice | JPA + H2 | derived/JPQL queries, unique constraint, `@PrePersist` |
| `StudentApiIntegrationTest` | `@SpringBootTest` | whole app | full CRUD flow end to end, actuator health |

## Exercises (do these to really learn)

1. Add a `phone` field with `@Pattern` validation.
2. Add `GET /api/v1/students/search?name=as` using `findByNameContainingIgnoreCase`.
3. Add a `Course` entity with a `@ManyToOne` relationship from `Student`.
4. Switch H2 to MySQL/PostgreSQL using a `dev` profile (`application-dev.yml`).
5. Add Spring Security with JWT (see [05-Spring-Security-JWT](../05-Spring-Security-JWT/)).
6. Add `@Cacheable` on `getById` (see [07-Production-Features](../07-Production-Features/)).
