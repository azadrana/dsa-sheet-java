# 08 - Generics

> Generics let a class or method work with **any type** while the compiler still checks types.
> `List<String>` can only hold Strings: errors show up at **compile time**, not at runtime,
> and you never need casts.

## 1. Why generics?

```java
// Before Java 5 (raw types)
List list = new ArrayList();
list.add("hi"); list.add(5);
String s = (String) list.get(1);   // ClassCastException at RUNTIME

// With generics
List<String> list = new ArrayList<>();
list.add(5);                       // COMPILE error, caught early
String s = list.get(0);            // no cast
```

Benefits: type safety, no casts, reusable code (`Box<T>`, `Pair<K, V>`).

## 2. Syntax

| What | Example |
|------|---------|
| Generic class | `class Box<T> { T value; }` → `Box<String> b = new Box<>();` |
| Multiple params | `class Pair<K, V>` |
| Generic method | `static <T> void print(T[] items)` |
| Bounded type | `<T extends Number>`: T must be Number or a subclass |
| Multiple bounds | `<T extends Number & Comparable<T>>` |
| Diamond | `new ArrayList<>()`: the type is inferred |

Naming convention: `T` type, `E` element, `K` key, `V` value, `R` return, `N` number.

## 3. Wildcards and PECS

`List<Integer>` is **not** a `List<Number>`, even though Integer is a Number (otherwise you could add a
Double into a list of Integers). Wildcards solve this:

| Wildcard | Accepts | You can |
|----------|---------|---------|
| `List<?>` | a list of anything | read as `Object` |
| `List<? extends Number>` | `List<Integer>`, `List<Double>` … | **read** as Number, **not add** |
| `List<? super Integer>` | `List<Integer>`, `List<Number>`, `List<Object>` | **add** Integers, read only as Object |

**PECS: Producer Extends, Consumer Super.**
- If the parameter **gives** you items (you read from it) → `? extends T`
- If the parameter **takes** items (you write into it) → `? super T`
- Example from the JDK: `Collections.copy(List<? super T> dest, List<? extends T> src)`

## 4. Type erasure

Generics exist only at compile time. The compiler checks types, then **erases** them:
`List<String>` and `List<Integer>` both become plain `List` in bytecode.

Consequences:
- `new T()` and `new T[10]` are not allowed.
- You can't use primitives: `List<int>` ✗, use `List<Integer>`.
- `instanceof List<String>` ✗ (only `instanceof List<?>`).
- You can't overload `f(List<String>)` and `f(List<Integer>)`, because both erase to the same signature.
- Static fields can't use the class's type parameter.

Code: [GenericsDemo.java](GenericsDemo.java) has a generic class/method, bounded types, wildcards (PECS), raw-type failure and erasure.

## 5. Interview questions

1. **Why use generics?** Compile-time type safety, no casts, reusable code.
2. **What is type erasure?** Generic type information is removed after compilation, for backward compatibility with old bytecode.
3. **Can generics use primitives?** No. Use wrappers (autoboxing does the conversion).
4. **Is `List<Integer>` a subtype of `List<Number>`?** No. Generics are invariant. Use `List<? extends Number>`.
5. **What is PECS?** Producer Extends, Consumer Super: read from `? extends`, write to `? super`.
6. **`<T extends Comparable<T>>`, what does it mean?** T must be comparable with itself, so you can call `compareTo` inside the method.
7. **Can you create a generic array?** Not directly (`new T[]`). Use `(T[]) new Object[n]` with an unchecked cast, or just use a `List<T>`.

## 6. Quick revision

- Generics = compile-time type checking, no casts.
- `<T>` class / method; bounded `<T extends X>`.
- `? extends` = read (producer), `? super` = write (consumer).
- Erased at runtime: no `new T()`, no primitives, no `instanceof List<String>`.
