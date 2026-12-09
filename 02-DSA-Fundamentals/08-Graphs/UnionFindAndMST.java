/*
 * Union-Find (Disjoint Set Union) + Minimum Spanning Tree
 *
 * Union-Find keeps groups of elements:
 *   find(x)     -> the representative (root) of x's group
 *   union(a, b) -> merge the two groups
 * Two optimizations make both almost O(1) (inverse Ackermann, α(n)):
 *   - path compression: point nodes directly at the root while finding
 *   - union by rank/size: attach the smaller tree under the bigger one
 * Uses: connected components, cycle detection in undirected graphs, Kruskal's MST.
 *
 * MST = a subset of edges connecting ALL vertices with MINIMUM total weight and no cycles
 *       (exactly V-1 edges).
 *   Kruskal: sort edges by weight, add each edge if it doesn't form a cycle (Union-Find).
 *            O(E log E)
 *   Prim   : grow the tree from a start node, always add the cheapest edge leaving it (min-heap).
 *            O(E log V)
 */
import java.util.*;

public class UnionFindAndMST {

    static class UnionFind {
        int[] parent, size;

        UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }   // each node alone
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
            return parent[x];
        }

        // Returns false if a and b were already in the same group (edge would make a cycle)
        boolean union(int a, int b) {
            int rootA = find(a), rootB = find(b);
            if (rootA == rootB) return false;
            if (size[rootA] < size[rootB]) { int t = rootA; rootA = rootB; rootB = t; }
            parent[rootB] = rootA;                              // smaller under bigger
            size[rootA] += size[rootB];
            return true;
        }
    }

    static int kruskal(int n, int[][] edges, List<int[]> chosen) {
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));   // cheapest first
        UnionFind uf = new UnionFind(n);
        int total = 0;
        for (int[] e : sorted) {
            if (uf.union(e[0], e[1])) {        // different groups -> no cycle -> take it
                total += e[2];
                chosen.add(e);
            }
        }
        return total;
    }

    static int prim(int n, int[][] edges) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], e[2]});
            graph.get(e[1]).add(new int[]{e[0], e[2]});
        }
        boolean[] inTree = new boolean[n];
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));  // {node, weight}
        heap.offer(new int[]{0, 0});
        int total = 0;
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            if (inTree[top[0]]) continue;          // already connected
            inTree[top[0]] = true;
            total += top[1];
            for (int[] edge : graph.get(top[0])) {
                if (!inTree[edge[0]]) heap.offer(edge);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        UnionFind uf = new UnionFind(5);
        uf.union(0, 1);
        uf.union(3, 4);
        System.out.println(uf.find(1) == uf.find(0));   // true
        System.out.println(uf.find(1) == uf.find(3));   // false
        System.out.println(uf.union(0, 1));             // false (already connected -> cycle)

        //  0 -10- 1, 0 -6- 2, 0 -5- 3, 1 -15- 3, 2 -4- 3
        int[][] edges = {{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}};
        List<int[]> chosen = new ArrayList<>();
        System.out.println("Kruskal total " + kruskal(4, edges, chosen));   // 19
        for (int[] e : chosen) System.out.println("  " + e[0] + "-" + e[1] + " (" + e[2] + ")");
        // 2-3 (4), 0-3 (5), 0-1 (10)
        System.out.println("Prim total " + prim(4, edges));                 // 19
    }
}
