# 10 - Problem-Solving Patterns

> Most interview questions are a known **pattern** in disguise. Learn to recognise the
> pattern from the question's wording and the problem becomes a template you already know.

## 1. Pattern finder (read the question, find the signal)

| If the question says… | Try this pattern | Code |
|-----------------------|------------------|------|
| sorted array, pair/triplet with a sum, palindrome, reverse | **Two pointers** (opposite ends) | [TwoPointers](TwoPointers.java) |
| in-place remove/move elements | **Two pointers** (read/write) | [TwoPointers](TwoPointers.java) |
| contiguous subarray/substring, "longest/shortest with condition", "window of size k" | **Sliding window** | [SlidingWindow](SlidingWindow.java) |
| many range-sum queries, subarray sum = k | **Prefix sum** (+ HashMap) | [PrefixSum](PrefixSum.java) |
| linked list cycle, middle, "happy number" | **Fast & slow pointers** | [FastSlowPointers](FastSlowPointers.java) |
| next greater/smaller, span, histogram, temperatures | **Monotonic stack** | [MonotonicStack](MonotonicStack.java) |
| intervals, meetings, overlapping ranges | **Sort + merge / greedy** | [IntervalsAndGreedy](IntervalsAndGreedy.java) |
| "minimum number of…", choose the locally best item | **Greedy** (check with a counter-example!) | [IntervalsAndGreedy](IntervalsAndGreedy.java) |
| sorted / monotonic answer space, "minimum max…" | **Binary search** (on answer) | [../02-Searching](../02-Searching/) |
| "find duplicates/missing", numbers 1..n | **Cyclic sort** or **HashSet** | [../03-Sorting/CyclicSort](../03-Sorting/CyclicSort.java) |
| frequency, anagram, "seen before?" | **Hashing** | [../06-Hashing](../06-Hashing/) |
| top K, K-th largest, merge K lists, median of stream | **Heap** | [../07-Trees-Heaps-Tries/MinHeap](../07-Trees-Heaps-Tries/MinHeap.java) |
| all combinations / permutations / subsets, "generate all" | **Backtracking** | [../04-Recursion-Backtracking](../04-Recursion-Backtracking/) |
| tree questions | **DFS recursion** (or BFS for levels) | [../07-Trees-Heaps-Tries](../07-Trees-Heaps-Tries/) |
| grid, islands, connections, dependencies, shortest path | **BFS / DFS / topo sort / Dijkstra** | [../08-Graphs](../08-Graphs/) |
| count ways, min/max cost with choices, overlapping sub-problems | **Dynamic programming** | [../09-Dynamic-Programming](../09-Dynamic-Programming/) |
| XOR, single number, power of two, subsets with masks | **Bit manipulation** | [BitManipulationBasics](BitManipulationBasics.java) |
| prefix search, autocomplete, word dictionary | **Trie** | [../07-Trees-Heaps-Tries/Trie](../07-Trees-Heaps-Tries/Trie.java) |

## 2. Templates

**Two pointers (opposite ends)**
```java
int left = 0, right = n - 1;
while (left < right) {
    if (condition met) { record; left++; right--; }
    else if (need bigger) left++;
    else right--;
}
```

**Sliding window (variable size)**
```java
int left = 0;
for (int right = 0; right < n; right++) {
    add(arr[right]);
    while (window is invalid) remove(arr[left++]);
    best = Math.max(best, right - left + 1);
}
```

**Prefix sum**
```java
prefix[i + 1] = prefix[i] + arr[i];
sum(l..r) = prefix[r + 1] - prefix[l];
```

**Monotonic stack (next greater)**
```java
for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) answer[stack.pop()] = arr[i];
    stack.push(i);
}
```

## 3. How to approach ANY interview problem (say this out loud)

1. **Clarify**: input size, ranges, negatives, duplicates, empty input, what to return.
2. **Examples**: walk through one normal and one edge case by hand.
3. **Brute force**: state it with its complexity. Getting there first counts.
4. **Optimize**: find the pattern (table above). Ask what is repeated and what a HashMap, sorting or a pointer could save.
5. **Code**: clean names, small helper methods.
6. **Test**: dry-run your example, then edge cases (empty, one element, all same, negatives, overflow).
7. **Complexity**: time and space, and why.

## 4. Edge cases checklist

- Empty array / string, single element
- All elements equal, already sorted, reverse sorted
- Negative numbers, zero
- Very large values → `int` overflow (use `long`)
- Duplicates
- Disconnected graph, cycles, self-loops
- Null / `None` nodes in trees

## 5. Bit manipulation cheat sheet

| Task | Code |
|------|------|
| Is bit i set? | `(n & (1 << i)) != 0` |
| Set / clear / toggle bit i | `n \| (1 << i)` / `n & ~(1 << i)` / `n ^ (1 << i)` |
| Even? | `(n & 1) == 0` |
| Power of two? | `n > 0 && (n & (n - 1)) == 0` |
| Remove lowest set bit | `n & (n - 1)` |
| Lowest set bit | `n & -n` |
| Count set bits | `Integer.bitCount(n)` |
| x ^ x, x ^ 0 | `0`, `x` (find the single number) |

## 6. Interview questions

1. **Two pointers vs sliding window?** Both use two indices. A sliding window always describes a contiguous range and cares about its contents (sum, counts). Two pointers can be anywhere, for example both ends of a sorted array.
2. **When does greedy fail?** When a locally best choice blocks a better global answer. Example: coin change with {1, 3, 4} and amount 6. Check with a counter-example, otherwise use DP.
3. **How do you solve subarray sum = k with negative numbers?** A sliding window doesn't work with negatives. Use prefix sum + HashMap of prefix counts.
4. **Why is a monotonic stack O(n) when there is a loop inside a loop?** Each index is pushed once and popped at most once, so the total work is 2n.

## 7. Quick revision

- Sorted + pair → two pointers. Contiguous + condition → sliding window.
- Range sums → prefix sum; with negatives use prefix sum + map.
- Linked list cycle/middle → fast & slow.
- Next greater/smaller → monotonic stack.
- Intervals → sort first (start for merging, end for scheduling).
- Always: clarify → brute force → optimize → code → test → complexity.
