# 01 - Multithreading Basics

> A **thread** is an independent path of execution inside a program. Multithreading lets a
> server handle many requests at once and keeps apps responsive, but shared data must be
> protected or results become wrong.

## 1. Process vs thread

| | Process | Thread |
|---|---------|--------|
| What | a running program | a unit of work inside a process |
| Memory | own memory space | **shares the heap** with other threads; has its own stack |
| Creation cost | heavy | light |
| Communication | IPC (sockets, files) | shared objects (fast but needs care) |

**Concurrency** = dealing with many tasks by switching between them (possible on one core).
**Parallelism** = running tasks at literally the same time (needs multiple cores).

## 2. Creating threads

| Way | Code | Notes |
|-----|------|-------|
| Extend `Thread` | `class T extends Thread { public void run() {...} }` | uses up inheritance, not preferred |
| Implement `Runnable` | `new Thread(() -> work()).start()` | **preferred**, task separate from thread |
| `Callable` + executor | `executor.submit(() -> result)` | returns a value / throws exceptions (next lesson) |

**`start()` vs `run()`**: `start()` creates a new thread that calls `run()`.
Calling `run()` directly runs on the **current** thread, like a normal method call.
Calling `start()` twice throws `IllegalThreadStateException`.

## 3. Thread lifecycle

```
 NEW ──start()──► RUNNABLE ◄──────────────────────┐
                     │                            │
     ┌───────────────┼────────────────┐           │
     ▼               ▼                ▼           │
  BLOCKED        WAITING        TIMED_WAITING     │
 (waiting for   (wait(), join()  (sleep(ms),      │
  a monitor      without          wait(ms),       │
  lock)          timeout)         join(ms))  ─────┘
                     │
                run() ends
                     ▼
                TERMINATED
```

| Method | Effect |
|--------|--------|
| `sleep(ms)` | pause the current thread, **keeps locks** |
| `join()` | wait for another thread to finish |
| `interrupt()` | politely ask a thread to stop (sleeping/waiting threads get `InterruptedException`) |
| `yield()` | hint to let others run (rarely used) |
| `setDaemon(true)` | background thread; the JVM exits without waiting for it |

Code: [ThreadBasics.java](ThreadBasics.java)

## 4. Race conditions and synchronization

`count++` is really **read → add → write**. Two threads can both read 5 and both write 6, so one update is lost.

| Fix | How | When |
|-----|-----|------|
| `synchronized` method/block | only one thread holds the object's **monitor lock** at a time | simple critical sections |
| `AtomicInteger` etc. | lock-free **CAS** (compare-and-swap) | counters, flags |
| `ReentrantLock` | explicit lock with `tryLock`, timeouts, fairness | advanced cases (next lesson) |
| Immutability / no sharing | nothing to protect | best when possible |

- A `synchronized` instance method locks `this`; a `static synchronized` method locks the `Class` object.
- Synchronized blocks are better than whole methods: lock less code, choose the lock object.

## 5. `volatile`

Each thread may cache variables. `volatile` guarantees that a write by one thread is **visible**
to others immediately (and prevents certain reorderings). It does **not** make `count++` atomic.
Use it for simple flags: `volatile boolean running = true;`

## 6. wait / notify (inter-thread communication)

- Must be called **inside `synchronized`** on the same object.
- `wait()` releases the lock and sleeps until notified. `sleep()` does **not** release locks.
- Always call `wait()` in a **while loop** (spurious wakeups, condition may change).
- Prefer `notifyAll()`. Modern code uses `BlockingQueue` instead (next lesson).

Code: [SynchronizationDemo.java](SynchronizationDemo.java) has a race condition, synchronized, atomic, a synchronized block and producer-consumer.

## 7. Deadlock, livelock, starvation

| Problem | What happens | Prevention |
|---------|-------------|------------|
| **Deadlock** | T1 holds A and waits for B; T2 holds B and waits for A, forever | lock ordering, `tryLock` with timeout, fewer locks |
| Livelock | threads keep reacting to each other and make no progress | randomised back-off |
| Starvation | a thread never gets CPU or a lock | fair locks, avoid long critical sections |

Deadlock needs all 4 **Coffman conditions**: mutual exclusion, hold-and-wait, no preemption, circular wait.
Break any one of them.

## 8. Interview questions

1. **Thread vs Runnable?** Runnable is a task (an interface), so your class can still extend another class. Prefer Runnable, or Callable with executors.
2. **`start()` vs `run()`?** A new thread vs a normal call on the current thread.
3. **`sleep()` vs `wait()`?** sleep: Thread method, keeps locks, wakes after a time. wait: Object method, must hold the lock, releases it, wakes on notify.
4. **What is a race condition?** The result depends on thread timing because of unprotected shared mutable data.
5. **`synchronized` vs `volatile`?** synchronized gives mutual exclusion and visibility. volatile gives visibility only (no atomicity).
6. **How do you prevent deadlock?** Acquire locks in a consistent order, use timeouts (`tryLock`), keep critical sections small.
7. **What is a daemon thread?** A background thread (like GC) that doesn't stop the JVM from exiting.
8. **Why must `wait()` be in a loop?** Spurious wakeups, and another thread may have changed the condition before this one reacquired the lock.
9. **Can we start a thread twice?** No, it throws `IllegalThreadStateException`.
10. **What is a thread-safe class?** One that behaves correctly when used by many threads without extra external synchronization.

## 9. Quick revision

- Threads share the heap and each has its own stack. Use Runnable and `start()`.
- States: NEW → RUNNABLE → (BLOCKED / WAITING / TIMED_WAITING) → TERMINATED.
- `count++` is not atomic → synchronized or AtomicInteger.
- volatile = visibility only. sleep keeps locks; wait releases them (inside synchronized, in a loop).
- Deadlock = circular wait → consistent lock order / tryLock.
