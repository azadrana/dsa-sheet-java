import java.util.ArrayList;
import java.util.List;

/*
 * Q6. Detect Cycle in an Undirected Graph
 * Companies: Samsung
 *
 * Problem : Does an undirected graph contain a cycle?
 * Example : 0-1, 1-2, 2-0  ->  true;   0-1, 1-2  ->  false
 *
 * Approach: DFS remembering the parent. If we see an already-visited neighbour that is NOT
 *           the parent, there is a cycle. Run from every unvisited vertex (graph may be disconnected).
 * Time: O(V + E)   Space: O(V)
 */
public class Q06_DetectCycleUndirected {

    static boolean hasCycle(int v, List<List<Integer>> adj) {
        boolean[] visited = new boolean[v];
        for (int i = 0; i < v; i++) {
            if (!visited[i] && dfs(i, -1, adj, visited)) return true;
        }
        return false;
    }

    static boolean dfs(int node, int parent, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                if (dfs(next, node, adj, visited)) return true;
            } else if (next != parent) {
                return true;                     // visited and not my parent -> cycle
            }
        }
        return false;
    }

    static List<List<Integer>> graph(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        return adj;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(3, graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}))); // true
        System.out.println(hasCycle(3, graph(3, new int[][]{{0, 1}, {1, 2}})));         // false
    }
}
