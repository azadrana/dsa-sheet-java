/*
 * Q25. Check if a Given Graph is a Tree or Not
 * Companies: Microsoft, Amazon
 *
 * Problem : An undirected graph is a tree if it is connected and has no cycle.
 * Example : n = 5, edges (1,0) (0,2) (0,3) (3,4)  ->  true
 *           n = 5, edges (1,0) (0,2) (2,1) (0,3) (3,4)  ->  false (cycle 0-1-2)
 *
 * Approach: A tree with n nodes has exactly n - 1 edges. Use Union-Find:
 *           if an edge joins two nodes already connected -> cycle -> not a tree.
 *           n - 1 edges with no cycle means the graph is also connected.
 * Time: O(E * alpha(n))   Space: O(n)
 */
public class Q25_IsGraphATree {

    static int[] parent;

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
        return parent[x];
    }

    static boolean isTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;           // wrong edge count
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] e : edges) {
            int a = find(e[0]), b = find(e[1]);
            if (a == b) return false;                      // already connected -> cycle
            parent[a] = b;                                 // union
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isTree(5, new int[][]{{1, 0}, {0, 2}, {0, 3}, {3, 4}}));          // true
        System.out.println(isTree(5, new int[][]{{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}));  // false
    }
}
