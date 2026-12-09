# 05 - Modern Java Features (Java 9 → 21)

> Companies use Java 17 or 21 today. Interviewers expect you to know the **LTS** releases
> (8, 11, 17, 21) and what each one added.

## 1. Releases at a glance

| Version | LTS | Key features |
|---------|-----|--------------|
| **8** (2014) | ✅ | lambdas, streams, Optional, functional interfaces, default methods, `java.time` |
| 9 | | **modules** (JPMS), `List.of / Set.of / Map.of`, JShell, `takeWhile/dropWhile`, private interface methods |
| 10 | | `var` local type inference |
| **11** (2018) | ✅ | `String.isBlank/strip/lines/repeat`, `HttpClient`, run a single file with `java File.java`, `Predicate.not` |
| 12–13 | | switch expressions (preview), text blocks (preview) |
| 14 | | **switch expressions** (final), helpful NullPointerException messages, records (preview) |
| 15 | | **text blocks** |
| 16 | | **records**, **pattern matching for instanceof**, `Stream.toList()` |
| **17** (2021) | ✅ | **sealed classes**, strong encapsulation of JDK internals, new macOS rendering, removal of applets/RMI activation |
| **21** (2023) | ✅ | **virtual threads**, **record patterns**, **pattern matching for switch**, **sequenced collections**, generational ZGC |
| 25 (2025) | ✅ | compact source files / instance main methods, scoped values, flexible constructor bodies |

## 2. Features explained

### `var` (10)
```java
var list = new ArrayList<String>();   // compiler infers ArrayList<String>
```
Local variables only (not fields, parameters or return types). Still statically typed. Use when the type is obvious.

### Records (16)
```java
record Point(int x, int y) { }
```
Immutable data class: private final fields, constructor, accessors `x()`, `equals`, `hashCode`, `toString`.
Compact constructor for validation. Perfect for **DTOs**. Final, and can't extend another class.

### Sealed classes (17)
```java
sealed interface Shape permits Circle, Square { }
```
Only the listed types can implement it, so the compiler knows **all** possible subtypes.
Great for modelling closed hierarchies (payment types, events) together with pattern matching.

### Pattern matching for instanceof (16)
```java
if (obj instanceof String s && s.length() > 3) { ... }   // no manual cast
```

### Switch expressions (14)
```java
String type = switch (day) {
    case SATURDAY, SUNDAY -> "Weekend";
    default -> { yield "Weekday"; }
};
```
Returns a value, uses arrows (no fall-through, no `break`), and must be exhaustive.

### Text blocks (15)
Multi-line strings with `"""`, good for SQL, JSON and HTML. Indentation is stripped automatically.

### Java 21 highlights (code shown here, not compiled in this repo, which targets Java 17)

**Virtual threads**: millions of cheap threads for blocking I/O:
```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    IntStream.range(0, 10_000).forEach(i -> executor.submit(() -> callRemoteService(i)));
}
```

**Pattern matching for switch + record patterns**:
```java
double area = switch (shape) {
    case Circle(double r)           -> Math.PI * r * r;     // deconstructs the record
    case Square(double side)        -> side * side;
    case Rectangle(double w, double h) -> w * h;            // no default needed: Shape is sealed
};
```

**Sequenced collections**: `list.getFirst()`, `list.getLast()`, `list.reversed()`, `addFirst`, `addLast`
on List, Deque, LinkedHashSet and LinkedHashMap.

Code: [ModernJavaDemo.java](ModernJavaDemo.java) has var, factory methods, records, sealed + instanceof patterns, switch expressions, text blocks, the new String/Stream/Optional methods and helpful NPEs.

## 3. Interview questions

1. **Which Java version do you use, and what's new in it?** Name an LTS version (17/21) and 3–4 features from the table.
2. **What is a record? Can it be mutable?** An immutable data carrier. Fields are final, but a field that refers to a mutable object (like a List) can still change inside, so use `List.copyOf`.
3. **Why sealed classes?** To restrict the hierarchy. The compiler can check that a switch covers every subtype (exhaustiveness).
4. **What are virtual threads? Do they make CPU work faster?** Lightweight JVM-managed threads for scalable blocking I/O. No, they don't speed up CPU-bound work.
5. **Does `var` make Java dynamically typed?** No. The type is inferred at compile time and fixed.
6. **Switch statement vs switch expression?** An expression returns a value, uses `->` with no fall-through, and must be exhaustive.
7. **Java 8 vs Java 11 vs 17?** 8: lambdas/streams. 11: HttpClient, String methods, `var` in lambdas. 17: sealed, records, pattern matching (finalized in 16/17).

## 4. Quick revision

- LTS: 8, 11, 17, 21, 25.
- 9 `List.of`, 10 `var`, 14 switch expressions, 15 text blocks, 16 records + instanceof patterns, 17 sealed.
- 21: virtual threads, record patterns, pattern-matching switch, sequenced collections.
