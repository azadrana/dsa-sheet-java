# 02 - DSA Fundamentals (Basic → Advanced)

> Learn the **concepts** here, then practise them with the 375 questions in
> [01-DSA-Sheet](../01-DSA-Sheet/). Every folder has a lesson (`README.md`) and runnable,
> commented Java code.

## Learning path

| Step | Topic | You will learn | Level |
|------|-------|----------------|-------|
| 01 | [Complexity](01-Complexity/) | Big-O, space, how to read constraints | Basic |
| 02 | [Searching](02-Searching/) | linear, binary, lower/upper bound, binary search on answer, jump, interpolation, exponential, ternary | Basic |
| 03 | [Sorting](03-Sorting/) | bubble, selection, insertion, merge, quick, heap, counting, radix, bucket, shell, cyclic, `Comparator` | Basic |
| 04 | [Recursion & Backtracking](04-Recursion-Backtracking/) | thinking recursively, call stack, subsets, permutations, backtracking template | Basic |
| 05 | [Linear Data Structures](05-Linear-Data-Structures/) | dynamic array, linked lists, stack, queue (built from scratch) | Basic |
| 06 | [Hashing](06-Hashing/) | HashMap internals, equals/hashCode, hashing patterns | Intermediate |
| 07 | [Trees, Heaps & Tries](07-Trees-Heaps-Tries/) | traversals, BST, heap, trie | Intermediate |
| 08 | [Graphs](08-Graphs/) | BFS, DFS, topological sort, Dijkstra, Bellman-Ford, Floyd, Union-Find, MST | Intermediate |
| 09 | [Dynamic Programming](09-Dynamic-Programming/) | memo vs table, 1D, 2D, knapsack | Advanced |
| 10 | [Problem-Solving Patterns](10-Problem-Solving-Patterns/) | two pointers, sliding window, prefix sum, monotonic stack, intervals, greedy, bits | All levels |
| 11 | [Advanced Topics](11-Advanced-Topics/) | segment tree, Fenwick tree, KMP, Rabin-Karp, LRU cache | Advanced |

## How to study each topic

1. Read the lesson `README.md` (sections 1 to 5).
2. Run the code and change the inputs: `java 02-DSA-Fundamentals/02-Searching/BinarySearch.java`
3. Close the file and write the main algorithm yourself from memory.
4. Solve the linked practice questions from the sheet.
5. For revision, read only the **Quick revision** and **Interview questions** sections.

## Complexity cheat sheet

| Data structure | Access | Search | Insert | Delete |
|----------------|--------|--------|--------|--------|
| Array | O(1) | O(n) | O(n) | O(n) |
| ArrayList | O(1) | O(n) | O(1)* end | O(n) |
| LinkedList | O(n) | O(n) | O(1) ends | O(1) ends |
| Stack / Queue | — | — | O(1) | O(1) |
| HashMap / HashSet | — | O(1) avg | O(1) avg | O(1) avg |
| TreeMap / TreeSet | — | O(log n) | O(log n) | O(log n) |
| Heap (PriorityQueue) | O(1) min | O(n) | O(log n) | O(log n) |
| Trie | — | O(L) | O(L) | O(L) |

| Algorithm | Time | Space |
|-----------|------|-------|
| Binary search | O(log n) | O(1) |
| Merge sort | O(n log n) | O(n) |
| Quick sort | O(n log n) avg, O(n²) worst | O(log n) |
| BFS / DFS | O(V + E) | O(V) |
| Dijkstra | O((V + E) log V) | O(V) |
| Topological sort | O(V + E) | O(V) |
| Kruskal | O(E log E) | O(V) |

`*` amortized
