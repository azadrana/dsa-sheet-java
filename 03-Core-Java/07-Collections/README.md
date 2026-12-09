# 07 - Collections Framework

> Collections are Java's ready-made data structures. Interviews test **which one to choose**,
> **how they work inside** and their **complexities**.

## 1. Hierarchy

```
                    Iterable
                       │
                   Collection                              Map  (not a Collection!)
          ┌────────────┼──────────────┐              ┌──────┼───────────┐
         List         Set           Queue          HashMap  TreeMap   Hashtable
     ┌────┼─────┐   ┌──┴───────┐      ├─ Deque         │   (SortedMap)  (legacy)
 ArrayList │  Vector HashSet  TreeSet │  └ ArrayDeque LinkedHashMap
       LinkedList   │      (SortedSet)├─ PriorityQueue
                 LinkedHashSet        └─ LinkedList (also a Deque)
```

## 2. Choosing a collection

| Need | Use | Why |
|------|-----|-----|
| ordered list, fast index access | `ArrayList` | O(1) get, cache friendly |
| unique items, fast lookup | `HashSet` | O(1) contains |
| unique items in insertion order | `LinkedHashSet` | |
| unique items, sorted / range queries | `TreeSet` | O(log n), `floor`, `ceiling` |
| key → value, fast | `HashMap` | O(1) get/put |
| key → value in insertion / access order | `LinkedHashMap` | LRU cache |
| key → value, sorted keys | `TreeMap` | O(log n), `floorKey`, `subMap` |
| stack or queue | `ArrayDeque` | faster than `Stack`/`LinkedList` |
| always get the smallest/largest | `PriorityQueue` | binary heap |
| thread-safe map | `ConcurrentHashMap` | |
| list read often, written rarely, by many threads | `CopyOnWriteArrayList` | |

## 3. How they work inside

| Class | Internal structure | Key facts |
|-------|-------------------|-----------|
| `ArrayList` | resizable array | default capacity 10, grows **1.5×**; add O(1) amortized; middle insert/remove O(n) |
| `LinkedList` | doubly linked list | O(1) add/remove at the ends, O(n) get(i); implements List and Deque |
| `HashMap` | array of buckets + linked list / **red-black tree** | capacity 16, load factor 0.75, treeify when a bucket has > 8 entries; 1 null key |
| `LinkedHashMap` | HashMap + doubly linked list of entries | keeps insertion (or access) order |
| `TreeMap` | **red-black tree** | sorted keys, O(log n), no null keys |
| `HashSet` | a `HashMap` (elements are keys, dummy value) | |
| `TreeSet` | a `TreeMap` | |
| `PriorityQueue` | binary heap in an array | min-heap by default, O(log n) offer/poll |
| `ArrayDeque` | circular array | no nulls, no capacity limit |

HashMap details: [02-DSA-Fundamentals/06-Hashing](../../02-DSA-Fundamentals/06-Hashing/)

## 4. Complexity

| | get/contains | add | remove |
|---|-------------|-----|--------|
| ArrayList | O(1) by index, O(n) by value | O(1)* | O(n) |
| LinkedList | O(n) | O(1) at ends | O(1) at ends |
| HashSet / HashMap | O(1) avg | O(1) avg | O(1) avg |
| TreeSet / TreeMap | O(log n) | O(log n) | O(log n) |
| PriorityQueue | O(1) peek | O(log n) | O(log n) poll |

## 5. Iteration, fail-fast vs fail-safe

| | Fail-fast | Fail-safe |
|---|-----------|-----------|
| Collections | `ArrayList`, `HashMap`, `HashSet` … | `CopyOnWriteArrayList`, `ConcurrentHashMap` |
| If modified during iteration | throws `ConcurrentModificationException` | no exception (works on a snapshot / weakly consistent view) |
| How | checks `modCount` | copy-on-write or concurrent design |

Safe removal: `iterator.remove()` or `list.removeIf(condition)`.

## 6. Comparable vs Comparator

| | Comparable | Comparator |
|---|-----------|-----------|
| Package | `java.lang` | `java.util` |
| Method | `compareTo(T other)` | `compare(T a, T b)` |
| Where | inside the class (natural order) | outside, any number of orders |
| Use | `Collections.sort(list)` | `list.sort(Comparator.comparing(Emp::getSalary).reversed())` |

Examples: [02-DSA-Fundamentals/03-Sorting/JavaBuiltInSorting.java](../../02-DSA-Fundamentals/03-Sorting/JavaBuiltInSorting.java)

## 7. Immutable vs unmodifiable

- `List.of`, `Set.of`, `Map.of` (Java 9): truly **immutable**, no nulls.
- `Collections.unmodifiableList(list)`: a read-only **view**; changes to the original still show.
- `List.copyOf(list)` (Java 10): immutable copy.
- `Arrays.asList(...)`: **fixed-size**, so `set` works but `add`/`remove` throw.

Code: [CollectionsDemo.java](CollectionsDemo.java) has every collection above with printed output.

## 8. Interview questions

1. **ArrayList vs LinkedList?** Array vs doubly linked list; O(1) vs O(n) get; LinkedList is O(1) only at the ends. ArrayList is the default choice.
2. **ArrayList vs Vector?** Vector is synchronized (slow, legacy) and grows 2×. Use ArrayList, or `Collections.synchronizedList`/`CopyOnWriteArrayList` for threads.
3. **HashMap vs Hashtable vs ConcurrentHashMap?** Not synchronized + null allowed / fully synchronized + no nulls (legacy) / thread-safe with fine-grained locking, no nulls.
4. **HashMap vs TreeMap vs LinkedHashMap?** Unordered O(1) / sorted O(log n) / insertion-ordered O(1).
5. **How does HashSet ensure uniqueness?** It stores elements as keys in an internal HashMap, using `hashCode` + `equals`.
6. **What is fail-fast?** An iterator that throws `ConcurrentModificationException` when the collection changes structurally during iteration (checked via `modCount`).
7. **How do you make a collection thread-safe?** Concurrent collections (`ConcurrentHashMap`, `CopyOnWriteArrayList`, `BlockingQueue`), or `Collections.synchronizedXxx` wrappers.
8. **`Collection` vs `Collections`?** An interface vs a utility class with static methods (`sort`, `reverse`, `unmodifiableList`, …).
9. **Can a HashMap key be null?** Yes, one (stored in bucket 0). TreeMap and ConcurrentHashMap don't allow null keys.
10. **How do you sort a map by value?** `map.entrySet().stream().sorted(Map.Entry.comparingByValue())…`, or put the entries in a list and sort it.

## 9. Quick revision

- List (ordered, duplicates), Set (unique), Map (key-value), Queue/Deque (FIFO/LIFO), PriorityQueue (heap).
- Hash* = O(1) unordered, Linked* = insertion order, Tree* = sorted O(log n).
- ArrayList grows 1.5×; HashMap 16 / 0.75 / treeify after 8 entries.
- Fail-fast (ArrayList, HashMap) vs fail-safe (CopyOnWrite, Concurrent).
- `List.of` immutable; `Arrays.asList` fixed-size; `unmodifiableList` is a view.
