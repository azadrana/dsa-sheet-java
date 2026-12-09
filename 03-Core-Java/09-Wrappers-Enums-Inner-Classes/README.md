# 09 - Wrapper Classes, Enums & Nested Classes

## 1. Wrapper classes

Each primitive has an object version: `int → Integer`, `long → Long`, `double → Double`,
`char → Character`, `boolean → Boolean`, `byte → Byte`, `short → Short`, `float → Float`.

**Why?** Collections and generics only hold objects (`List<Integer>`, not `List<int>`), wrappers can be
`null` (useful for "no value" in DB entities), and they have utility methods (`Integer.parseInt`).

- **Autoboxing**: `Integer x = 5;` (compiler writes `Integer.valueOf(5)`)
- **Unboxing**: `int y = x;` (compiler writes `x.intValue()`)

### Traps
1. **Integer cache**: `Integer.valueOf` caches **−128 to 127**.
   `Integer a = 127, b = 127; a == b` → true, but with 128 → **false**. Always compare wrappers with `equals()`.
2. **Unboxing null** → `NullPointerException` (for example `int m = map.get("missing");`).
3. Boxing inside hot loops creates many objects, so use primitives for heavy number crunching.

## 2. Enums

A type with a **fixed set of constants**: days, order status, roles.

```java
enum OrderStatus {
    PLACED("Order placed"), SHIPPED("On the way");
    private final String label;
    OrderStatus(String label) { this.label = label; }   // always private
    String label() { return label; }
}
```

- Type-safe (you can't pass a random String or int).
- Can have fields, constructors, methods, and even abstract methods per constant.
- Built-ins: `values()`, `valueOf("NAME")`, `name()`, `ordinal()`.
- Works in `switch`. Comparing with `==` is safe (one instance per constant).
- `EnumMap` / `EnumSet` are very fast collections for enum keys.
- Implicitly `final`, extends `java.lang.Enum`, and can implement interfaces.
- **Enum singleton** is the safest singleton (handles serialization and reflection).
- In JPA, store with `@Enumerated(EnumType.STRING)`, not ORDINAL (reordering constants breaks old data).

## 3. Nested classes

| Kind | Declared | Needs outer object? | Typical use |
|------|----------|---------------------|-------------|
| **Static nested** | `static class X` inside a class | No | Builder, helper types (`Map.Entry`) |
| **Inner** (non-static) | `class X` inside a class | Yes (`outer.new Inner()`) | iterator over the outer's data |
| **Local** | inside a method | — | small helper used once |
| **Anonymous** | `new Interface() { ... }` | — | one-off implementation, mostly replaced by lambdas |

An inner class holds a hidden reference to its outer object, which can cause **memory leaks** when the inner object
lives longer than the outer one. Prefer **static nested** unless you need the outer instance.

Local and anonymous classes (and lambdas) can use local variables only if they are **effectively final**.

Code: [WrappersEnumsInnerClasses.java](WrappersEnumsInnerClasses.java)

## 4. Interview questions

1. **What is autoboxing?** Automatic conversion between a primitive and its wrapper.
2. **Why is `a == b` true for `Integer a = 127, b = 127` but false for 128?** The Integer cache covers −128..127; outside it, `valueOf` creates new objects.
3. **Can an enum have a constructor?** Yes, always private. It runs once per constant.
4. **Can an enum extend a class?** No (it already extends `Enum`), but it can implement interfaces.
5. **Static nested vs inner class?** A static nested class doesn't need or hold an outer instance; an inner class does.
6. **Why must variables used in lambdas/anonymous classes be effectively final?** They capture a copy of the value. If the variable could change, the copy and the original would disagree.
7. **Anonymous class vs lambda?** A lambda only works for functional interfaces (one abstract method), has no own `this`, and is shorter. An anonymous class can implement abstract classes and multiple methods.

## 5. Quick revision

- 8 wrappers; autoboxing/unboxing automatic; compare with `equals`; cache −128..127; unboxing null → NPE.
- Enum = fixed constants + fields/methods; `values()`, `valueOf()`, `ordinal()`; store as STRING in DB.
- Static nested (no outer ref) vs inner (has outer ref) vs local vs anonymous.
