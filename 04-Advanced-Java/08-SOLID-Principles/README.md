# 08 - SOLID Principles

> Five rules for writing classes that are easy to **change, test and extend**. Asked in almost
> every interview for 1+ years of experience, usually as "explain SOLID with examples".

| Letter | Principle | In one sentence | Smell when broken |
|--------|-----------|-----------------|-------------------|
| **S** | Single Responsibility | a class should have **one reason to change** | "God classes": `UserService` that validates, saves, emails and logs |
| **O** | Open/Closed | **add** new behaviour without **editing** existing code | long `if/else` or `switch` on types that keeps growing |
| **L** | Liskov Substitution | a subclass must be usable **anywhere** its parent is | overridden methods that throw `UnsupportedOperationException` |
| **I** | Interface Segregation | many **small, focused** interfaces beat one fat interface | classes implementing methods they don't need (empty bodies) |
| **D** | Dependency Inversion | depend on **abstractions** (interfaces), and receive them from outside | `new MySqlRepository()` inside business classes, hard to test |

## Examples

**S**: split `Invoice` (data + total), `InvoicePrinter` (formatting) and `InvoiceRepository` (storage).
Printing changes no longer risk breaking the total calculation.

**O**: `Shape` interface with `area()`. Adding `Triangle` = a new class; `totalArea()` never changes.
Achieved with polymorphism / the Strategy pattern.

**L**: `Penguin extends Bird` with `fly()` throwing breaks callers. Fix the hierarchy: `Bird` (eat) and
`FlyingBird extends Bird` (fly). The classic square/rectangle problem is the same idea: a `Square` that forces
width == height breaks code expecting an independently resizable `Rectangle`.

**I**: `Worker { work(); eat(); }` forces `Robot` to fake `eat()`. Split into `Workable` and `Eatable`.

**D**: `OrderService` takes an `OrderRepository` interface in its constructor. In tests pass an in-memory fake;
in production Spring injects the JPA implementation. **This is exactly what Spring's dependency injection gives you.**

Code: [SolidPrinciples.java](SolidPrinciples.java) has the bad version in a comment and the good version in code, for each principle.

## Related principles

| Principle | Meaning |
|-----------|---------|
| **DRY** | Don't Repeat Yourself: one source of truth for each piece of logic |
| **KISS** | Keep It Simple: the simplest solution that works |
| **YAGNI** | You Aren't Gonna Need It: don't build features "for later" |
| Composition over inheritance | prefer has-a to is-a for flexibility |
| Law of Demeter | talk to your direct friends only (`a.getB().getC().doX()` is a smell) |

## Interview questions

1. **Explain SOLID with an example of each.** Use the table and examples above.
2. **How does Spring help with SOLID?** DI gives you D. Interfaces + beans make O and S natural. Small focused beans help I.
3. **Example of an LSP violation?** Square extending Rectangle, or `UnsupportedOperationException` in an override (even `List.of().add()` is a well-known one).
4. **Dependency Inversion vs Dependency Injection?** Inversion is the principle (depend on abstractions). Injection is a technique to supply the dependencies from outside (constructor/setter), often done by a framework.
5. **How does OCP relate to design patterns?** Strategy, Decorator, Template Method and Factory all let you extend behaviour without modifying existing code.

## Quick revision

- S: one reason to change. O: extend, don't modify. L: subclasses must be substitutable.
- I: small interfaces. D: depend on interfaces, inject dependencies.
- Plus DRY, KISS, YAGNI, composition over inheritance.
