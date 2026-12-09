# 01 · ORM, JPA and Hibernate Basics

## The problem ORM solves
Java works with **objects** (`Book` with a `List<Tag>`), while the database stores **rows in tables**.
Without ORM you write JDBC code by hand: SQL strings, `ResultSet` loops, mapping every column, and opening and closing connections.
This mismatch is called the **object-relational impedance mismatch**.

> Real-life example: ORM works like a translator between a Hindi speaker (Java) and an English speaker (SQL).
> You speak in objects and the translator produces SQL.

## Who is who
| Term | What it is | Analogy |
|---|---|---|
| **ORM** | The idea of mapping objects ↔ tables | "Translation" |
| **JPA** (Jakarta Persistence) | A **specification**: interfaces + annotations (`@Entity`, `EntityManager`) | The rule book |
| **Hibernate** | The most popular **implementation** of JPA (plus extra features) | The translator who follows the rule book |
| **Spring Data JPA** | Spring layer *on top of* JPA that generates repositories (`findByName`) | An assistant who fills forms for the translator |
| **JDBC** | Low-level API that actually talks to the DB. Hibernate uses it underneath | The phone line |

```
Your code → Spring Data JPA (repositories) → JPA API (EntityManager) → Hibernate → JDBC → Database
```

Code against **JPA interfaces** (`jakarta.persistence.*`) so the provider could be switched later.

## Core pieces
| Piece | Role |
|---|---|
| `@Entity` class | A Java class mapped to a table |
| `EntityManagerFactory` | Heavy, created **once** per app (Hibernate: `SessionFactory`) |
| `EntityManager` | Light, **one per transaction/request** (Hibernate: `Session`). Holds the persistence context |
| Persistence context | The set of managed entities = **first-level cache** |
| Transaction | Changes are flushed to the DB on commit |
| Dialect | Teaches Hibernate the SQL flavour (H2, MySQL, PostgreSQL) |

## Minimal example
```java
@Entity
public class Tag {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    protected Tag() {}                 // JPA needs a no-arg constructor
    public Tag(String name) { this.name = name; }
}

public interface TagRepository extends JpaRepository<Tag, Long> {}   // Spring generates the class
```

## `ddl-auto` (spring.jpa.hibernate.ddl-auto)
| Value | Meaning | Use |
|---|---|---|
| `create-drop` | Create the schema at start, drop it at stop | Demos and tests (used here) |
| `create` | Drop + create at start | Rarely |
| `update` | Try to alter tables to match entities | Local dev only, never prod |
| `validate` | Only check that the schema matches, fail otherwise | **Production** (with Flyway/Liquibase) |
| `none` | Do nothing | Production |

## ORM pros and cons
- ✅ Less boilerplate, DB independence, caching, dirty checking, relationships as objects.
- ❌ Hidden SQL (N+1!), learning curve, can be slower for bulk/reporting work → use native SQL/JDBC there.

## Common mistakes
- Thinking JPA = Hibernate. JPA is the spec and Hibernate is one implementation.
- Using `ddl-auto=update` in production.
- No `protected` no-arg constructor → Hibernate cannot instantiate the entity.

## Quick revision
- ORM = objects ↔ tables. JPA = spec, Hibernate = implementation, Spring Data = repositories on top.
- EMF once per app, EM per transaction. EM holds the persistence context (first-level cache).
- Production: `validate`/`none` + migration tool.
