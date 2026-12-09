# 03 - Sorting Algorithms

> Sorting = arranging elements in order. Interviewers ask you to **explain** merge sort and
> quick sort, compare complexities and stability, and **use** `Arrays.sort` / `Comparator` well.

## 1. Comparison table (memorize this)

| Algorithm | Best | Average | Worst | Space | Stable | In-place | Code |
|-----------|------|---------|-------|-------|--------|----------|------|
| Bubble | O(n) | O(n²) | O(n²) | O(1) | Yes | Yes | [BubbleSort](BubbleSort.java) |
| Selection | O(n²) | O(n²) | O(n²) | O(1) | No | Yes | [SelectionSort](SelectionSort.java) |
| Insertion | O(n) | O(n²) | O(n²) | O(1) | Yes | Yes | [InsertionSort](InsertionSort.java) |
| Shell | O(n log n) | ~O(n^1.5) | O(n²) | O(1) | No | Yes | [ShellSort](ShellSort.java) |
| **Merge** | O(n log n) | O(n log n) | O(n log n) | O(n) | **Yes** | No | [MergeSort](MergeSort.java) |
| **Quick** | O(n log n) | O(n log n) | O(n²) | O(log n) | No | Yes | [QuickSort](QuickSort.java) |
| Heap | O(n log n) | O(n log n) | O(n log n) | O(1) | No | Yes | [HeapSort](HeapSort.java) |
| Counting | O(n+k) | O(n+k) | O(n+k) | O(k) | Yes | No | [CountingSort](CountingSort.java) |
| Radix | O(d·(n+b)) | O(d·(n+b)) | O(d·(n+b)) | O(n+b) | Yes | No | [RadixSort](RadixSort.java) |
| Bucket | O(n+k) | O(n+k) | O(n²) | O(n+k) | Yes | No | [BucketSort](BucketSort.java) |
| Cyclic (pattern) | O(n) | O(n) | O(n) | O(1) | No | Yes | [CyclicSort](CyclicSort.java) |

`k` = range of values, `d` = number of digits, `b` = base (10).
Using `Arrays.sort`, `Comparator` and `Comparable` → [JavaBuiltInSorting](JavaBuiltInSorting.java)

## 2. Key words

- **Stable**: equal elements keep their original order. Matters when sorting objects by one field
  (sort employees by department and the name order inside a department is kept).
- **In-place**: needs only O(1) extra memory (a few variables).
- **Comparison sort**: decides order only by comparing two elements. **No comparison sort can beat
  O(n log n)** in the worst case. Counting/radix/bucket beat it by **not** comparing, using
  extra knowledge about the values.

## 3. Each algorithm in one picture

**Bubble**: neighbours swap, the largest bubbles to the end each pass.
```
[5 1 4 2 8] → [1 4 2 5 8] → [1 2 4 5 8]   (no swap in next pass → stop)
```

**Selection**: pick the minimum, put it in front.
```
[64 25 12 22 11] → [11 | 25 12 22 64] → [11 12 | 25 22 64] → ...
```

**Insertion**: take the next card and slide it into the sorted part on the left.
```
[12 | 11 13 5 6] → [11 12 | 13 5 6] → [11 12 13 | 5 6] → [5 11 12 13 | 6] → [5 6 11 12 13]
```

**Merge**: split in halves until 1 element, then merge sorted halves.
```
        [38 27 43 3]
       /            \
   [38 27]        [43 3]
   /    \         /    \
 [38]  [27]     [43]   [3]
   \    /         \    /
   [27 38]        [3 43]
       \            /
        [3 27 38 43]
```

**Quick**: choose a pivot, smaller go left, bigger go right, pivot is now final. Recurse on both sides.
```
[10 80 30 90 40 50 70], pivot 70  →  [10 30 40 50] 70 [90 80]
```

**Heap**: build a max-heap, then repeatedly move the max (root) to the end.

**Counting**: count each value, then write them out in order (only for small integer ranges).

## 4. Merge sort vs quick sort (common interview question)

| | Merge Sort | Quick Sort |
|---|-----------|-----------|
| Worst case | O(n log n) always | O(n²) (bad pivots); random pivot makes this very unlikely |
| Extra memory | O(n) | O(log n) stack |
| Stable | Yes | No |
| In practice | slower for arrays | usually faster (cache friendly) |
| Best for | linked lists, external sorting, when stability is needed | arrays in memory |
| Java uses it for | objects (TimSort = merge + insertion) | primitives (Dual-Pivot Quick Sort) |

## 5. Which sort to choose?

- Interview coding → just use `Arrays.sort` / `Collections.sort` unless asked to implement one.
- Small or nearly sorted array → **insertion sort**.
- Need stability or a linked list → **merge sort**.
- Need O(1) memory and guaranteed n log n → **heap sort**.
- Integers in a small range (marks, ages) → **counting sort**.
- Numbers 1..n with missing/duplicates → **cyclic sort** pattern.

## 6. Common mistakes

- Using `(a, b) -> a - b` in comparators: it overflows for big values. Use `Integer.compare(a, b)`.
- `Arrays.sort(int[], Collections.reverseOrder())` does not compile. Reverse order needs `Integer[]`.
- Forgetting `mid + 1` in merge sort's right half, which causes infinite recursion.
- Quick sort without a random pivot on already sorted data gives O(n²) and can overflow the stack.

## 7. Interview questions

1. **Why can't comparison sorts beat O(n log n)?** There are n! possible orders. Each comparison has 2 outcomes, so you need at least log₂(n!) ≈ n log n comparisons to tell them apart.
2. **Which sorting does Java use?** Dual-Pivot Quick Sort for primitive arrays, and TimSort (stable) for objects and `Collections.sort`.
3. **What is TimSort?** A mix of merge sort and insertion sort. It finds already-sorted "runs" in the data, so real-world data sorts very fast. O(n) best, O(n log n) worst.
4. **When is insertion sort better than quick sort?** On tiny (< ~20 elements) or nearly sorted arrays.
5. **How do you sort a linked list?** Merge sort: find the middle with slow/fast pointers, then sort and merge. O(n log n) time, no random access needed.
6. **How do you sort 1 GB of data with 100 MB of RAM?** External merge sort: sort 100 MB chunks, write them to disk, then do a k-way merge using a min-heap.
7. **Kth largest element without fully sorting?** A min-heap of size k (O(n log k)), or quickselect (O(n) average).

## 8. Practice

Sorting questions in the sheet: [01-DSA-Sheet/04-Searching-Sorting](../../01-DSA-Sheet/04-Searching-Sorting/)

## 9. Quick revision

- O(n²): bubble, selection, insertion. O(n log n): merge, quick (avg), heap.
- Stable: bubble, insertion, merge, counting, radix. Not stable: selection, quick, heap.
- Merge = divide, sort, **merge** (O(n) extra). Quick = **partition** around a pivot (random pivot!).
- Non-comparison sorts (counting/radix/bucket) can be linear, but only for special data.
- Java: primitives → Dual-Pivot Quick Sort; objects → TimSort (stable).
- Comparator: `Comparator.comparingInt(...).reversed().thenComparing(...)`.
