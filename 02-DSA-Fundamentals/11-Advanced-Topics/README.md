# 11 - Advanced Topics

> These come up in product-company interviews and competitive programming once the basics
> are solid. Learn **when** to use each one and the core trick. You rarely need to memorise
> every line.

## 1. Segment tree

**Problem:** many `update(i, value)` and `query(l, r)` (sum/min/max) operations on an array.

| Approach | Update | Query |
|----------|--------|-------|
| Plain array | O(1) | O(n) |
| Prefix sum | O(n) | O(1) |
| **Segment tree** | **O(log n)** | **O(log n)** |

Each node stores the answer for a range. A query **fully covered** by a node returns it directly;
**no overlap** returns 0 (or ∞ for min); **partial overlap** asks both children.
Range updates on a whole range use **lazy propagation** (store pending updates and push them down later).

Code: [SegmentTree.java](SegmentTree.java)

## 2. Fenwick tree (Binary Indexed Tree)

Same O(log n) update and prefix sum with ~10 lines of code. Uses `i & (-i)` (lowest set bit)
to jump between responsible indices. **1-indexed.** Only for operations you can "subtract"
(sum, xor), so not for min/max.

Code: [FenwickTree.java](FenwickTree.java)

## 3. String matching (KMP, Rabin-Karp)

| Algorithm | Time | Idea |
|-----------|------|------|
| Naive | O(n·m) | try every start |
| **KMP** | O(n + m) | LPS array: on a mismatch, reuse the matched prefix instead of restarting |
| Rabin-Karp | O(n + m) average | rolling hash of each window; confirm on a hash match |

**LPS[i]** = length of the longest proper prefix of `pattern[0..i]` that is also a suffix.
Used for: find all occurrences, repeated-substring checks, shortest palindrome.

Code: [StringMatching.java](StringMatching.java)

## 4. LRU cache

**HashMap + doubly linked list**, with get/put in O(1).
- Map: key → node (O(1) lookup).
- List: most recent at the front, least recent at the back. On access, move the node to the front.
  When full, remove the node before `tail`.
- Java shortcut: `LinkedHashMap(capacity, 0.75f, true)` + override `removeEldestEntry`.

Code: [LruCache.java](LruCache.java) (asked very often, also as a low-level design question)

## 5. Other topics worth knowing by name

| Topic | One-liner |
|-------|-----------|
| Sparse table | O(1) range min/max queries on a static array after O(n log n) preprocessing |
| Sqrt decomposition | split into √n blocks; O(√n) queries; simpler than a segment tree |
| Union-Find | see [08-Graphs](../08-Graphs/UnionFindAndMST.java) |
| Tarjan / Kosaraju | strongly connected components, bridges, articulation points (see sheet graphs) |
| Manacher | longest palindromic substring in O(n) |
| Z-algorithm | pattern matching using the Z-array, O(n + m) |
| Bloom filter | probabilistic "definitely not present / maybe present" set (system design!) |
| Consistent hashing | distributes keys across servers (system design!) |

## 6. Interview questions

1. **Segment tree vs Fenwick tree?** A Fenwick tree is simpler and smaller but only for invertible operations (sum). A segment tree handles min/max/gcd and lazy range updates.
2. **Why is KMP linear?** The text pointer never moves backward. On a mismatch only the pattern pointer falls back via LPS, and that is bounded by how far it has moved forward.
3. **What is the risk with Rabin-Karp?** Hash collisions. Always confirm a hash match by comparing characters, and use a large prime modulus.
4. **Design an LRU cache.** HashMap + doubly linked list with dummy head/tail, O(1) operations. Mention `LinkedHashMap`. For thread-safety use locks or `ConcurrentHashMap` + `ConcurrentLinkedDeque`.

## 7. Practice

[16-Segment-Trees](../../01-DSA-Sheet/16-Segment-Trees/) · [02-Strings](../../01-DSA-Sheet/02-Strings/) (KMP / Rabin-Karp questions)

## 8. Quick revision

- Segment tree: O(log n) update + range query; 4n array; lazy for range updates.
- Fenwick: `i += i & -i` to update, `i -= i & -i` to query; 1-indexed; sums only.
- KMP: LPS array, O(n + m). Rabin-Karp: rolling hash + verification.
- LRU: HashMap + DLL, or `LinkedHashMap` with access order.
