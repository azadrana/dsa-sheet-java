import java.util.Arrays;

/*
 * Q32. Kruskal's Minimum Spanning Tree   [IMPORTANT]
 * Companies: Amazon, Cisco, Samsung
 *
 * Problem : Total weight of the MST.
 * Example : 4 vertices, edges (0,1,10) (0,2,6) (0,3,5) (1,3,15) (2,3,4)  ->  19
 *
 * Approach: Sort edges by weight. Take each edge if it connects two DIFFERENT components
 *           (checked with Union-Find); skip it if it would form a cycle.
 * Time: O(E log E)   Space: O(V)
 */
public class Q32_KruskalMST {

    static int[] parent, rank;

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);       // path compression
        return parent[x];
    }

    static boolean union(int a, int b) {
        a = find(a); b = find(b);
        if (a == b) return false;                               // same component -> cycle
        if (rank[a] < rank[b]) { int t = a; a = b; b = t; }     // union by rank
        parent[b] = a;
        if (rank[a] == rank[b]) rank[a]++;
        return true;
    }

    static int kruskal(int v, int[][] edges) {
        Arrays.sort(edges, (x, y) -> x[2] - y[2]);              // cheapest first
        parent = new int[v];
        rank = new int[v];
        for (int i = 0; i < v; i++) parent[i] = i;

        int total = 0, used = 0;
        for (int[] e : edges) {
            if (union(e[0], e[1])) {                            // safe edge
                total += e[2];
                if (++used == v - 1) break;                     // MST complete
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}};
        System.out.println(kruskal(4, edges)); // 19
    }
}
