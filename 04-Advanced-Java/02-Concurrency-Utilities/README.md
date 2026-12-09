# 02 - Concurrency Utilities (java.util.concurrent)

> Creating raw threads by hand doesn't scale. Real applications (and Spring Boot) use
> **thread pools**, **futures** and **concurrent collections** from `java.util.concurrent`.

## 1. Executor framework (thread pools)

Creating a thread is expensive. A **pool** keeps N threads alive and feeds them tasks from a queue.

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
Future<Integer> f = pool.submit(() -> compute());   // Callable → Future
int result = f.get();                               // blocks until ready
pool.shutdown();                                    // always shut down!
```

| Factory | Behaviour | Use |
|---------|-----------|-----|
| `newFixedThreadPool(n)` | n threads, unbounded queue | CPU-bound work (n ≈ cores) |
| `newCachedThreadPool()` | creates threads as needed, reuses idle ones | many short tasks (risky: unbounded threads) |
| `newSingleThreadExecutor()` | one thread, tasks run in order | sequential background work |
| `newScheduledThreadPool(n)` | delayed / periodic tasks | heartbeats, cleanup jobs |
| `newVirtualThreadPerTaskExecutor()` (Java 21) | one virtual thread per task | huge numbers of blocking I/O tasks |

In production, configure `ThreadPoolExecutor` directly (core size, max size, **bounded** queue, rejection
policy), so a traffic spike can't fill memory with queued tasks.

**Pool size rule of thumb:** CPU-bound ≈ number of cores; I/O-bound ≈ cores × (1 + wait time / compute time).

## 2. Runnable vs Callable, Future

| | Runnable | Callable |
|---|----------|----------|
| Method | `void run()` | `V call() throws Exception` |
| Returns | nothing | a value (via `Future<V>`) |
| Checked exceptions | can't throw | can throw |

`Future`: `get()` (blocks), `get(timeout)`, `cancel(true)`, `isDone()`.
Its limitation: you can't chain steps without blocking. That's what CompletableFuture is for.

## 3. CompletableFuture (async pipelines)

| Method | Meaning |
|--------|---------|
| `supplyAsync(supplier, executor)` | start an async task that returns a value |
| `thenApply(fn)` | transform the result (like `map`) |
| `thenCompose(fn)` | next **async** step that depends on the result (like `flatMap`) |
| `thenCombine(other, fn)` | combine two independent futures |
| `thenAccept(consumer)` | use the result, return nothing |
| `exceptionally(fn)` / `handle(fn)` | fallback on error |
| `allOf(...)` / `anyOf(...)` | wait for all / the first |
| `join()` / `get()` | wait for the result (join throws unchecked exceptions) |

Typical use: call the user service and the order service **in parallel**, then combine. Total time ≈ the slowest call instead of the sum.

Code: [ExecutorsAndFutures.java](ExecutorsAndFutures.java)

## 4. Locks and synchronizers

| Tool | What it does | Example use |
|------|-------------|-------------|
| `ReentrantLock` | explicit lock: `tryLock(timeout)`, fairness, interruptible | avoid deadlock with timeouts |
| `ReentrantReadWriteLock` | many readers **or** one writer | read-heavy cache |
| `StampedLock` | optimistic reads (faster) | high-performance reads |
| `CountDownLatch(n)` | wait until n events happen (one-time) | wait for services to start |
| `CyclicBarrier(n)` | n threads wait for each other, reusable | parallel phases |
| `Semaphore(n)` | at most n threads in a section | connection limit, rate limiting |
| `BlockingQueue` | `put` blocks when full, `take` blocks when empty | producer-consumer |
| `AtomicInteger`, `AtomicLong`, `LongAdder` | lock-free counters (CAS) | metrics, counters |

**synchronized vs ReentrantLock**: synchronized is simpler and auto-released. ReentrantLock adds tryLock,
timeouts, fairness and multiple conditions, but you must `unlock()` in `finally`.

Code: [LocksAndSynchronizers.java](LocksAndSynchronizers.java)

## 5. Concurrent collections

| Collection | Notes |
|------------|-------|
| `ConcurrentHashMap` | lock-free reads; CAS + per-bucket locking for writes (Java 8+); use `merge`, `compute`, `putIfAbsent` for atomic updates; no null keys/values |
| `CopyOnWriteArrayList` | copies the array on every write; great when reads ≫ writes (listeners) |
| `ConcurrentLinkedQueue` | lock-free queue |
| `ArrayBlockingQueue`, `LinkedBlockingQueue` | blocking producer-consumer queues |
| `ConcurrentSkipListMap` | sorted, concurrent (like TreeMap) |

**Check-then-act is NOT atomic**, even on a ConcurrentHashMap:
`if (!map.containsKey(k)) map.put(k, v);` has a race. Use `putIfAbsent` / `computeIfAbsent`.

## 6. Virtual threads (Java 21)

Platform threads map 1:1 to OS threads (about 1 MB stack each, so thousands at most). **Virtual threads** are
lightweight threads managed by the JVM, so millions are fine. When a virtual thread blocks on I/O, the JVM parks
it and frees the carrier OS thread. They are great for blocking, I/O-heavy servers ("thread-per-request")
and give no benefit for CPU-heavy work. Spring Boot 3.2+: `spring.threads.virtual.enabled=true`.
(The demos here target Java 17, so they don't use virtual threads.)

## 7. Interview questions

1. **Why use a thread pool?** It reuses threads (no creation cost), limits concurrency and queues tasks.
2. **`execute()` vs `submit()`?** execute takes a Runnable and returns nothing; submit returns a Future, and exceptions are captured in it.
3. **`shutdown()` vs `shutdownNow()`?** Finish queued tasks and stop accepting new ones vs interrupt running tasks and return the queued ones.
4. **Future vs CompletableFuture?** Future can only block with `get()`. CompletableFuture chains, combines and handles errors without blocking.
5. **`thenApply` vs `thenCompose`?** Sync transform vs a function that returns another future (flattened).
6. **CountDownLatch vs CyclicBarrier?** One-time countdown by any threads vs a reusable meeting point for a fixed group.
7. **How does ConcurrentHashMap achieve thread-safety?** Java 8+: CAS for empty buckets and `synchronized` on the bucket's first node for collisions, so different buckets can be written in parallel. Reads take no lock.
8. **What is CAS?** Compare-and-swap: a CPU instruction that updates a value only if it still equals the expected old value, retrying otherwise. Lock-free.
9. **Why is `Executors.newFixedThreadPool` risky in production?** Its queue is unbounded, so under overload memory fills up. Use `ThreadPoolExecutor` with a bounded queue and a rejection policy.
10. **What are virtual threads?** JVM-managed lightweight threads (Java 21) for scalable blocking I/O.

## 8. Quick revision

- ExecutorService + Callable/Future; always `shutdown()`.
- CompletableFuture: supplyAsync → thenApply / thenCompose / thenCombine → exceptionally → join.
- ReentrantLock (tryLock, unlock in finally), ReadWriteLock, CountDownLatch, Semaphore, BlockingQueue.
- ConcurrentHashMap: atomic `merge`/`compute`; check-then-act is a race.
- Virtual threads (Java 21) for blocking I/O at scale.
