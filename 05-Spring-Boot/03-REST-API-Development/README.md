# 03 - REST API Development with Spring Boot

> Building REST APIs is the **main job** of a Spring Boot backend developer. Know the HTTP
> basics, the Spring MVC annotations, validation, exception handling and REST best practices.
> All examples are implemented in [student-api](../student-api/).

## 1. REST basics

**REST** = Representational State Transfer: resources (nouns) identified by URLs, manipulated with
standard HTTP methods, **stateless** (each request carries everything needed).

| Method | Meaning | Example | Idempotent? | Safe? |
|--------|---------|---------|-------------|-------|
| GET | read | `GET /students/5` | ✅ | ✅ |
| POST | create | `POST /students` | ❌ | ❌ |
| PUT | replace the whole resource | `PUT /students/5` | ✅ | ❌ |
| PATCH | partial update | `PATCH /students/5` | not guaranteed | ❌ |
| DELETE | remove | `DELETE /students/5` | ✅ | ❌ |

**Idempotent** = repeating the request gives the same result (PUT the same data twice → same state).
**Safe** = doesn't change anything.

### Status codes you must know

| Code | Meaning | When |
|------|---------|------|
| 200 OK | success with a body | GET, PUT |
| 201 Created | resource created | POST (+ `Location` header) |
| 204 No Content | success, no body | DELETE |
| 400 Bad Request | invalid input | validation failed |
| 401 Unauthorized | not authenticated | missing/invalid token |
| 403 Forbidden | authenticated but not allowed | wrong role |
| 404 Not Found | resource doesn't exist | |
| 409 Conflict | state conflict | duplicate email |
| 422 Unprocessable Entity | semantically invalid | business rule failed (some APIs) |
| 429 Too Many Requests | rate limited | |
| 500 Internal Server Error | unexpected server bug | |
| 503 Service Unavailable | overloaded / down | |

## 2. Request flow inside Spring MVC

```
HTTP request → Filters (security, logging) → DispatcherServlet (front controller)
   → HandlerMapping finds the controller method → HandlerAdapter calls it
   → argument resolvers (@PathVariable, @RequestBody + Jackson + @Valid)
   → your controller → service → repository
   → return value → HttpMessageConverter (Jackson) → JSON response
   (exceptions → @RestControllerAdvice)
```

## 3. Annotations

| Annotation | Purpose |
|------------|---------|
| `@RestController` | `@Controller` + `@ResponseBody`: return values are written as JSON |
| `@RequestMapping("/api/v1/students")` | base path on the class |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping` | method + path |
| `@PathVariable` | `/students/{id}` → `Long id` |
| `@RequestParam` | `?course=java&page=0` (`required = false`, `defaultValue = "..."`) |
| `@RequestBody` | JSON body → Java object (Jackson) |
| `@RequestHeader` | read a header |
| `@ResponseStatus(HttpStatus.CREATED)` | fixed status code |
| `ResponseEntity<T>` | full control: status + headers + body |
| `@Valid` | trigger Bean Validation on the argument |

```java
@PostMapping
public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request) {
    StudentResponse created = service.create(request);
    URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(created.id()).toUri();
    return ResponseEntity.created(location).body(created);      // 201 + Location header
}
```

## 4. DTOs: never expose entities

| Why DTOs | |
|----------|---|
| Security | don't leak internal fields (password hash, audit columns) |
| Stability | change the DB schema without breaking API clients |
| Validation | request-specific rules (`StudentRequest` has `@NotBlank`) |
| Avoid JPA problems | lazy-loading exceptions, infinite recursion in bidirectional relations |

Use Java **records** for DTOs. Map manually (`StudentResponse.from(entity)`) or with **MapStruct**.

## 5. Validation (Jakarta Bean Validation)

```java
public record StudentRequest(
    @NotBlank String name,
    @Email @NotBlank String email,
    @Min(16) @Max(100) int age,
    @Size(max = 50) String course,
    @Pattern(regexp = "\\d{10}") String phone,
    @Past LocalDate birthDate,
    @Valid AddressRequest address) { }        // @Valid cascades into nested objects
```
Common constraints: `@NotNull` (not null), `@NotEmpty` (not null/empty), `@NotBlank` (not null/whitespace),
`@Size`, `@Min/@Max`, `@Positive`, `@Email`, `@Pattern`, `@Past/@Future`.
A failure throws `MethodArgumentNotValidException`, which you turn into a 400 with field errors.

## 6. Global exception handling

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ErrorResponse> notFound(ResourceNotFoundException ex, HttpServletRequest req) { ... 404 ... }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> invalid(...) { ... 400 + fieldErrors ... }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorResponse> unexpected(...) { log it; ... 500 with a generic message ... }
}
```
Benefits: one consistent error format, thin controllers, no try/catch everywhere.
Spring 6 also supports the standard **`ProblemDetail`** (RFC 9457) format.

## 7. Pagination and sorting

```java
@GetMapping
public Page<StudentResponse> list(@PageableDefault(size = 10, sort = "id") Pageable pageable) { ... }
// GET /students?page=0&size=20&sort=name,desc
```
Never return unbounded lists from large tables.

## 8. REST API design best practices

- Nouns, plural, lowercase: `/api/v1/students/5/courses`, not `/getStudentCourses`.
- Use HTTP methods and status codes correctly (201 + Location for create).
- **Version** the API: `/api/v1/...` (or a header).
- Filtering, sorting and pagination through query params.
- A consistent error body.
- **Idempotency keys** for payment-like POSTs (the client sends `Idempotency-Key`, the server ignores repeats).
- HTTPS only; authentication (JWT/OAuth2); rate limiting.
- Document the API with OpenAPI/Swagger (`springdoc-openapi-starter-webmvc-ui` → `/swagger-ui.html`).
- Calling other APIs: `RestClient` (Spring 6.1+, synchronous), `WebClient` (reactive), or OpenFeign. `RestTemplate` is in maintenance mode.

## 9. Interview questions

1. **`@Controller` vs `@RestController`?** RestController adds `@ResponseBody` to every method (returns data, not views).
2. **`@PathVariable` vs `@RequestParam`?** Part of the path that identifies a resource vs query string for filtering/options.
3. **PUT vs PATCH?** Replace the whole resource vs partial update.
4. **PUT vs POST?** PUT is idempotent and targets a known URI. POST creates a new resource and isn't idempotent.
5. **How do you handle exceptions globally?** `@RestControllerAdvice` + `@ExceptionHandler` methods.
6. **How does validation work?** Constraint annotations on the DTO + `@Valid` → MethodArgumentNotValidException → 400.
7. **Why DTOs instead of entities?** Security, decoupling, validation, avoiding lazy-loading/recursion problems.
8. **What is DispatcherServlet?** The front controller that routes every request to the right handler.
9. **What does `ResponseEntity` give you?** Control over status, headers and body.
10. **How do you version a REST API?** URI (`/v1`), header, or media type. URI versioning is the most common.
11. **401 vs 403?** Not authenticated vs authenticated but not authorized.
12. **How do you make POST idempotent?** Idempotency key stored with the result; a repeated key returns the stored result.

## 10. Quick revision

- GET/POST/PUT/PATCH/DELETE; 200/201/204/400/401/403/404/409/500.
- `@RestController`, `@RequestMapping`, `@GetMapping`, `@PathVariable`, `@RequestParam`, `@RequestBody`, `ResponseEntity`.
- DTO records + `@Valid`; `@RestControllerAdvice` for errors.
- Pageable for lists; version the API; document with OpenAPI.
