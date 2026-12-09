# 08 - Graphs

> A graph is a set of **nodes** connected by **edges**. Maps (cities + roads), social networks
> (people + friendships), course prerequisites and the internet are all graphs.
> Almost every graph problem is **BFS or DFS** plus a small twist.

## 1. Vocabulary

| Term | Meaning |
|------|---------|
| Directed / undirected | edges have a direction (follow on Instagram) or not (Facebook friends) |
| Weighted | edges have a cost (distance, time) |
| Degree | number of edges at a node (in-degree / out-degree for directed graphs) |
| Path / cycle | sequence of edges / a path that returns to its start |
| Connected component | a group of nodes reachable from each other |
| DAG | Directed Acyclic Graph, which has a topological order |
| Tree | connected, no cycles, exactly V − 1 edges |

## 2. Representation

| | Adjacency matrix | Adjacency list |
|---|------------------|----------------|
| Space | O(V²) | O(V + E) |
| Is there an edge u-v? | O(1) | O(degree) |
| Visit all neighbours | O(V) | O(degree) |
| Use when | dense graph, V ≤ ~1000 | **almost always** |

Code: [GraphRepresentation.java](GraphRepresentation.java)

## 3. BFS vs DFS

| | BFS | DFS |
|---|-----|-----|
| Data structure | queue | recursion / stack |
| Explores | layer by layer | one path as deep as possible |
| Shortest path (unweighted) | **Yes** | No |
| Typical uses | shortest path, level order, multi-source spread (rotting oranges) | components, cycle detection, topological sort, backtracking |
| Time / space | O(V + E) / O(V) | O(V + E) / O(V) |

**Grids are graphs too:** each cell is a node, its 4 neighbours are edges.
Number of islands, flood fill and rotting oranges are BFS/DFS on a grid.

Code: [BfsDfs.java](BfsDfs.java) has BFS, DFS, shortest distance, components and islands.

## 4. Choosing the algorithm

```
Need shortest path?
 ├── unweighted                     → BFS
 ├── weights 0 or 1                 → 0-1 BFS (deque)
 ├── non-negative weights           → Dijkstra  O((V+E) log V)
 ├── negative weights               → Bellman-Ford  O(V·E)  (also detects negative cycles)
 └── all pairs, small V (≤ 400)     → Floyd-Warshall  O(V³)

Order tasks with dependencies?      → Topological sort (Kahn's BFS or DFS); cycle → impossible
Connect everything at minimum cost? → MST: Kruskal (sort edges + Union-Find) or Prim (heap)
Are a and b in the same group?      → Union-Find (or BFS/DFS)
Cycle detection?                    → undirected: Union-Find or DFS with parent
                                      directed: DFS with recursion stack, or Kahn's count < V
```

| Algorithm | Code |
|-----------|------|
| Topological sort (Kahn + DFS) | [TopologicalSort.java](TopologicalSort.java) |
| Dijkstra, Bellman-Ford, Floyd-Warshall | [ShortestPaths.java](ShortestPaths.java) |
| Union-Find, Kruskal, Prim | [UnionFindAndMST.java](UnionFindAndMST.java) |

## 5. Dijkstra in 5 lines

1. `dist[source] = 0`, everything else = ∞; push `(source, 0)` into a min-heap.
2. Pop the node with the smallest distance.
3. If it's an old (stale) entry, skip it.
4. For each neighbour, if `dist[node] + w < dist[next]`, update it and push.
5. Repeat until the heap is empty.

**Why not with negative weights?** Dijkstra treats a popped node as final. A negative edge found
later could make that node cheaper, and Dijkstra never revisits it.

## 6. Common mistakes

- Forgetting `visited` → infinite loop on cycles.
- BFS: marking visited when **polling** instead of when **adding**. The same node gets queued many times.
- Grid DFS: checking bounds **after** reading `grid[r][c]` → `ArrayIndexOutOfBoundsException`.
- Dijkstra with `Integer.MAX_VALUE + w` → overflow. Check `dist != INF` first, or use a large safe constant.
- Recursion too deep on big grids (10⁶ cells) → `StackOverflowError`. Use BFS or an explicit stack.

## 7. Interview questions

1. **BFS vs DFS, when to use which?** BFS for shortest path in unweighted graphs and anything level-based. DFS for exploring everything, components, cycles and topological order.
2. **How do you detect a cycle in a directed graph?** DFS with three states (unvisited, in the current path, done). Reaching a node that is "in the current path" means a cycle. Or Kahn's algorithm processing fewer than V nodes.
3. **Dijkstra vs Bellman-Ford?** Dijkstra is faster but needs non-negative weights. Bellman-Ford handles negative weights and detects negative cycles.
4. **Kruskal vs Prim?** Kruskal sorts edges (good for sparse graphs or when you already have an edge list). Prim grows from a node with a heap (good for dense graphs).
5. **What is Union-Find's complexity?** Almost O(1) per operation, α(n), with path compression and union by rank/size.
6. **What real systems use graphs?** Google Maps (shortest path), LinkedIn (degrees of connection, BFS), package managers and build tools (topological sort), network design (MST).

## 8. Practice

[12-Graphs](../../01-DSA-Sheet/12-Graphs/) has 40 questions.

## 9. Quick revision

- Adjacency list: O(V + E). Always use `visited`.
- BFS = queue = shortest path (unweighted). DFS = recursion = explore/components/topo.
- Dijkstra: min-heap, no negative weights. Bellman-Ford: V−1 rounds, negative OK. Floyd: O(V³) all pairs.
- Topological sort only for DAGs: Kahn (in-degree 0 queue) or DFS post-order reversed.
- MST: Kruskal = sort + Union-Find; Prim = heap. Both give the same total.
- Union-Find: path compression + union by size → ~O(1).
