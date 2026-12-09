# 01 - Java Basics

> How Java runs, data types, casting, operators, control flow and arrays: the foundation
> every interview assumes you know.

## 1. JDK, JRE, JVM

```
 You write          javac compiles           JVM runs it on any OS
 Hello.java  ───────────────────►  Hello.class (bytecode)  ───────►  Windows / Linux / Mac
```

| Term | What it is | Contains |
|------|-----------|----------|
| **JVM** (Java Virtual Machine) | runs bytecode; has its own version per OS | class loader, memory areas, interpreter, **JIT** compiler, garbage collector |
| **JRE** (Java Runtime Environment) | what you need to **run** Java | JVM + core libraries |
| **JDK** (Java Development Kit) | what you need to **develop** Java | JRE + compiler (`javac`), debugger, tools |

**"Write once, run anywhere"**: `.class` bytecode is the same on every OS; only the JVM differs.
**JIT (Just-In-Time) compiler**: turns frequently used ("hot") bytecode into native machine code at runtime, for speed.

## 2. Structure of a Java program

```java
public class Hello {                          // file name must be Hello.java
    public static void main(String[] args) {  // entry point
        System.out.println("Hello");
    }
}
```

- `public`: the JVM can call it from outside.
- `static`: no object is needed to call it.
- `void`: returns nothing.
- `String[] args`: command-line arguments.

## 3. Data types

**8 primitives** (store the value directly):

| Type | Size | Default | Range / example |
|------|------|---------|-----------------|
| `byte` | 1 B | 0 | −128 to 127 |
| `short` | 2 B | 0 | −32,768 to 32,767 |
| `int` | 4 B | 0 | about ±2.1 × 10⁹ |
| `long` | 8 B | 0L | about ±9.2 × 10¹⁸ |
| `float` | 4 B | 0.0f | ~7 decimal digits |
| `double` | 8 B | 0.0 | ~15 decimal digits |
| `char` | 2 B | '\u0000' | one UTF-16 char |
| `boolean` | JVM-dependent | false | true / false |

**Reference types** (store an address that points to an object): `String`, arrays, classes, interfaces.
Default value `null`.

> Money? Never use `float`/`double` (`0.1 + 0.2 = 0.30000000000000004`). Use `BigDecimal` or store paise as `long`.

## 4. Type casting

- **Widening (implicit, safe):** `byte → short → int → long → float → double`
- **Narrowing (explicit, may lose data):** `int x = (int) 9.99;` gives `9` (truncated, not rounded).
- **Overflow is silent:** `Integer.MAX_VALUE + 1` gives `-2147483648`. Use `long` or `Math.addExact`.

## 5. Operators worth remembering

| Operator | Note |
|----------|------|
| `/` on ints | drops the decimal: `7 / 2 = 3` |
| `%` | remainder: `7 % 2 = 1`, `-7 % 2 = -1` |
| `x++` vs `++x` | use then increment vs increment then use |
| `&&`, `\|\|` | **short-circuit**: right side skipped if the result is already known |
| `==` | compares values for primitives, **references** for objects |
| `? :` | ternary: `cond ? a : b` |
| `instanceof` | type check: `if (obj instanceof String s)` (pattern matching, Java 16+) |

## 6. Control flow

`if / else if / else`, `switch`, `for`, enhanced `for`, `while`, `do-while` (runs at least once),
`break`, `continue`. Modern **switch expression** (Java 14+):

```java
String type = switch (day) {
    case 1, 7 -> "Weekend";
    default -> "Weekday";
};
```

## 7. Arrays

- Fixed size, zero-indexed, `arr.length` (a field, not a method).
- Default values: `0`, `false`, `null`.
- `int[] b = a;` copies the **reference**. Use `Arrays.copyOf` or `clone()` for a real copy.
- Helpers: `Arrays.toString`, `Arrays.sort`, `Arrays.fill`, `Arrays.asList`, `Arrays.deepToString`.

Code: [JavaBasicsDemo.java](JavaBasicsDemo.java) has every point above with its printed output.

## 8. Interview questions

1. **Is Java platform independent?** Java bytecode is. The JVM is platform-specific.
2. **JDK vs JRE vs JVM?** JDK = JRE + dev tools; JRE = JVM + libraries; JVM runs bytecode.
3. **Is Java pure object-oriented?** No. It has primitive types (and static members), which are not objects.
4. **Why is `main` static?** The JVM calls it before any object exists.
5. **Can we overload `main`?** Yes, but the JVM only calls `public static void main(String[])`.
6. **Size of `char` in Java?** 2 bytes (UTF-16), unlike 1 byte in C.
7. **What happens on int overflow?** It wraps around silently. No exception, unless you use `Math.addExact`.
8. **Is Java pass-by-value or pass-by-reference?** Always pass-by-value. For objects, the value passed is the reference (see [10-Memory-Management](../10-Memory-Management/)).
9. **`var`, is Java dynamically typed now?** No. `var` is type inference at compile time; the type is fixed.

## 9. Quick revision

- JDK ⊃ JRE ⊃ JVM. Bytecode + JVM = platform independence. JIT speeds up hot code.
- 8 primitives; defaults 0 / false / null.
- Widening is automatic; narrowing needs a cast and truncates. Overflow is silent.
- Int division truncates. `&&`/`||` short-circuit.
- Array assignment copies the reference.
