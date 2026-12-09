# 06 - JVM Internals & Garbage Collection

> What happens between `java MyApp` and your code running? Senior interviews (and
> production debugging) need you to understand class loading, memory areas, JIT and GC.

## 1. JVM architecture

```
   .class files
        │
 ┌──────▼──────────────────────── JVM ───────────────────────────────────┐
 │  CLASS LOADER SUBSYSTEM: Loading → Linking (verify, prepare, resolve)  │
 │                          → Initialization (static blocks)              │
 │                                                                        │
 │  RUNTIME DATA AREAS                                                    │
 │   Shared by all threads:  Heap (objects)   Method Area / Metaspace     │
 │   Per thread:  JVM Stack (frames)   PC Register   Native Method Stack  │
 │                                                                        │
 │  EXECUTION ENGINE: Interpreter + JIT Compiler (C1, C2) + Garbage       │
 │                    Collector                                           │
 │  Native Method Interface (JNI) → native libraries                      │
 └────────────────────────────────────────────────────────────────────────┘
```

## 2. Class loading

**Three built-in loaders** (parent → child):

| Loader | Loads |
|--------|-------|
| Bootstrap | core JDK classes (`java.lang.*`), written in native code (shows as `null`) |
| Platform (was Extension) | other JDK modules (`java.sql`, …) |
| Application (System) | your classes from the classpath |

**Parent delegation model:** a loader first asks its **parent**; it loads the class itself only if the
parent can't. This stops anyone from replacing `java.lang.String` with a fake one, and each class is
loaded once.

**Phases:** Loading (read bytecode) → Linking (**verify** bytecode is safe, **prepare** static fields with
default values, **resolve** symbolic references) → **Initialization** (run static initializers, set real values).
Classes load **lazily**, on first use.

`ClassNotFoundException` (loading by name at runtime fails, e.g. `Class.forName`) vs
`NoClassDefFoundError` (the class was there at compile time but is missing at runtime).

## 3. Runtime data areas

| Area | Shared? | Holds | Error |
|------|---------|-------|-------|
| **Heap** | all threads | objects, arrays, String pool | `OutOfMemoryError: Java heap space` |
| **Metaspace** (Java 8+, native memory) | all threads | class metadata, method bytecode, static info | `OutOfMemoryError: Metaspace` |
| **JVM stack** | per thread | frames: local variables, operand stack, return address | `StackOverflowError` |
| PC register | per thread | address of the current instruction | — |
| Native method stack | per thread | native (C) calls | — |

PermGen (Java 7 and earlier, fixed size) was replaced by **Metaspace**, which grows automatically.

## 4. Execution engine: interpreter + JIT

- The **interpreter** runs bytecode line by line: starts fast, runs slow.
- The **JIT compiler** watches for "hot" methods and compiles them to **native code** with optimizations
  (inlining, loop unrolling, escape analysis). **Tiered compilation**: C1 (quick) then C2 (heavily optimized).
- That's why Java apps "warm up": they get faster after running for a while.

## 5. Garbage collection

**Reachability**: objects reachable from **GC roots** (thread stacks, static fields, JNI references) are live;
everything else is garbage.

**Basic algorithm: mark → sweep → compact**
1. **Mark** live objects by walking from the roots.
2. **Sweep** (free) the unmarked ones.
3. **Compact**: move live objects together to avoid fragmentation.

**Generational hypothesis:** most objects die young.
```
Heap
├── Young Generation  ── Eden (new objects) │ Survivor S0 │ Survivor S1
│       Minor GC: live objects copied Eden → Survivor, ages counted
└── Old Generation    ── objects that survived many minor GCs (promotion)
        Major / Full GC: slower
```

**Stop-the-world (STW)**: the GC pauses application threads. Modern collectors keep these pauses short.

| Collector | Flag | Best for |
|-----------|------|----------|
| Serial | `-XX:+UseSerialGC` | tiny heaps, single core |
| Parallel | `-XX:+UseParallelGC` | maximum throughput (batch jobs) |
| **G1** (default since 9) | `-XX:+UseG1GC` | balanced; splits the heap into regions and collects the most garbage first; pause targets |
| **ZGC** | `-XX:+UseZGC` | very large heaps, pauses < 1 ms (generational in Java 21) |
| Shenandoah | `-XX:+UseShenandoahGC` | low pause (Red Hat) |

## 6. Tuning and troubleshooting

| Flag / tool | Purpose |
|-------------|---------|
| `-Xms512m -Xmx2g` | initial / max heap |
| `-Xss1m` | thread stack size |
| `-XX:MaxMetaspaceSize=256m` | cap metaspace |
| `-XX:+HeapDumpOnOutOfMemoryError` | write a heap dump when OOM happens |
| `-Xlog:gc*` | GC logging (Java 9+) |
| `jps`, `jstack <pid>` | list JVMs, **thread dump** (find deadlocks, stuck threads) |
| `jmap -dump`, `jcmd <pid> GC.heap_dump` | heap dump |
| VisualVM, JDK Mission Control, Eclipse MAT | analyse memory / CPU / leaks |

**High CPU?** Take thread dumps a few seconds apart and look for the same hot stack.
**Memory keeps growing?** Take a heap dump and look for the biggest retained objects (often a static map or cache).

Code: [JvmInsightsDemo.java](JvmInsightsDemo.java) inspects class loaders, memory pools, collectors and threads of the running JVM.

## 7. Interview questions

1. **Explain the JVM architecture.** Class loader subsystem → runtime data areas (heap, metaspace, stacks, PC, native stack) → execution engine (interpreter, JIT, GC).
2. **What is the parent delegation model?** A loader asks its parent first. This protects core classes and avoids loading a class twice.
3. **ClassNotFoundException vs NoClassDefFoundError?** Dynamic load by name fails vs a class present at compile time is missing at runtime.
4. **Heap vs stack vs metaspace?** Objects (shared) / frames (per thread) / class metadata (native memory).
5. **What is the JIT?** It compiles hot bytecode to native code at runtime, which is why apps warm up.
6. **How does GC decide what to collect?** Reachability from GC roots. Unreachable objects are garbage, and cycles are fine.
7. **Minor vs major GC?** Young generation (frequent, fast) vs old generation (rarer, slower).
8. **Which GC is the default and why?** G1 (since Java 9): region-based, predictable pauses, good for most apps.
9. **How would you debug an OutOfMemoryError?** Enable `HeapDumpOnOutOfMemoryError`, analyse the dump in MAT, find the leak suspects (big collections, caches), then fix the reference or add limits/eviction.
10. **What is stop-the-world?** A GC phase where all application threads are paused.

## 8. Quick revision

- Loaders: Bootstrap → Platform → Application, with parent delegation.
- Loading → Linking (verify, prepare, resolve) → Initialization.
- Heap (objects), Metaspace (classes), Stack (frames, per thread).
- Interpreter + JIT (C1/C2) → warm-up.
- GC: mark-sweep-compact, generational (Eden → Survivor → Old), G1 default, ZGC for low pause.
- Tools: jstack (threads), heap dump + MAT (memory), `-Xmx`, GC logs.
