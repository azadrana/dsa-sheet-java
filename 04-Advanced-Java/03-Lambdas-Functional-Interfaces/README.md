# 03 - Lambdas, Functional Interfaces, Method References, Optional (Java 8)

> Java 8 added **functional programming**: you can pass behaviour (a function) as a value.
> This makes code shorter and is the base of the Streams API and of modern Spring code.

## 1. Lambda expression

An anonymous function: `(parameters) -> expression` or `(parameters) -> { statements; }`

```java
Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
Runnable task = () -> System.out.println("run");
Function<Integer, Integer> square = x -> x * x;
```

A lambda can only be used where a **functional interface** is expected.

## 2. Functional interface

An interface with **exactly one abstract method** (default/static methods don't count).
`@FunctionalInterface` makes the compiler check it.

| Interface | Method | Shape | Example |
|-----------|--------|-------|---------|
| `Predicate<T>` | `test` | T → boolean | `n -> n > 0` |
| `Function<T,R>` | `apply` | T → R | `String::length` |
| `Consumer<T>` | `accept` | T → void | `System.out::println` |
| `Supplier<T>` | `get` | () → T | `ArrayList::new` |
| `BiFunction<T,U,R>` | `apply` | (T, U) → R | `(a, b) -> a + b` |
| `UnaryOperator<T>` | `apply` | T → T | `s -> s.trim()` |
| `BinaryOperator<T>` | `apply` | (T, T) → T | `Integer::sum` |
| `Runnable` | `run` | () → void | |
| `Callable<V>` | `call` | () → V (throws) | |
| `Comparator<T>` | `compare` | (T, T) → int | |

Combining: `predicate.and / or / negate`, `function.andThen / compose`.
Primitive versions (`IntPredicate`, `ToIntFunction`, …) avoid boxing.

## 3. Method references

| Kind | Syntax | Lambda equivalent |
|------|--------|-------------------|
| Static method | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| Instance method of a specific object | `System.out::println` | `x -> System.out.println(x)` |
| Instance method of an arbitrary object | `String::toUpperCase` | `s -> s.toUpperCase()` |
| Constructor | `ArrayList::new` | `() -> new ArrayList<>()` |

## 4. Rules

- Local variables used inside a lambda must be **effectively final** (never reassigned).
- `this` inside a lambda means the **enclosing** object (unlike in anonymous classes).
- A lambda can't throw checked exceptions unless the interface's method declares them.

## 5. Optional

A container that **may or may not** hold a value, so a method can say "result might be missing" in its signature.

| Method | Use |
|--------|-----|
| `Optional.of(x)` / `ofNullable(x)` / `empty()` | create (`of(null)` throws) |
| `orElse(default)` | value or default (default **always** evaluated) |
| `orElseGet(() -> default)` | default computed lazily |
| `orElseThrow(...)` | value or exception |
| `map`, `flatMap`, `filter` | transform safely |
| `ifPresent(consumer)`, `ifPresentOrElse` | act if present |
| `isPresent()`, `isEmpty()` | check (prefer the methods above) |

**Good use:** method return types (`Optional<User> findById(id)`, as Spring Data does).
**Avoid:** Optional as fields, method parameters or in collections, and calling `get()` without checking.

Code: [LambdasDemo.java](LambdasDemo.java)

## 6. Interview questions

1. **What is a functional interface?** An interface with exactly one abstract method, which can be implemented by a lambda.
2. **Can a functional interface have default methods?** Yes, any number. Only one abstract method is allowed.
3. **Lambda vs anonymous class?** A lambda is shorter, only works for functional interfaces, has no own `this`, and is compiled with `invokedynamic` (no extra class file).
4. **Why effectively final?** The lambda captures a copy of the value; allowing changes would make the copy and the variable disagree (and cause thread-safety issues).
5. **Predicate vs Function?** Returns boolean vs returns any type.
6. **Supplier vs Consumer?** Gives a value, takes nothing vs takes a value, returns nothing.
7. **`orElse` vs `orElseGet`?** orElse always evaluates its argument; orElseGet only when empty.
8. **Why was Optional introduced?** To avoid `NullPointerException` and make "may be absent" explicit in APIs.

## 7. Quick revision

- Lambda = `(args) -> body`, needs a functional interface (one abstract method).
- Predicate (test), Function (apply), Consumer (accept), Supplier (get), BiFunction, UnaryOperator, BinaryOperator.
- Method references: `Class::static`, `obj::method`, `Class::instanceMethod`, `Class::new`.
- Captured variables must be effectively final.
- Optional for return types; `orElseGet` for expensive defaults; never a bare `get()`.
