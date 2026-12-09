# 12 - Graphs

Total questions: **40**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [BFS (Breadth First Search) of a Graph](Q01_BFS.java) | Queue + visited array. Visit a vertex, then all its neighbours (level by level). | Time: O(V + E)   Space: O(V) | Samsung, Delhivery, SAP Labs |
| 2 | [DFS (Depth First Search) of a Graph](Q02_DFS.java) | Recursion + visited array. Go as deep as possible along one neighbour before trying the next one. | Time: O(V + E)   Space: O(V) | Samsung, Intuit, Goldman Sachs |
| 3 | [Flood Fill Algorithm  (LeetCode 733)](Q03_FloodFill.java) | DFS from the start cell, recoloring cells that have the original color. | Time: O(rows * cols)   Space: O(rows * cols) recursion | Google, Adobe, Apple |
| 4 | [Number of Triangles in an Undirected Graph](Q04_NumberOfTriangles.java) | Check every triple i < j < k: if all three edges exist, it's a triangle. | Time: O(V^3)   Space: O(1) | IBM |
| 5 | [Detect Cycle in a (Directed) Graph](Q05_DetectCycleDirected.java) | DFS with three states: 0 = unvisited, 1 = in the current DFS path, 2 = done. | Time: O(V + E)   Space: O(V) | Lenskart |
| 6 | [Detect Cycle in an Undirected Graph](Q06_DetectCycleUndirected.java) | DFS remembering the parent. If we see an already-visited neighbour that is NOT the parent, there is a cycle. | Time: O(V + E)   Space: O(V) | Samsung |
| 7 | [Rat in a Maze Problem (moves: right and down only)](Q07_RatInMazeForwardDown.java) | DFS/backtracking on the grid graph. | Time: O(2^(n*n)) worst   Space: O(n*n) | ShareChat, Directi |
| 8 | [Steps by Knight (minimum moves to reach target)](Q08_StepsByKnight.java) | BFS on board cells (each cell is a node, knight moves are edges). | Time: O(n^2)   Space: O(n^2) | Samsung |
| 9 | [Clone Graph  (LeetCode 133)](Q09_CloneGraph.java) | DFS with a HashMap original -> copy. | Time: O(V + E)   Space: O(V) | Google, MAQ Software, Apple, Facebook |
| 10 | [Number of Operations to Make Network Connected  (LeetCode 1319)](Q10_MakeNetworkConnected.java) | Need at least n - 1 cables. Count connected components with Union-Find; answer = components - 1 (each extra cable joins two components). | Time: O(E * alpha(n))   Space: O(n) | Samsung |
| 11 | [Dijkstra's Shortest Path Algorithm](Q11_Dijkstra.java) | Min-heap of {distance, vertex}. Pop the closest unfinished vertex and relax its edges (if dist[u] + w < dist[v], update and push). | Time: O((V + E) log V)   Space: O(V + E) | Amazon |
| 12 | [Topological Sort (Kahn's Algorithm)](Q12_TopologicalSort.java) | BFS on in-degrees. Start with all vertices having in-degree 0. Remove a vertex, decrease its neighbours' in-degree, and add those that become 0. | Time: O(V + E)   Space: O(V) | Amazon, Google, Flipkart, OYO, Samsung |
| 13 | [Oliver and the Game (HackerEarth)](Q13_OliverAndTheGame.java) | One DFS assigns entry time in[] and exit time out[] to each node. | Time: O(n) preprocessing, O(1) per query   Space: O(n) | ShareChat, Directi |
| 14 | [Minimum Time Taken by Each Job to be Completed given by a DAG](Q14_MinTimeJobsDAG.java) | Kahn's topological sort level by level. | Time: O(V + E)   Space: O(V) | Amazon |
| 15 | [Find Whether it is Possible to Finish all Tasks (Course Schedule)  (LeetCode 207)](Q15_CanFinishAllTasks.java) | Possible iff the dependency graph has no cycle. | Time: O(V + E)   Space: O(V + E) | Directi, ShareChat |
| 16 | [Find the Number of Islands (8 directions, BFS)](Q16_NumberOfIslands8Directions.java) | For every unvisited land cell, run BFS to mark its whole island; count++. | Time: O(rows * cols)   Space: O(rows * cols) | Razorpay |
| 17 | [Prim's Algorithm (Minimum Spanning Tree)](Q17_PrimsMST.java) | Grow the tree from vertex 0. Min-heap of {weight, vertex}: always add the cheapest edge that reaches a NEW vertex. | Time: O(E log V)   Space: O(V + E) | Visa |
| 18 | [Detect a Negative Weighted Cycle](Q18_NegativeWeightCycle.java) | Bellman-Ford. Relax all edges V - 1 times (enough for all shortest paths). | Time: O(V * E)   Space: O(V) | Amazon |
| 19 | [Floyd Warshall (All-Pairs Shortest Paths)](Q19_FloydWarshall.java) | DP over intermediate vertices. | Time: O(V^3)   Space: O(V^2) | Google, Uber |
| 20 | [Graph Coloring (Greedy)](Q20_GraphColoringGreedy.java) | Process vertices in order; give each vertex the smallest color not used by its already-colored neighbours. | Time: O(V + E)   Space: O(V) | Morgan Stanley |
| 21 | [Snakes and Ladders (minimum dice throws)](Q21_SnakesAndLadders.java) | BFS on cells. From cell c, a throw reaches c+1..c+6 (then follow snake/ladder). | Time: O(n * 6)   Space: O(n) | Goldman Sachs, MakeMyTrip |
| 22 | [Kosaraju's Algorithm (Strongly Connected Components)](Q22_KosarajuSCC.java) | 1. DFS on the graph; push each vertex on a stack when it FINISHES. 2. Reverse all edges. | Time: O(V + E)   Space: O(V + E) | Paytm |
| 23 | [Journey to the Moon (HackerRank)](Q23_JourneyToTheMoon.java) | Union-Find to get country sizes. | Time: O(n + p)   Space: O(n) | Lenskart, Payload |
| 24 | [Vertex Cover (minimum, small graphs)](Q24_VertexCover.java) | The problem is NP-hard, so for small n (<= 20) try every subset with a bitmask and keep the smallest one that covers all edges. | Time: O(2^n * E)   Space: O(1) | Intuit |
| 25 | [M Coloring Problem (adjacency list version)](Q25_MColoringAdjList.java) | Backtracking. Color vertices one by one with any color 1..m that no neighbour has. | Time: O(m^V)   Space: O(V) | Uber |
| 26 | [Cheapest Flights Within K Stops  (LeetCode 787)](Q26_CheapestFlightsKStops.java) | Bellman-Ford limited to k + 1 rounds. | Time: O(k * E)   Space: O(n) | Uber, PayPal |
| 27 | [Find if there is a Path of more than k Length from a Source](Q27_PathMoreThanK.java) | Backtracking DFS. Subtract each edge weight from k as we go; if k <= 0 we are done. | Time: O(V!) worst   Space: O(V) | Cisco, Intuit |
| 28 | [Bellman Ford Algorithm (single source shortest path, negative weights allowed)](Q28_BellmanFord.java) | Relax every edge V - 1 times (a shortest path has at most V - 1 edges). | Time: O(V * E)   Space: O(V) | ShareChat, Directi |
| 29 | [Bipartite Graph  (LeetCode 785)](Q29_BipartiteGraph.java) | BFS 2-coloring. Color the start 0; every neighbour gets the opposite color. | Time: O(V + E)   Space: O(V) | Microsoft, Flipkart |
| 30 | [Word Ladder  (LeetCode 127)](Q30_WordLadder.java) | BFS where each word is a node and words differing by one letter are connected. | Time: O(N * L * 26)   Space: O(N) | Microsoft |
| 31 | [Alien Dictionary](Q31_AlienDictionary.java) | Compare each pair of ADJACENT words; the first different letter gives an edge | Time: O(total characters + k)   Space: O(k^2) | Samsung |
| 32 | [Kruskal's Minimum Spanning Tree   [IMPORTANT]](Q32_KruskalMST.java) | Sort edges by weight. Take each edge if it connects two DIFFERENT components | Time: O(E log E)   Space: O(V) | Amazon, Cisco, Samsung |
| 33 | [Total Number of Spanning Trees in a Graph](Q33_TotalSpanningTrees.java) | Kirchhoff's Matrix Tree Theorem. | Time: O(V^3)   Space: O(V^2) | Amazon, Cisco, Samsung, Microsoft, Flipkart |
| 34 | [Travelling Salesman Problem   [IMPORTANT]](Q34_TravellingSalesman.java) | DP with bitmask (Held-Karp). dp[mask][i] = minimum cost to start at 0, visit exactly the cities in 'mask', and currently be at city i. | Time: O(2^n * n^2)   Space: O(2^n * n) | Google, Microsoft, Opera |
| 35 | [Find Longest Path in a Directed Acyclic Graph](Q35_LongestPathInDAG.java) | Topological order (DFS finishing order). | Time: O(V + E)   Space: O(V) | Google |
| 36 | [Two Clique Problem](Q36_TwoCliqueProblem.java) | Two vertices that are NOT connected must be in different groups. | Time: O(V^2)   Space: O(V^2) | Microsoft |
| 37 | [Minimise the Cash Flow (heap version)](Q37_MinimiseCashFlowHeaps.java) | Net amount per person. Max-heap of creditors and max-heap of debtors. | Time: O(n log n)   Space: O(n) | Intuit, Uber |
| 38 | [Chinese Postman (Route Inspection) Problem](Q38_ChinesePostman.java) | - If every vertex has even degree, an Euler circuit exists: answer = sum of all edges. | Time: O(V^3 + 2^k * k)  k = odd vertices   Space: O(V^2 + 2^k) | Intuit |
| 39 | [Water Jug Problem (BFS on states)](Q39_WaterJugBFS.java) | Each state is (x, y) = water in each jug. | Time: O(a * b)   Space: O(a * b) | Intuit, Uber |
| 40 | [Water Jug 2 (Two Water Jug Puzzle - math approach)](Q40_TwoWaterJugPuzzle.java) | 1. Possible only if d <= max(m, n) and d % gcd(m, n) == 0 (Bezout's identity). | Time: O(m + n)   Space: O(1) | MakeMyTrip, MAQ Software |
