# 04 - Strings

> `String` is the most used class in Java and a classic interview topic: immutability,
> the String pool, `==` vs `equals`, and `StringBuilder` vs `StringBuffer`.

## 1. String is immutable

Once created, a `String` object **never changes**. Methods like `toUpperCase()`, `replace()` and
`substring()` return a **new** string.

```java
String name = "hello";
name.toUpperCase();          // result thrown away, name is still "hello"
name = name.toUpperCase();   // now name points to a new "HELLO" object
```

**Why immutable?**
1. **String pool**: many variables can safely share one object.
2. **Security**: file paths, URLs, DB credentials and class names can't be changed after validation.
3. **Thread-safe** without locks.
4. **Cached hashCode**: computed once, so Strings make fast HashMap keys.

## 2. String pool

A special area in the heap that stores **one copy of each literal**.

```
String a = "java";              ┌──── String Pool ────┐
String b = "java";   a, b ────► │      "java"         │
String c = new String("java");  └─────────────────────┘
                     c ───────► "java"  (separate object on the heap)
```

| Code | Objects created |
|------|-----------------|
| `String s = "java";` | 0 or 1 (reused if already in the pool) |
| `String s = new String("java");` | 1 or 2 (heap object + pool literal if new) |
| `s.intern()` | returns the pooled copy |

## 3. `==` vs `equals()`

- `==` compares **references** (same object?).
- `equals()` compares **content** (same characters?).
- **Always use `equals()`** for strings. `"literal".equals(variable)` is null-safe.

## 4. String vs StringBuilder vs StringBuffer

| | String | StringBuilder | StringBuffer |
|---|--------|---------------|--------------|
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | **No** | Yes (synchronized) |
| Speed | slow for repeated changes | **fastest** | slower (locking) |
| Use | fixed text, keys | building strings in a loop (single thread) | legacy multi-threaded code |

`s += x` inside a loop copies the whole string every time, **O(n²)** in total. Use `StringBuilder`.

## 5. Methods you must know

| Method | Example → result |
|--------|------------------|
| `length()`, `charAt(i)` | `"Java".charAt(0)` → `'J'` |
| `substring(begin, end)` | `"Java".substring(1, 3)` → `"av"` (end excluded) |
| `indexOf`, `lastIndexOf`, `contains` | `"Java".indexOf('a')` → `1` |
| `equals`, `equalsIgnoreCase`, `compareTo` | `"a".compareTo("b")` → negative |
| `toUpperCase`, `toLowerCase`, `trim`, `strip` | |
| `replace`, `replaceAll` (regex) | |
| `split(regex)`, `String.join` | `"a,b".split(",")` → `["a","b"]` |
| `toCharArray()`, `String.valueOf(chars)` | |
| `isEmpty()`, `isBlank()` (Java 11) | `"  ".isBlank()` → `true` |
| `repeat(n)` (Java 11) | `"ab".repeat(2)` → `"abab"` |
| `String.format`, `formatted` | `"%d items".formatted(3)` |
| `chars()` | stream of characters |

Text blocks (Java 15+) for multi-line strings: `"""` … `"""`.

Code: [StringsDemo.java](StringsDemo.java) has the pool, immutability, a String vs StringBuilder timing test and every method above.

## 6. Interview questions

1. **Why is String immutable?** Pool sharing, security, thread-safety and hashCode caching.
2. **How many objects does `new String("abc")` create?** Up to two: one on the heap, plus the literal in the pool if it isn't there already.
3. **`==` vs `equals()`?** Reference vs content.
4. **StringBuilder vs StringBuffer?** Same API. StringBuffer is synchronized (thread-safe, slower); StringBuilder is not (faster). Use StringBuilder.
5. **Why is String a popular HashMap key?** It is immutable and caches its hash, so the hash never changes and lookups are fast.
6. **Is `"a" + "b" == "ab"` true?** Yes. Compile-time constants are joined by the compiler and pooled. With a variable (`x + "b"`) it is built at runtime, so `==` gives false.
7. **Why prefer `char[]` over String for passwords?** You can wipe a `char[]` after use; a String stays in memory (and maybe in the pool) until garbage collected.
8. **How do you reverse a string?** `new StringBuilder(s).reverse().toString()`, or two pointers on a `char[]`.

## 7. Quick revision

- Immutable → pool, security, thread-safe, cached hash.
- Literals go to the pool; `new` always creates a heap object.
- Use `equals()`, not `==`.
- Building strings in a loop → `StringBuilder` (StringBuffer only for legacy thread-safe code).
- `substring(begin, end)`: end is exclusive.
