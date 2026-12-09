import java.util.ArrayList;
import java.util.List;

/*
 * Q25. M Coloring Problem (adjacency list version)
 * Companies: Uber
 *
 * Problem : Can the graph be colored with at most m colors (adjacent vertices different)?
 *           (Matrix version is in Backtracking/Q08.)
 * Example : 4 vertices, edges 0-1,1-2,2-3,3-0,0-2, m = 3 -> true; m = 2 -> false
 *
 * Approach: Backtracking. Color vertices one by one with any color 1..m that no
 *           neighbour has. Undo and try another color on failure.
 * Time: O(m^V)   Space: O(V)
 */
public class Q25_MColoringAdjList {

    static boolean solve(int node, List<List<Integer>> adj, int m, int[] color) {
        if (node == adj.size()) return true;               // all colored
        for (int c = 1; c <= m; c++) {
            boolean ok = true;
            for (int next : adj.get(node)) if (color[next] == c) { ok = false; break; }
            if (!ok) continue;
            color[node] = c;
            if (solve(node + 1, adj, m, color)) return true;
            color[node] = 0;                               // backtrack
        }
        return false;
    }

    public static void main(String[] args) {
        int v = 4;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        System.out.println(solve(0, adj, 3, new int[v])); // true
        System.out.println(solve(0, adj, 2, new int[v])); // false
    }
}
