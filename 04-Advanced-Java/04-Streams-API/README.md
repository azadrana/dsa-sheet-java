# 04 - Streams API (Java 8)

> A stream is a **pipeline** for processing a collection declaratively: say *what* you want
> (filter, transform, group) instead of writing loops. Stream questions appear in almost
> every Java interview.

## 1. Anatomy of a stream pipeline

```
 source            intermediate operations (lazy)           terminal operation (runs it)
 employees.stream() .filter(e -> e.age() > 30) .map(Employee::name) .toList()
```

1. **Source**: `collection.stream()`, `Arrays.stream(arr)`, `Stream.of(...)`, `IntStream.range(a, b)`, `Stream.iterate`.
2. **Intermediate** operations return a new stream and are **lazy**: nothing runs until a terminal operation.
3. **Terminal** operation produces a result or side effect. After it, the stream is **consumed** (it can't be reused).

Streams **don't modify** the source collection and don't store data.

## 2. Operations cheat sheet

| Intermediate | Does |
|--------------|------|
| `filter(predicate)` | keep matching elements |
| `map(function)` | transform each element |
| `flatMap(function)` | each element → stream, then flatten |
| `distinct()` | remove duplicates (uses equals/hashCode) |
| `sorted()` / `sorted(comparator)` | sort |
| `limit(n)` / `skip(n)` | first n / drop first n |
| `peek(consumer)` | look at elements (debugging) |
| `mapToInt / mapToDouble / boxed` | switch between object and primitive streams |

| Terminal | Returns |
|----------|---------|
| `collect(collector)`, `toList()` (Java 16) | a collection / map / string |
| `forEach(consumer)` | nothing |
| `count()`, `sum()`, `average()`, `min()`, `max()` | numbers / Optional |
| `reduce(identity, accumulator)` | a single combined value |
| `anyMatch / allMatch / noneMatch` | boolean (short-circuit) |
| `findFirst / findAny` | Optional (short-circuit) |

## 3. Collectors you must know

| Collector | Example |
|-----------|---------|
| `toList()`, `toSet()` | |
| `toMap(keyFn, valueFn)` | throws on duplicate keys unless you pass a merge function |
| `joining(", ")` | "a, b, c" |
| `groupingBy(classifier)` | `Map<K, List<T>>` |
| `groupingBy(classifier, counting())` | count per group |
| `groupingBy(classifier, averagingDouble(...))` | average per group |
| `groupingBy(classifier, mapping(fn, toList()))` | transform the values in each group |
| `groupingBy(classifier, maxBy(comparator))` | top per group |
| `partitioningBy(predicate)` | `Map<Boolean, List<T>>` (two groups) |
| `collectingAndThen(collector, finisher)` | post-process the result |
| `summarizingInt(...)` | count, sum, min, max, average in one go |

## 4. map vs flatMap

```
map:      ["hi there", "good day"] → [["hi","there"], ["good","day"]]   (stream of arrays)
flatMap:  ["hi there", "good day"] → ["hi", "there", "good", "day"]      (one flat stream)
```

## 5. Lazy evaluation and short-circuiting

```java
numbers.stream().peek(...).filter(n -> n > 7).findFirst();
```
Processes `5, 3, 8` and stops at the first match; the rest are never touched. Elements flow through
the whole pipeline **one at a time**, not stage by stage.

## 6. Parallel streams

`list.parallelStream()` or `.parallel()` splits work across the common ForkJoinPool.
- Good for: large data, CPU-heavy, stateless operations (sum of 10 million numbers).
- Bad for: small lists, I/O calls, order-dependent logic, shared mutable state (race conditions!),
  `LinkedList` sources (hard to split).
- Always measure. Parallel is often **slower** for small inputs.

## 7. Code

| File | What's inside |
|------|---------------|
| [StreamsBasics.java](StreamsBasics.java) | creating streams, every common operation, collectors, laziness, single use, parallel |
| [StreamInterviewQuestions.java](StreamInterviewQuestions.java) | **20 classic interview questions**: highest/second-highest salary, group by department, average/top per department, partitioning, char frequency, first non-repeated char, duplicates, word count … |

## 8. Common mistakes

- Reusing a stream → `IllegalStateException`.
- Modifying the source collection inside a stream operation.
- `Collectors.toMap` with duplicate keys → `IllegalStateException`; add a merge function `(a, b) -> a`.
- `stream().toList()` (Java 16) is **unmodifiable**; `Collectors.toList()` makes an ArrayList.
- Using `forEach` to add into an external list. Use `collect` instead.
- `Optional.get()` on an empty result from `max`/`findFirst`.

## 9. Interview questions

1. **Collection vs Stream?** A collection stores data (eager, reusable). A stream computes on demand (lazy, single use, doesn't store).
2. **Intermediate vs terminal operations?** Lazy operations that return a stream vs operations that trigger execution and produce a result.
3. **map vs flatMap?** One-to-one transform vs one-to-many, then flatten.
4. **findFirst vs findAny?** First in encounter order vs any element (faster in parallel streams).
5. **What is lazy evaluation in streams?** Intermediate operations run only when a terminal operation is called, and only on the elements needed.
6. **When should you use parallel streams?** Large, CPU-bound, stateless, splittable data, and only after measuring.
7. **`reduce` example?** `numbers.stream().reduce(0, Integer::sum)`: identity + accumulator.
8. **How do you find the second highest salary?** `map(salary).distinct().sorted(reverseOrder()).skip(1).findFirst()`.
9. **groupingBy vs partitioningBy?** Any number of groups by a key vs exactly two groups (true/false).
10. **Can a stream be infinite?** Yes: `Stream.iterate`/`generate`. Limit it with `limit()` or a short-circuit operation.

## 10. Quick revision

- source → intermediate (lazy) → terminal (runs, consumes the stream).
- filter, map, flatMap, distinct, sorted, limit/skip → collect, reduce, count, match, find.
- groupingBy(+ counting / averaging / mapping / maxBy), partitioningBy, joining, toMap(+merge).
- Streams don't change the source and can't be reused.
- Parallel only for big CPU-heavy stateless work.
