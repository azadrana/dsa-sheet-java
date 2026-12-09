import java.util.ArrayList;
import java.util.List;

/*
 * Q2. DFS (Depth First Search) of a Graph
 * Companies: Samsung, Intuit, Goldman Sachs
 *
 * Problem : Print the DFS traversal starting from vertex 0.
 * Example : edges 0-1, 0-2, 0-3, 2-4  ->  0 1 2 4 3
 *
 * Approach: Recursion + visited array. Go as deep as possible along one neighbour before
 *           trying the next one.
 * Time: O(V + E)   Space: O(V)
 */
public class Q02_DFS {

    static void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int next : adj.get(node)) {
            if (!visited[next]) dfs(next, adj, visited, order);   // go deeper
        }
    }

    public static void main(String[] args) {
        int v = 5;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0, 1}, {0, 2}, {0, 3}, {2, 4}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }

        List<Integer> order = new ArrayList<>();
        dfs(0, adj, new boolean[v], order);
        System.out.println(order); // [0, 1, 2, 4, 3]
    }
}
