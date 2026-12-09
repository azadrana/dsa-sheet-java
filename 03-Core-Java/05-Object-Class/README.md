# 05 - The Object Class (equals, hashCode, toString, clone)

> Every class in Java extends `Object`. Its methods (especially `equals` and `hashCode`)
> decide how your objects behave in collections. Getting them wrong causes silent bugs.

## 1. Methods of `Object`

| Method | Default behaviour | Override when |
|--------|-------------------|---------------|
| `equals(Object)` | `this == other` (same object) | objects with equal **data** should count as equal |
| `hashCode()` | based on identity | **always together with `equals`** |
| `toString()` | `ClassName@1b6d3586` | always useful for logging/debugging |
| `clone()` | shallow field copy (needs `Cloneable`) | rarely; prefer copy constructors |
| `getClass()` | runtime class | final, can't override |
| `wait()`, `notify()`, `notifyAll()` | thread coordination | final |
| `finalize()` | GC callback | **deprecated**, never use |

## 2. The equals–hashCode contract

1. If `a.equals(b)` is true → `a.hashCode() == b.hashCode()` **must** be true.
2. Same hashCode does **not** mean equal (collisions are allowed).
3. `equals` must be reflexive, symmetric, transitive and consistent, and `x.equals(null)` is false.

**What breaks if you override only `equals`?**
```java
Set<Point> set = new HashSet<>();
set.add(new Point(1, 2));
set.contains(new Point(1, 2));   // false! different hashCodes → different buckets
```

**Template:**
```java
@Override public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Point p)) return false;
    return x == p.x && y == p.y;
}
@Override public int hashCode() { return Objects.hash(x, y); }
```
(IDEs and Lombok `@EqualsAndHashCode` generate these; **records** generate them automatically.)

## 3. Shallow vs deep copy

```
Shallow copy:  original ─┐                Deep copy:  original ──► [Asha, Ravi]
                         ├──► [Asha, Ravi]            copy     ──► [Asha]
               copy ─────┘   (shared list)
```

- **Shallow**: copies field values; nested objects are **shared**. That is what `super.clone()` does.
- **Deep**: also copies nested objects, so the two are fully independent.
- Prefer a **copy constructor** or a static factory over `clone()` (`clone` is awkward: checked exception, `Cloneable` marker, no constructor call).

## 4. Immutable class: 5 rules

1. Make the class `final` (no subclass can add mutable state).
2. All fields `private final`.
3. No setters.
4. **Defensive copies** of mutable inputs (in the constructor) and outputs (in getters), or use `List.copyOf`.
5. "Modifying" returns a **new object** (`withX(...)`).

Examples in the JDK: `String`, `Integer`, `LocalDate`, `BigDecimal`, `List.of(...)`.
Benefits: thread-safe, safe as map keys, easy to reason about.

## 5. Records (Java 16+)

```java
record Product(String name, double price) { }
```
Generates private final fields, a constructor, accessors (`name()`, `price()`), `equals`, `hashCode` and
`toString`. Use for DTOs and value objects. Records are **final** and can't extend a class (they can implement interfaces).

Code: [ObjectMethodsDemo.java](ObjectMethodsDemo.java) has equals/hashCode with HashSet, shallow vs deep clone, an immutable class and a record.

## 6. Interview questions

1. **What is the equals–hashCode contract?** Equal objects must have equal hash codes; the reverse is not required.
2. **What happens if you override equals but not hashCode?** HashMap/HashSet break: "equal" keys go to different buckets, so `contains`/`get` fail.
3. **Can two different objects have the same hashCode?** Yes. That's a collision, and it's allowed.
4. **`==` vs `equals`?** `==` compares references; `equals` compares logical content (if overridden).
5. **Shallow vs deep copy?** Nested objects are shared vs nested objects are copied too.
6. **How do you make a class immutable?** final class, private final fields, no setters, defensive copies, return new objects on change.
7. **Why are immutable objects thread-safe?** Their state can't change after construction, so there is nothing to synchronize.
8. **Record vs class with Lombok?** Records are built into the language, immutable and final. Lombok `@Data` is mutable by default and needs a library.

## 7. Quick revision

- Override `equals` **and** `hashCode` using the same fields.
- `toString` for readable logs.
- Shallow copy shares nested objects; deep copy doesn't. Prefer copy constructors.
- Immutable: final class, private final fields, no setters, defensive copies.
- `record` = immutable data class with everything generated.
