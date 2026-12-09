# 02 · Entity Mapping

See the code in [`jpa-playground/src/main/java/com/learning/jpa/entity`](../jpa-playground/src/main/java/com/learning/jpa/entity).

## Entity rules
1. Annotate with `@Entity` and give it an `@Id`.
2. Provide a no-arg constructor (`protected` is fine).
3. The class must not be `final` (Hibernate creates proxy subclasses for lazy loading).
4. Use wrapper types for ids (`Long`, not `long`) so "no id yet" = `null`.

## Most used annotations
| Annotation | Purpose | Example |
|---|---|---|
| `@Table(name = "books")` | Custom table name, indexes, unique constraints | `@Table(indexes = @Index(columnList = "email"))` |
| `@Id` | Primary key | |
| `@GeneratedValue` | How the id is produced | see table below |
| `@Column` | Column name, `nullable`, `unique`, `length`, `precision/scale` | `@Column(nullable = false, length = 100)` |
| `@Enumerated(EnumType.STRING)` | Store enum by **name** | `genre VARCHAR` = 'TECH' |
| `@Transient` | Field not stored | computed values |
| `@Lob` | Large text/binary | |
| `@Version` | Optimistic locking counter | see lesson 07 |
| `@Embedded` / `@Embeddable` | Value object stored in the same table | `Address` inside `Customer` |
| `@CreationTimestamp` / `@UpdateTimestamp` (Hibernate) | Auto timestamps | |

## Id generation strategies
| Strategy | How | Notes |
|---|---|---|
| `IDENTITY` | DB auto-increment column | Simple. Insert happens **immediately** on persist (id needed), so JDBC batch inserts are disabled |
| `SEQUENCE` | DB sequence (`nextval`) | **Best for PostgreSQL/Oracle**. Supports batching and pooled ids (`allocationSize`) |
| `TABLE` | A separate table simulates a sequence | Slow, avoid |
| `AUTO` | Provider chooses | Explicit is better |
| `UUID` | `@GeneratedValue(strategy = GenerationType.UUID)` | Globally unique, good for distributed systems, bigger index |

## Always use `EnumType.STRING`
`ORDINAL` (the default!) stores 0, 1, 2... If someone inserts a new constant in the middle of the enum, **all old data silently changes meaning**.

## Embeddable (value object)
```java
@Embeddable
public class Address { private String city; private String pin; }

@Entity
public class Customer {
    @Id @GeneratedValue Long id;
    @Embedded private Address address;   // columns city, pin live in the customer table
}
```

## equals() and hashCode() for entities
- Do **not** use all fields (especially lazy collections, which trigger loading and recursion).
- Safe options: a **natural business key** (ISBN, email), or id-based equality where `hashCode()` returns a constant (`getClass().hashCode()`), because the id is null before persist.
- Never include relationships in `toString()`, or you get infinite recursion plus lazy loading.

## Inheritance mapping (quick look)
| Strategy | Tables | Pros | Cons |
|---|---|---|---|
| `SINGLE_TABLE` (default) | 1 table + discriminator column | Fastest, no joins | Many nullable columns |
| `JOINED` | Parent table + 1 per child | Normalized | Joins on every read |
| `TABLE_PER_CLASS` | 1 per concrete class | No joins for a single type | Polymorphic queries use UNION |
| `@MappedSuperclass` | No parent table; fields copied into children | Share `id`, `createdAt` | Not queryable as a type |

## Common mistakes
- `EnumType.ORDINAL` (default) → use STRING.
- `double` for money → use `BigDecimal` with `precision/scale`.
- Lombok `@Data` on entities → bad equals/hashCode/toString. Prefer `@Getter @Setter`.

## Quick revision
- `@Entity` + `@Id` + no-arg constructor, non-final.
- IDENTITY is simple but no batch inserts. SEQUENCE is best for performance.
- Enum STRING, money BigDecimal, careful equals/hashCode/toString.
