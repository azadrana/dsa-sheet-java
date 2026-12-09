import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/*
 * Q22. Kosaraju's Algorithm (Strongly Connected Components)
 * Companies: Paytm
 *
 * Problem : Count strongly connected components (every vertex reaches every other inside one).
 * Example : edges 1->0, 0->2, 2->1, 0->3, 3->4  ->  3   ({0,1,2}, {3}, {4})
 *
 * Approach:
 *   1. DFS on the graph; push each vertex on a stack when it FINISHES.
 *   2. Reverse all edges.
 *   3. Pop vertices from the stack; each DFS on the reversed graph from an unvisited
 *      vertex discovers exactly one SCC.
 * Time: O(V + E)   Space: O(V + E)
 */
public class Q22_KosarajuSCC {

    static void fillOrder(int node, List<List<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[node] = true;
        for (int next : adj.get(node)) if (!visited[next]) fillOrder(next, adj, visited, stack);
        stack.push(node);                                // finished
    }

    static void dfs(int node, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int next : adj.get(node)) if (!visited[next]) dfs(next, adj, visited);
    }

    static int countSCC(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>(), reversed = new ArrayList<>();
        for (int i = 0; i < v; i++) { adj.add(new ArrayList<>()); reversed.add(new ArrayList<>()); }
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); reversed.get(e[1]).add(e[0]); }

        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[v];
        for (int i = 0; i < v; i++) if (!visited[i]) fillOrder(i, adj, visited, stack);  // step 1

        visited = new boolean[v];
        int count = 0;
        while (!stack.isEmpty()) {                                                         // step 3
            int node = stack.pop();
            if (!visited[node]) {
                dfs(node, reversed, visited);
                count++;                                 // one whole SCC visited
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSCC(5, new int[][]{{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}})); // 3
    }
}
