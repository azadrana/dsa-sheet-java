# 07 - Trees, Heaps & Tries

> A tree is a hierarchy: one root, and every node has children. Folders on your computer,
> an HTML page and a company org chart are all trees. Most tree problems are solved with
> **"ask the left child, ask the right child, combine"** recursion.

## 1. Vocabulary

```
              1          ← root (depth 0)
            /   \
           2     3       ← 2 and 3 are siblings, children of 1
          / \     \
         4   5     6     ← leaves (no children)
```

| Term | Meaning |
|------|---------|
| Root | top node, no parent |
| Leaf | node with no children |
| Depth of a node | edges from the root down to it |
| Height of a tree | nodes (or edges, so check the definition) on the longest root → leaf path |
| Subtree | a node and everything below it |
| Binary tree | each node has at most 2 children |

## 2. Types of binary trees

| Type | Definition |
|------|------------|
| Full | every node has 0 or 2 children |
| Complete | all levels full except possibly the last, which fills **left to right** (heaps!) |
| Perfect | all internal nodes have 2 children and all leaves are on the same level → 2^h − 1 nodes |
| Balanced | left and right heights differ by at most 1 at every node → height O(log n) |
| Skewed | every node has one child, like a linked list → height O(n) |

## 3. Traversals

| Traversal | Order | Use it for |
|-----------|-------|-----------|
| Preorder | Root, Left, Right | copy / serialize a tree |
| Inorder | Left, Root, Right | **BST → sorted order** |
| Postorder | Left, Right, Root | delete a tree, bottom-up answers (height, diameter) |
| Level order | level by level (queue) | shortest path in a tree, left/right view, zigzag |

Trick to remember: the name tells you **where the Root goes** (pre = first, in = middle, post = last).

Code: [BinaryTreeTraversals.java](BinaryTreeTraversals.java) has recursive, iterative and level order traversals,
plus height, count, sum and leaves.

**Tree recursion template**
```java
int solve(Node node) {
    if (node == null) return BASE;        // empty tree
    int left = solve(node.left);          // trust recursion
    int right = solve(node.right);
    return combine(node.value, left, right);
}
```

## 4. Binary Search Tree (BST)

**Left subtree < node < right subtree**, for every node.

| Operation | Balanced | Skewed (worst) |
|-----------|----------|----------------|
| search / insert / delete | O(log n) | O(n) |
| min / max | O(log n) | O(n) |
| inorder (sorted output) | O(n) | O(n) |

**Delete, 3 cases:** leaf → remove; one child → replace with the child; two children → replace the
value with the **inorder successor** (min of the right subtree) and delete that.

**Self-balancing BSTs** keep height O(log n) automatically:
- **AVL tree**: strictly balanced (heights differ by ≤ 1), rotations after insert/delete, faster lookups.
- **Red-black tree**: looser balance, fewer rotations, faster inserts. **Java's `TreeMap`/`TreeSet`
  and HashMap's tree buckets use red-black trees.**

Code: [BinarySearchTree.java](BinarySearchTree.java) has insert, search, min/max, delete (all 3 cases) and validate.

## 5. Heap (priority queue)

A **complete binary tree** stored in an **array**, where every parent ≤ its children (min-heap)
or ≥ (max-heap).

```
array: [1, 3, 2, 5, 9, 8]        parent(i) = (i-1)/2
                                 left(i)   = 2i+1
          1                      right(i)  = 2i+2
        /   \
       3     2
      / \   /
     5   9 8
```

| Operation | Time |
|-----------|------|
| peek min | O(1) |
| insert (sift up) | O(log n) |
| poll min (sift down) | O(log n) |
| build heap from n items | **O(n)** |

**Uses:** top-K elements, k-th largest, merge k sorted lists, median of a stream (two heaps),
Dijkstra, task scheduling.
**Top-K largest → min-heap of size K** (pop the smallest when size > K): O(n log K).

Code: [MinHeap.java](MinHeap.java) has a heap from scratch and the top-K pattern.

## 6. Trie (prefix tree)

Each edge is a character; a path from the root spells a prefix. Lookup cost depends only on
the **word length**, not on how many words are stored.

| Operation | Time |
|-----------|------|
| insert / search / startsWith | O(L) |

**Uses:** autocomplete, spell checker, longest common prefix, word search on a board, IP routing.

Code: [Trie.java](Trie.java) has insert, search, startsWith, prefix count and autocomplete.

## 7. Common mistakes

- Forgetting the `null` base case in tree recursion.
- Validating a BST by only comparing a node with its direct children. It must hold for the **whole**
  subtree, so pass a (min, max) range down.
- Integer overflow in BST validation with `Integer.MIN/MAX_VALUE` nodes. Use `long` bounds.
- Using a max-heap for "top K largest". A min-heap of size K is better.
- Building a heap by inserting one by one is O(n log n). Heapify is O(n).

## 8. Interview questions

1. **Tree vs graph?** A tree is a connected graph with no cycles and n−1 edges. Every node except the root has exactly one parent.
2. **Why does inorder of a BST give sorted output?** Left subtree (all smaller), then the node, then the right subtree (all bigger), applied recursively.
3. **Heap vs BST?** A heap gives O(1) min and is only partially ordered (no fast search). A BST is fully ordered with O(log n) search, min/max and range queries.
4. **Why is a heap stored in an array?** It is a complete tree, so there are no gaps. Parent/child positions are simple index math, with no pointers and good cache use.
5. **AVL vs red-black?** AVL is more strictly balanced, so lookups are faster. Red-black needs fewer rotations, so inserts/deletes are faster. Java uses red-black.
6. **Trie vs HashMap for a dictionary?** Both look up a word in O(L). A trie also answers prefix queries (autocomplete) and shares memory between common prefixes.
7. **BFS or DFS on a tree?** BFS for level-based or shortest-path questions. DFS (recursion) for most others, with O(h) memory.

## 9. Practice

[09-Binary-Trees](../../01-DSA-Sheet/09-Binary-Trees/) · [10-Binary-Search-Trees](../../01-DSA-Sheet/10-Binary-Search-Trees/) ·
[11-Heaps-Hashing](../../01-DSA-Sheet/11-Heaps-Hashing/) · [13-Tries](../../01-DSA-Sheet/13-Tries/)

## 10. Quick revision

- Pre = root first, in = root middle, post = root last; level order uses a queue.
- Tree recursion: null base case, ask left and right, combine.
- BST: left < node < right; inorder is sorted; O(h) operations; delete uses the inorder successor.
- Heap: complete tree in an array; O(1) peek, O(log n) insert/poll, O(n) build; top-K → min-heap of size K.
- Trie: O(L) per word, great for prefixes.
- Java: `TreeMap`/`TreeSet` = red-black tree, `PriorityQueue` = binary heap.
