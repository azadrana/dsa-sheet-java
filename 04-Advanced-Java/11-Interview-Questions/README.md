# 11 - Advanced Java Interview Questions (Rapid Revision)

## A. Multithreading & concurrency

1. **Process vs thread?** Separate memory vs shared heap with its own stack.
2. **Ways to create a thread?** Extend Thread, implement Runnable, Callable + ExecutorService (preferred), CompletableFuture.
3. **`start()` vs `run()`?** New thread vs a plain method call.
4. **Thread states?** NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED.
5. **`sleep` vs `wait`?** Keeps locks vs releases the lock (inside synchronized, woken by notify).
6. **`synchronized` vs `volatile`?** Mutual exclusion + visibility vs visibility only.
7. **What is a race condition?** A wrong result caused by unsynchronized access to shared mutable state.
8. **What is a deadlock and how do you avoid it?** Circular wait for locks. Use a consistent lock order, `tryLock` with a timeout, fewer/shorter locks.
9. **`synchronized` vs `ReentrantLock`?** Implicit and simple vs explicit with tryLock, fairness, interruptible waits and conditions.
10. **What is an ExecutorService?** A thread pool API. Use `submit`, `invokeAll`, `shutdown`.
11. **Callable vs Runnable?** Returns a value and can throw checked exceptions vs neither.
12. **Future vs CompletableFuture?** Blocking `get()` vs non-blocking chaining/combining/error handling.
13. **What do CountDownLatch, CyclicBarrier and Semaphore do?** Wait for N events / N threads meet (reusable) / limit concurrent access.
14. **How does ConcurrentHashMap work?** CAS + per-bucket locking (Java 8), lock-free reads, no nulls.
15. **What is CAS / Atomic classes?** Compare-and-swap, lock-free updates (`AtomicInteger.incrementAndGet`).
16. **What is ThreadLocal?** A per-thread copy of a variable (user context, date formatters). Call `remove()` in pools to avoid leaks.
17. **What are virtual threads?** Java 21 lightweight threads for massive blocking I/O.
18. **Why must you shut down an ExecutorService?** Its non-daemon threads keep the JVM alive.
19. **What is the Java Memory Model / happens-before?** Rules that say when one thread's writes are visible to another (`volatile`, `synchronized`, `Thread.start/join` create happens-before edges).
20. **What is the ForkJoinPool?** A work-stealing pool used by parallel streams and `CompletableFuture` defaults.

## B. Java 8+ functional and streams

21. **What is a functional interface?** One abstract method. Examples: Predicate, Function, Consumer, Supplier.
22. **Lambda vs anonymous class?** Shorter, no own `this`, only for functional interfaces.
23. **What are method references?** `Class::static`, `obj::method`, `Class::instanceMethod`, `Class::new`.
24. **Why default methods?** To evolve interfaces without breaking existing implementations.
25. **What is Optional for?** Explicitly modelling an absent value in return types.
26. **Stream vs collection?** Lazy, single-use pipeline vs stored data.
27. **Intermediate vs terminal operations?** Lazy (filter/map) vs triggering (collect/count).
28. **map vs flatMap?** 1→1 vs 1→many, flattened.
29. **groupingBy vs partitioningBy?** Many groups vs true/false.
30. **When should you use parallel streams?** Big, CPU-heavy, stateless work, after measuring.
31. **How do you find the second highest salary with streams?** `distinct().sorted(reverseOrder()).skip(1).findFirst()`.
32. **`orElse` vs `orElseGet`?** Eager vs lazy default.

## C. Modern Java

33. **What's new in Java 17?** Sealed classes, records and pattern matching (final), text blocks, switch expressions.
34. **What's new in Java 21?** Virtual threads, pattern-matching switch, record patterns, sequenced collections.
35. **Record vs Lombok `@Data`?** Language-level immutable vs a mutable generated class.
36. **What are sealed classes?** A restricted hierarchy, which allows exhaustive switches.

## D. JVM & GC

37. **JVM memory areas?** Heap, Metaspace, stacks, PC registers, native stacks.
38. **Class loaders and delegation?** Bootstrap → Platform → Application; ask the parent first.
39. **What does the JIT do?** Compiles hot bytecode to native code.
40. **How does GC work?** Mark reachable objects from roots, sweep the rest, compact; generational.
41. **Minor vs major GC?** Young vs old generation.
42. **Default GC?** G1 (Java 9+). ZGC for ultra-low pauses.
43. **OutOfMemoryError: how do you investigate?** Heap dump (`-XX:+HeapDumpOnOutOfMemoryError`), MAT, find leaks.
44. **High CPU in production: what do you do?** `top -H` → find the hot thread → `jstack` thread dumps → match the thread ids.
45. **`-Xms` / `-Xmx` / `-Xss`?** Initial heap / max heap / thread stack size.

## E. Design patterns & principles

46. **Thread-safe singleton?** Double-checked locking with volatile, holder class, or enum.
47. **How can a singleton be broken?** Reflection, serialization, cloning (enum prevents all three).
48. **Factory vs Builder?** Which class to create vs how to assemble a complex object.
49. **Decorator vs Proxy vs Adapter?** Add behaviour / control access / convert the interface.
50. **Strategy pattern example?** `Comparator`, payment or discount strategies.
51. **Observer in Spring?** `ApplicationEventPublisher` + `@EventListener`.
52. **Patterns used by Spring?** Singleton, Factory, Proxy, Template, Observer, Front Controller, DI.
53. **SOLID?** SRP, OCP, LSP, ISP, DIP (one example each).
54. **Dependency inversion vs injection?** Principle vs technique.

## F. Reflection, annotations, serialization, JDBC

55. **What is reflection used for?** Frameworks (DI, ORM, testing, JSON).
56. **Annotation retention policies?** SOURCE, CLASS, RUNTIME.
57. **How does Spring create proxies?** JDK dynamic proxy (interfaces) or CGLIB (classes).
58. **What are `transient` and `serialVersionUID`?** Skip a field / version check for serialization.
59. **Statement vs PreparedStatement?** PreparedStatement is precompiled and injection-safe.
60. **Connection pooling?** Reuse connections (HikariCP).

## G. Scenario questions

61. **An API calls 3 independent services sequentially and takes 900 ms. How do you improve it?** Call them in parallel with `CompletableFuture.supplyAsync` on a dedicated pool + `allOf`, so latency ≈ the slowest call (~300 ms).
62. **A counter shared by request threads gives wrong totals. Fix?** `AtomicLong`/`LongAdder`, or synchronized. In a distributed setup, Redis `INCR`.
63. **A cache map grows until OutOfMemoryError. Fix?** Bound it with eviction (LRU via `LinkedHashMap`, Caffeine), TTLs, or weak references.
64. **Two services occasionally freeze forever. What do you check?** Take a thread dump; look for a deadlock (jstack reports "Found one Java-level deadlock") and fix the lock ordering.
65. **A report job is slow over 10 million rows in memory. Options?** Stream/paginate from the DB, parallelise CPU work, use primitive streams to avoid boxing, and push aggregation into SQL.
