# 06 - Hashing (HashMap, HashSet)

> Hashing turns "search the whole list" (O(n)) into "jump straight to it" (O(1) on average).
> It is the **most used trick in coding interviews**. If a brute force is O(n²), ask
> yourself: "can a HashMap remember what I've seen?"

## 1. How a hash table works

```
key "Ravi" --hashCode()--> 2543417 --% capacity(8)--> bucket 1

buckets: 0 [ ]
         1 [Ravi=23] → [Aman=24]     ← collision: two keys in one bucket (chained list)
         2 [ ]
         3 [Asha=21]
         ...
```

1. `hashCode()` turns the key into an int.
2. `index = hash % capacity` picks a bucket.
3. **Collision** (two keys in the same bucket) is handled by **chaining**: a linked list per bucket.
   The other method is open addressing / probing (try the next slot).
4. **Load factor** = size / capacity. When it passes **0.75**, the table **doubles and rehashes**.

Code: [HashMapImplementation.java](HashMapImplementation.java) (put, get, remove, resize)

## 2. Java's HashMap internals (asked in almost every Java interview)

- Default capacity **16**, load factor **0.75**, so it resizes at 12 entries. Capacity is always a power of 2,
  so `index = hash & (capacity - 1)` (faster than `%`).
- The hash is "spread": `h ^ (h >>> 16)` mixes the high bits into the low bits.
- **Java 8+**: when one bucket has more than **8** entries (and capacity ≥ 64), the list becomes a
  **red-black tree**. Worst case goes from O(n) to **O(log n)**.
- Allows **one null key** (bucket 0) and many null values. `Hashtable` allows neither.
- **Not thread-safe** → use `ConcurrentHashMap` for concurrent access.

## 3. equals() and hashCode() contract

- If `a.equals(b)` then `a.hashCode() == b.hashCode()` **must** be true.
- Equal hash codes do not mean the objects are equal (that's a collision).
- Override **both** when using your own class as a key. If you override only `equals`, two "equal"
  keys can land in different buckets and `get` returns `null`.
- Keys should be **immutable** (String, Integer, records). If a key changes after insertion, its bucket
  is wrong and the entry is lost.

## 4. Java collections that use hashing

| Class | Order | Null key | Thread-safe | Notes |
|-------|-------|----------|-------------|-------|
| `HashMap` | none | 1 allowed | No | default choice |
| `LinkedHashMap` | insertion (or access) order | 1 allowed | No | access order → easy LRU cache |
| `TreeMap` | sorted by key | No | No | red-black tree, O(log n), not hashing |
| `Hashtable` | none | No | Yes (slow, legacy) | don't use |
| `ConcurrentHashMap` | none | No | Yes (fine-grained) | use for multi-threading |
| `HashSet` | none | 1 allowed | No | a HashMap with dummy values |

## 5. Patterns

| Pattern | Use it when… | Example |
|---------|--------------|---------|
| Frequency count | count occurrences | anagram check, top-k frequent |
| Seen set | "does X exist?", duplicates | contains duplicate, two sum |
| Group by key | items sharing a property | group anagrams |
| Prefix sum + map | subarray sum / count with negatives | subarray sum = k, longest zero-sum subarray |
| Set for O(1) lookup | sequences | longest consecutive sequence |

Code: [HashingPatterns.java](HashingPatterns.java)

Handy `Map` methods:
```java
map.getOrDefault(key, 0);
map.merge(key, 1, Integer::sum);                         // counting
map.computeIfAbsent(key, k -> new ArrayList<>()).add(v); // grouping
map.putIfAbsent(key, value);
for (Map.Entry<K, V> e : map.entrySet()) { e.getKey(); e.getValue(); }
```

## 6. Common mistakes

- Modifying a map while looping over it with for-each throws `ConcurrentModificationException`. Use an iterator's `remove()` or `removeIf`.
- Using a mutable object (like a `List` you later change) as a key.
- Expecting `HashMap` to keep order. Use `LinkedHashMap` or `TreeMap`.
- Comparing `Integer` values from a map with `==`. Outside −128…127 this compares references. Use `.equals()`.

## 7. Interview questions

1. **How does HashMap work internally?** Bucket array; index from `hash(key) & (n-1)`; collisions chained in a list, which becomes a red-black tree after 8 entries; resize ×2 at load factor 0.75.
2. **What happens on a collision?** The new entry goes into the same bucket's list/tree. `get` walks the bucket comparing keys with `equals()`.
3. **Why should keys be immutable?** The bucket is chosen from the hashCode at insert time. If the key changes, lookups go to a different bucket and the entry is lost.
4. **HashMap vs Hashtable vs ConcurrentHashMap?** HashMap: not synchronized, allows null. Hashtable: every method synchronized, legacy, no nulls. ConcurrentHashMap: thread-safe with fine-grained locking/CAS, no nulls, much faster than Hashtable.
5. **HashMap vs TreeMap?** O(1) and unordered vs O(log n) and sorted (with floor/ceiling/range queries).
6. **Why is the capacity a power of two?** `hash & (n-1)` is a cheap replacement for `%`, and on resize each entry either stays at its index or moves by exactly `oldCapacity`.

## 8. Practice

[11-Heaps-Hashing](../../01-DSA-Sheet/11-Heaps-Hashing/)

## 9. Quick revision

- hash → bucket; collision → chain (list → tree after 8 entries in Java 8+).
- Load factor 0.75, capacity 16 by default, doubles on resize.
- Override `equals` **and** `hashCode`; keep keys immutable.
- O(1) average, O(log n) worst in Java 8+.
- Patterns: frequency, seen-set, group-by, prefix-sum + map.
