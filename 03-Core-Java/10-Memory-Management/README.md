# 10 - Memory Management (Stack, Heap, Pass-by-Value, GC basics)

> Where do variables and objects live, what happens when you pass them to a method, and how
> does Java free memory automatically? Deeper JVM and GC details are in
> [04-Advanced-Java](../../04-Advanced-Java/).

## 1. Stack vs heap

```
        STACK (one per thread)                    HEAP (shared by all threads)
   ┌──────────────────────────┐
   │ main()                   │
   │   int number = 5         │
   │   Box box  ──────────────┼────────────►  Box { value = 100 }
   ├──────────────────────────┤
   │ changeObjectField()      │
   │   Box box  ──────────────┼────────────►  (same object)
   └──────────────────────────┘
```

| | Stack | Heap |
|---|-------|------|
| Stores | method frames: local primitives, **references** | **all objects** and arrays (and their fields) |
| Lifetime | frame removed when the method returns | until the garbage collector removes it |
| Shared? | no, one stack per thread (so thread-safe) | yes, shared by all threads |
| Size | small (~512 KB to 1 MB per thread, `-Xss`) | large (`-Xms`, `-Xmx`) |
| Speed | very fast (push/pop) | slower (allocation + GC) |
| Error when full | `StackOverflowError` (deep recursion) | `OutOfMemoryError` |

`static` variables live with the class metadata (in the heap since Java 8; class metadata itself is in **Metaspace**).
The **String pool** is in the heap.

## 2. Java is ALWAYS pass-by-value

- **Primitive** argument → a copy of the value. Changes inside the method don't affect the caller.
- **Object** argument → a copy of the **reference**. Both copies point to the **same object**:
  - changing the object's fields **is** visible to the caller;
  - reassigning the parameter (`box = new Box()`) is **not**.

That's why a `swap(Box a, Box b)` method can't swap the caller's variables.

## 3. Garbage collection (basics)

Java frees heap memory automatically. An object becomes **eligible for GC** when no live reference
can reach it (starting from **GC roots**: local variables on stacks, static fields, active threads).

Ways an object becomes unreachable:
1. `ref = null;`
2. `ref = new Obj();` (the old object is lost)
3. it was created inside a method that has returned
4. an island of objects that only reference each other (Java's GC handles cycles, unlike reference counting)

**Generational heap** (most objects die young):
```
  Young Generation                       Old Generation
  [ Eden | Survivor S0 | Survivor S1 ]  →  [ long-lived objects ]
    new objects      survive minor GCs         promoted after N GCs
```
- **Minor GC**: cleans the young generation, frequent and fast.
- **Major / Full GC**: cleans the old generation (or everything), slower, can pause the app.
- `System.gc()` is only a **request**; the JVM may ignore it.
- Collectors: Serial, Parallel, **G1 (default since Java 9)**, ZGC/Shenandoah (very low pause).

## 4. Memory leaks in Java

GC only removes **unreachable** objects. A leak = objects you no longer need but still reference:
- growing `static` collections (caches with no eviction)
- listeners/callbacks never removed
- unclosed resources (streams, connections). Use try-with-resources.
- inner class instances holding the outer object
- `ThreadLocal` values not removed in thread pools

## 5. Reference types

| Type | Collected when | Use |
|------|---------------|-----|
| Strong (`Obj o = new Obj()`) | never while reachable | normal code |
| Soft | memory is low | memory-sensitive caches |
| Weak | next GC (if only weakly reachable) | `WeakHashMap`, canonical maps |
| Phantom | after finalization, for cleanup tracking | `Cleaner` |

Code: [MemoryDemo.java](MemoryDemo.java) has pass-by-value cases, the swap trick, GC eligibility and a StackOverflowError.

## 6. Interview questions

1. **Stack vs heap?** Stack holds method frames, local primitives and references (per thread, fast, auto-freed). Heap holds objects (shared, managed by GC).
2. **Is Java pass-by-value or pass-by-reference?** Always pass-by-value. For objects, the value is a copy of the reference.
3. **When is an object eligible for GC?** When it is unreachable from any GC root.
4. **Can we force garbage collection?** No. `System.gc()` is only a hint.
5. **What causes `StackOverflowError` vs `OutOfMemoryError`?** Too deep recursion vs heap exhausted (leaks or too much data).
6. **Can Java have memory leaks?** Yes, by holding references you no longer need (static maps, listeners, ThreadLocals).
7. **Where is the String pool?** In the heap (moved from PermGen in Java 7).
8. **What replaced PermGen?** Metaspace (Java 8), which uses native memory and grows automatically.

## 7. Quick revision

- Stack = frames, primitives, references (per thread). Heap = objects (shared, GC).
- Pass-by-value always; object params share the same object, reassigning doesn't affect the caller.
- GC removes unreachable objects; young (Eden, Survivors) → old; G1 is the default.
- Leaks = forgotten references. StackOverflowError = recursion; OutOfMemoryError = heap full.
