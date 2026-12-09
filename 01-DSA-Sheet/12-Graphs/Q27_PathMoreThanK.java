import java.util.ArrayList;
import java.util.List;

/*
 * Q27. Find if there is a Path of more than k Length from a Source
 * Companies: Cisco, Intuit
 *
 * Problem : Weighted undirected graph. Is there a simple path (no repeated vertex) starting
 *           at src with total weight >= k?
 * Example : graph in main(), src = 0, k = 58 -> true; k = 62 -> false
 *
 * Approach: Backtracking DFS. Subtract each edge weight from k as we go; if k <= 0 we
 *           are done. Mark vertices on the current path to avoid cycles; unmark on return.
 * Time: O(V!) worst   Space: O(V)
 */
public class Q27_PathMoreThanK {

    static boolean pathMoreThanK(int node, int k, List<List<int[]>> adj, boolean[] onPath) {
        if (k <= 0) return true;                       // already long enough
        onPath[node] = true;
        for (int[] e : adj.get(node)) {
            int next = e[0], w = e[1];
            if (onPath[next]) continue;                // would create a cycle
            if (w >= k) { onPath[node] = false; return true; }
            if (pathMoreThanK(next, k - w, adj, onPath)) { onPath[node] = false; return true; }
        }
        onPath[node] = false;                          // backtrack
        return false;
    }

    public static void main(String[] args) {
        int v = 9;
        int[][] edges = {{0, 1, 4}, {0, 7, 8}, {1, 2, 8}, {1, 7, 11}, {2, 3, 7}, {2, 8, 2}, {2, 5, 4},
                         {3, 4, 9}, {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1}, {6, 8, 6}, {7, 8, 7}};
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(new int[]{e[1], e[2]}); adj.get(e[1]).add(new int[]{e[0], e[2]}); }

        System.out.println(pathMoreThanK(0, 58, adj, new boolean[v])); // true
        System.out.println(pathMoreThanK(0, 62, adj, new boolean[v])); // false
    }
}
