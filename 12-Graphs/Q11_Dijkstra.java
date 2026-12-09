import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/*
 * Q11. Dijkstra's Shortest Path Algorithm
 * Companies: Amazon
 *
 * Problem : Shortest distance from a source to every vertex (non-negative weights).
 * Example : graph in main(), source 0  ->  [0, 4, 12, 19, 21, 11, 9, 8, 14]
 *
 * Approach: Min-heap of {distance, vertex}. Pop the closest unfinished vertex and relax
 *           its edges (if dist[u] + w < dist[v], update and push). Skip stale heap entries.
 * Time: O((V + E) log V)   Space: O(V + E)
 */
public class Q11_Dijkstra {

    static int[] dijkstra(int v, List<List<int[]>> adj, int src) {
        int[] dist = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);   // {dist, node}
        pq.add(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];
            if (d > dist[u]) continue;                 // old entry, skip
            for (int[] edge : adj.get(u)) {
                int next = edge[0], weight = edge[1];
                if (dist[u] + weight < dist[next]) {   // found a shorter path
                    dist[next] = dist[u] + weight;
                    pq.add(new int[]{dist[next], next});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int v = 9;
        int[][] edges = {{0, 1, 4}, {0, 7, 8}, {1, 2, 8}, {1, 7, 11}, {2, 3, 7}, {2, 8, 2}, {2, 5, 4},
                         {3, 4, 9}, {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1}, {6, 8, 6}, {7, 8, 7}};
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {                         // undirected weighted graph
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        System.out.println(Arrays.toString(dijkstra(v, adj, 0))); // [0, 4, 12, 19, 21, 11, 9, 8, 14]
    }
}
