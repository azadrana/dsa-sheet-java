import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q1. BFS (Breadth First Search) of a Graph
 * Companies: Samsung, Delhivery, SAP Labs
 *
 * Problem : Print the BFS traversal starting from vertex 0.
 * Example : edges 0-1, 0-2, 0-3, 2-4  ->  0 1 2 3 4
 *
 * Approach: Queue + visited array. Visit a vertex, then all its neighbours (level by level).
 *           Mark vertices visited when they are ADDED to the queue (avoids duplicates).
 * Time: O(V + E)   Space: O(V)
 */
public class Q01_BFS {

    static List<Integer> bfs(int vertices, List<List<Integer>> adj) {
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : adj.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;      // mark when added
                    queue.add(next);
                }
            }
        }
        return order;
    }

    public static void main(String[] args) {
        int v = 5;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0, 1}, {0, 2}, {0, 3}, {2, 4}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        System.out.println(bfs(v, adj)); // [0, 1, 2, 3, 4]
    }
}
