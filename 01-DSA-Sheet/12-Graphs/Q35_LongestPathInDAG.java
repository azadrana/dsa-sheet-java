import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/*
 * Q35. Find Longest Path in a Directed Acyclic Graph
 * Companies: Google
 *
 * Problem : Longest distance from src to every vertex in a weighted DAG.
 *           (NP-hard for general graphs, but easy for DAGs.)
 * Example : edges (0,1,5) (0,2,3) (1,3,6) (1,2,2) (2,4,4) (2,5,2) (2,3,7) (3,5,1) (3,4,-1) (4,5,-2)
 *           src 1  ->  [INF, 0, 2, 9, 8, 10]
 *
 * Approach: Topological order (DFS finishing order). Process vertices in that order and
 *           relax edges with MAX instead of min: dist[v] = max(dist[v], dist[u] + w).
 * Time: O(V + E)   Space: O(V)
 */
public class Q35_LongestPathInDAG {

    static final int NEG_INF = Integer.MIN_VALUE;

    static void topo(int u, List<List<int[]>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int[] e : adj.get(u)) if (!visited[e[0]]) topo(e[0], adj, visited, stack);
        stack.push(u);
    }

    static int[] longestPath(int v, List<List<int[]>> adj, int src) {
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[v];
        for (int i = 0; i < v; i++) if (!visited[i]) topo(i, adj, visited, stack);

        int[] dist = new int[v];
        Arrays.fill(dist, NEG_INF);
        dist[src] = 0;
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (dist[u] == NEG_INF) continue;           // not reachable from src
            for (int[] e : adj.get(u)) {
                dist[e[0]] = Math.max(dist[e[0]], dist[u] + e[1]);   // longer path
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int v = 6;
        int[][] edges = {{0, 1, 5}, {0, 2, 3}, {1, 3, 6}, {1, 2, 2}, {2, 4, 4}, {2, 5, 2},
                         {2, 3, 7}, {3, 5, 1}, {3, 4, -1}, {4, 5, -2}};
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(new int[]{e[1], e[2]});

        int[] dist = longestPath(v, adj, 1);
        StringBuilder sb = new StringBuilder();
        for (int d : dist) sb.append(d == NEG_INF ? "INF" : d).append(" ");
        System.out.println(sb.toString().trim()); // INF 0 2 9 8 10
    }
}
