# 11 - Core Java Interview Questions (Rapid Revision)

> Short, interview-ready answers. Read the question, answer it out loud, then check.
> Each lesson folder has more detail.

## A. Basics

1. **JDK vs JRE vs JVM?** JDK = tools + JRE; JRE = JVM + libraries; JVM runs bytecode.
2. **Why is Java platform independent?** It compiles to bytecode that any OS's JVM can run.
3. **What is the JIT compiler?** Part of the JVM that compiles hot bytecode to native code at runtime for speed.
4. **How many primitive types?** 8: byte, short, int, long, float, double, char, boolean.
5. **Default values?** 0 / 0.0 / false / '\u0000' for primitive fields, null for references. Local variables have **no** default and must be initialised.
6. **`int` vs `Integer`?** Primitive vs object wrapper (nullable, usable in collections).
7. **What is type casting?** Widening (automatic) vs narrowing (explicit, may lose data).
8. **`i++` vs `++i`?** Use then increment vs increment then use.
9. **`break` vs `continue`?** Exit the loop vs skip to the next iteration.
10. **Can we declare main as `private`?** It compiles, but the JVM won't start it ("main method not found").

## B. OOP

11. **4 pillars?** Encapsulation, inheritance, polymorphism, abstraction.
12. **Overloading vs overriding?** Same name with different params (compile time) vs same signature in a child (run time).
13. **Can we override static / private / final methods?** No / no / no.
14. **Abstract class vs interface?** State + constructor + single inheritance vs contract + multiple implementation (+ default methods).
15. **Why no multiple inheritance of classes?** The diamond problem.
16. **What is a marker interface?** An interface with no methods that tags a class (`Serializable`, `Cloneable`).
17. **What is a functional interface?** Exactly one abstract method (`Runnable`, `Comparator`), so it can be implemented by a lambda.
18. **Association vs aggregation vs composition?** Uses / has-a (independent parts) / owns (parts die with the whole).
19. **Can a constructor be private?** Yes (Singleton, utility classes).
20. **Can a constructor be inherited or overridden?** No.

## C. Keywords

21. **static?** Class-level, shared by all objects.
22. **final / finally / finalize?** No change / always-run block / deprecated GC hook.
23. **this vs super?** Current object vs parent part.
24. **transient?** Field skipped during serialization.
25. **volatile?** Every read/write goes to main memory (visibility across threads), no atomicity.
26. **synchronized?** One thread at a time per lock (method or block).
27. **instanceof?** Runtime type check; with a pattern variable since Java 16.

## D. Strings

28. **Why is String immutable?** Pool, security, thread-safety, cached hash.
29. **String pool?** A heap area that stores one copy of each literal.
30. **`==` vs `equals`?** Reference vs content.
31. **String vs StringBuilder vs StringBuffer?** Immutable / mutable and fast / mutable and synchronized.
32. **How many objects does `new String("a")` create?** One or two.
33. **What does `intern()` do?** Returns the pooled copy of the string.

## E. Object class

34. **equals–hashCode contract?** Equal objects → equal hash codes.
35. **What if you override only equals?** Hash-based collections break.
36. **Shallow vs deep copy?** Nested objects shared vs copied.
37. **How do you make an immutable class?** final class, private final fields, no setters, defensive copies.
38. **What is a record?** A compact immutable data class (Java 16).

## F. Exceptions

39. **Checked vs unchecked?** Compiler-enforced vs RuntimeException.
40. **throw vs throws?** Throw an object vs declare in the signature.
41. **Does finally run after return?** Yes, except after `System.exit()`.
42. **try-with-resources?** Auto-closes `AutoCloseable` resources in reverse order.
43. **Error vs Exception?** JVM-level (don't catch) vs application-level.
44. **Custom exception?** Extend Exception (checked) or RuntimeException (unchecked).
45. **Rule when overriding?** The child can't throw broader checked exceptions.

## G. Collections

46. **ArrayList vs LinkedList?** Array (O(1) get) vs doubly linked list (O(1) at the ends).
47. **HashMap internals?** Buckets, hash & (n−1), chaining, tree after 8 entries, resize at 0.75.
48. **HashMap vs Hashtable vs ConcurrentHashMap?** Unsynchronized / fully synchronized (legacy) / concurrent (fine-grained).
49. **HashMap vs TreeMap vs LinkedHashMap?** Unordered / sorted / insertion order.
50. **HashSet internally?** A HashMap with dummy values.
51. **Fail-fast vs fail-safe?** Throws CME vs iterates a snapshot.
52. **Comparable vs Comparator?** Natural order inside the class vs external custom order.
53. **`Collection` vs `Collections`?** Interface vs utility class.
54. **How do you remove while iterating?** `Iterator.remove()` or `removeIf`.
55. **`List.of` vs `Arrays.asList`?** Immutable vs fixed-size (set allowed).

## H. Generics & wrappers

56. **Why generics?** Compile-time type safety, no casts.
57. **Type erasure?** Generic types removed after compilation.
58. **PECS?** Producer extends, consumer super.
59. **Integer cache?** −128 to 127 cached by `valueOf`.
60. **Autoboxing pitfall?** Unboxing null → NPE; `==` on wrappers.

## I. Memory

61. **Stack vs heap?** Frames and references vs objects.
62. **Pass-by-value or reference?** Always by value (a copy of the reference for objects).
63. **When is an object eligible for GC?** When it's unreachable from GC roots.
64. **Can we force GC?** No, `System.gc()` is a hint.
65. **StackOverflowError vs OutOfMemoryError?** Recursion depth vs heap full.

## J. Predict the output (tricky)

```java
// 1
String s1 = "Java", s2 = "Ja" + "va", s3 = new String("Java");
System.out.println((s1 == s2) + " " + (s1 == s3));      // true false
```
```java
// 2
Integer a = 1000, b = 1000;
System.out.println(a == b);                             // false (outside the cache)
```
```java
// 3
System.out.println(1 + 2 + "3" + 4 + 5);                // "3345" (left to right: 3, then string concat)
```
```java
// 4
static int test() { try { return 1; } finally { return 2; } }
System.out.println(test());                             // 2 (finally's return wins; never do this)
```
```java
// 5
System.out.println(0.1 + 0.2 == 0.3);                   // false (floating point); use BigDecimal
```
```java
// 6
char c = 'A';
System.out.println(c + 1);                              // 66 (char promoted to int)
System.out.println((char) (c + 1));                     // B
```
```java
// 7
List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
list.remove(1);                                         // removes INDEX 1 → [1, 3]
list.remove(Integer.valueOf(1));                        // removes VALUE 1 → [3]
```
```java
// 8
String s = null;
System.out.println(s + "x");                            // "nullx" (no NPE for concatenation)
System.out.println("x".equals(s));                      // false (null-safe order)
```

## K. Scenario questions

66. **Your HashMap lookups return null for keys you inserted. Why?** The key class overrides `equals` without `hashCode`, or the key was mutated after insertion.
67. **A loop building a big string is slow. Fix?** Use `StringBuilder` instead of `+=`.
68. **How do you store money?** `BigDecimal` (or `long` paise), never `double`.
69. **How do you keep a list unmodifiable when returning it from a getter?** `List.copyOf(list)` or `Collections.unmodifiableList`.
70. **Many threads update a shared map. What do you use?** `ConcurrentHashMap` and its atomic methods (`merge`, `compute`).
