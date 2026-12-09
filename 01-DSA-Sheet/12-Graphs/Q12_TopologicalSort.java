import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q12. Topological Sort (Kahn's Algorithm)
 * Companies: Amazon, Google, Flipkart, OYO, Samsung
 *
 * Problem : Order vertices of a DAG so every edge u -> v has u before v.
 * Example : 5->2, 5->0, 4->0, 4->1, 2->3, 3->1  ->  [4, 5, 2, 0, 3, 1]
 *
 * Approach: BFS on in-degrees. Start with all vertices having in-degree 0. Remove a vertex,
 *           decrease its neighbours' in-degree, and add those that become 0.
 *           (If not all vertices get output, the graph has a cycle.)
 * Time: O(V + E)   Space: O(V)
 */
public class Q12_TopologicalSort {

    static List<Integer> topoSort(int v, List<List<Integer>> adj) {
        int[] inDegree = new int[v];
        for (List<Integer> list : adj) for (int next : list) inDegree[next]++;

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < v; i++) if (inDegree[i] == 0) queue.add(i);   // no prerequisites

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : adj.get(node)) {
                if (--inDegree[next] == 0) queue.add(next);   // all prerequisites done
            }
        }
        return order;
    }

    public static void main(String[] args) {
        int v = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{5, 2}, {5, 0}, {4, 0}, {4, 1}, {2, 3}, {3, 1}};
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        System.out.println(topoSort(v, adj)); // [4, 5, 2, 0, 3, 1]
    }
}
