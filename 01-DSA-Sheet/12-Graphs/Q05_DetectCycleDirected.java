import java.util.ArrayList;
import java.util.List;

/*
 * Q5. Detect Cycle in a (Directed) Graph
 * Companies: Lenskart
 *
 * Problem : Does a directed graph contain a cycle?
 * Example : 0->1, 1->2, 2->0, 2->3  ->  true
 *
 * Approach: DFS with three states: 0 = unvisited, 1 = in the current DFS path, 2 = done.
 *           Reaching a node that is still "in the current path" means a back edge -> cycle.
 * Time: O(V + E)   Space: O(V)
 */
public class Q05_DetectCycleDirected {

    static boolean hasCycle(int v, List<List<Integer>> adj) {
        int[] state = new int[v];
        for (int i = 0; i < v; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) return true;
        }
        return false;
    }

    static boolean dfs(int node, List<List<Integer>> adj, int[] state) {
        state[node] = 1;                                   // on the current path
        for (int next : adj.get(node)) {
            if (state[next] == 1) return true;             // back edge -> cycle
            if (state[next] == 0 && dfs(next, adj, state)) return true;
        }
        state[node] = 2;                                   // fully explored
        return false;
    }

    static List<List<Integer>> graph(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        return adj;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(4, graph(4, new int[][]{{0, 1}, {1, 2}, {2, 0}, {2, 3}}))); // true
        System.out.println(hasCycle(4, graph(4, new int[][]{{0, 1}, {1, 2}, {2, 3}})));         // false
    }
}
