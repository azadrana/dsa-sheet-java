# 06 - Testing Spring Boot Applications

> Interviewers ask "how do you test your code?" in every backend interview. Know the
> **testing pyramid**, JUnit 5, Mockito, and Spring's test slices. Every type below has
> a working example in [student-api/src/test](../student-api/src/test/java/com/learning/studentapi/).

## 1. Testing pyramid

```
            /\        E2E / UI tests        few, slow, brittle
           /  \
          /----\      Integration tests     @SpringBootTest, Testcontainers
         /      \
        /--------\    Slice tests           @WebMvcTest, @DataJpaTest
       /          \
      /------------\  Unit tests            JUnit + Mockito: many, fast
```

## 2. JUnit 5 essentials

| Annotation | Purpose |
|------------|---------|
| `@Test` | a test method |
| `@BeforeEach` / `@AfterEach` | run before/after every test |
| `@BeforeAll` / `@AfterAll` | once per class (static) |
| `@DisplayName("...")` | readable name |
| `@ParameterizedTest` + `@ValueSource` / `@CsvSource` | same test with many inputs |
| `@Disabled` | skip |
| `@Nested` | group related tests |

Assertions: JUnit `assertEquals`, `assertThrows`, or (better) **AssertJ**:
```java
assertThat(result).isEqualTo(5);
assertThat(list).hasSize(2).extracting(Student::getName).containsExactly("Asha", "Neha");
assertThatThrownBy(() -> service.getById(9L)).isInstanceOf(ResourceNotFoundException.class);
```
Structure every test as **Arrange → Act → Assert** (given / when / then).

## 3. Mockito

```java
@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {
    @Mock StudentRepository repository;          // fake
    @InjectMocks StudentServiceImpl service;     // real class with the mocks injected

    @Test void createRejectsDuplicateEmail() {
        when(repository.existsByEmail("a@x.com")).thenReturn(true);       // stub
        assertThatThrownBy(() -> service.create(request)).isInstanceOf(DuplicateResourceException.class);
        verify(repository, never()).save(any());                          // verify interaction
    }
}
```

| Concept | Meaning |
|---------|---------|
| `@Mock` | fake object; methods return defaults unless stubbed |
| `@Spy` | real object; you can stub some methods |
| `when(...).thenReturn(...)` / `thenThrow` / `thenAnswer` | stubbing |
| `verify(mock, times(1)).method(...)` | check it was called |
| `ArgumentCaptor` | capture the argument passed to a mock to assert on it |
| `any()`, `eq()` | argument matchers (if you use one, all arguments must be matchers) |

## 4. Spring Boot test slices

| Annotation | Loads | Use for |
|------------|-------|---------|
| `@WebMvcTest(Controller.class)` | MVC only (controllers, advice, Jackson, filters) | URLs, status codes, JSON, validation. Mock the services with **`@MockitoBean`** (Boot 3.4+; `@MockBean` before) |
| `@DataJpaTest` | JPA, repositories, embedded DB; each test rolled back | custom queries, constraints, mappings |
| `@JsonTest` | Jackson only | JSON serialization |
| `@RestClientTest` | REST client beans | outgoing HTTP calls |
| `@SpringBootTest` | **whole application context** | integration tests (+ `@AutoConfigureMockMvc` or `webEnvironment = RANDOM_PORT` with `TestRestTemplate`) |

**MockMvc** example:
```java
mockMvc.perform(post("/api/v1/students").contentType(MediaType.APPLICATION_JSON).content(json))
       .andExpect(status().isCreated())
       .andExpect(jsonPath("$.name").value("Ravi"));
```

## 5. Testing with real databases: Testcontainers

H2 differs from MySQL/PostgreSQL (SQL dialect, constraints). **Testcontainers** starts the real DB in Docker
for your tests:
```java
@SpringBootTest
@Testcontainers
class OrderIT {
    @Container @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");
}
```

## 6. Good testing practices

- Test **behaviour**, not implementation details.
- One reason to fail per test; descriptive names (`createRejectsDuplicateEmail`).
- Tests must be independent (no shared mutable state, no order dependence).
- Don't mock what you don't own (wrap third-party APIs).
- Measure coverage with **JaCoCo**, but aim for meaningful tests, not just 100%.
- **TDD**: write a failing test → make it pass → refactor.

## 7. Interview questions

1. **Unit vs integration test?** Isolated class with mocks vs several real components working together.
2. **`@Mock` vs `@MockitoBean` (`@MockBean`)?** Plain Mockito mock vs a mock that replaces a bean in the Spring context.
3. **`@WebMvcTest` vs `@SpringBootTest`?** Web-layer slice (fast) vs the full context (slow, realistic).
4. **What does `@DataJpaTest` do?** Configures JPA + an embedded DB, scans only repositories/entities, and rolls back each test.
5. **`@Mock` vs `@Spy`?** All fake vs a real object with optional stubbing.
6. **How do you test exceptions?** `assertThrows` / `assertThatThrownBy`.
7. **How do you test a REST controller?** MockMvc with `@WebMvcTest`, mocking the service; assert status, headers and JSON.
8. **Why Testcontainers?** It tests against the real database engine instead of H2 differences.
9. **What is code coverage, and is 100% the goal?** The share of code executed by tests (JaCoCo). No: focus on critical paths and edge cases.

## 8. Quick revision

- Pyramid: many unit, some slice/integration, few E2E.
- JUnit 5 + AssertJ + Mockito (`@Mock`, `@InjectMocks`, `when`, `verify`).
- Slices: `@WebMvcTest` + `@MockitoBean`, `@DataJpaTest`; full: `@SpringBootTest`.
- MockMvc for HTTP; Testcontainers for real databases.
