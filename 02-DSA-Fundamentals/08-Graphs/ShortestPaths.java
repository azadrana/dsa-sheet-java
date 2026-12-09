/*
 * Shortest Paths in Weighted Graphs
 *
 * 1. Dijkstra: non-negative weights. Always expand the closest unfinished node (min-heap).
 *    Time O((V + E) log V)
 * 2. Bellman-Ford: works with NEGATIVE weights. Relax every edge V-1 times.
 *    If an edge can still be relaxed after that -> NEGATIVE CYCLE.  Time O(V * E)
 * 3. Floyd-Warshall: ALL pairs. dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]).
 *    Time O(V^3)
 * (Unweighted graph -> plain BFS is enough. 0/1 weights -> 0-1 BFS with a deque.)
 *
 * "Relax" an edge u -> v with weight w: if dist[u] + w < dist[v], update dist[v].
 */
import java.util.*;

public class ShortestPaths {

    static final int INF = Integer.MAX_VALUE;

    static int[] dijkstra(int n, int[][] edges, int source) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) graph.get(e[0]).add(new int[]{e[1], e[2]});   // directed

        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[source] = 0;
        // heap of {node, distance}, smallest distance first
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        heap.offer(new int[]{source, 0});

        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            int node = top[0], d = top[1];
            if (d > dist[node]) continue;              // stale entry, a shorter path was found already
            for (int[] edge : graph.get(node)) {
                int next = edge[0], weight = edge[1];
                if (dist[node] + weight < dist[next]) { // relax
                    dist[next] = dist[node] + weight;
                    heap.offer(new int[]{next, dist[next]});
                }
            }
        }
        return dist;
    }

    // Returns null if a negative cycle is reachable.
    static int[] bellmanFord(int n, int[][] edges, int source) {
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[source] = 0;
        for (int round = 1; round < n; round++) {       // V-1 rounds
            for (int[] e : edges) {
                if (dist[e[0]] != INF && dist[e[0]] + e[2] < dist[e[1]]) {
                    dist[e[1]] = dist[e[0]] + e[2];
                }
            }
        }
        for (int[] e : edges) {                         // one more round: still improving?
            if (dist[e[0]] != INF && dist[e[0]] + e[2] < dist[e[1]]) return null;
        }
        return dist;
    }

    static int[][] floydWarshall(int n, int[][] edges) {
        int big = 1_000_000_000;                        // "infinity" that won't overflow when added
        int[][] dist = new int[n][n];
        for (int[] row : dist) Arrays.fill(row, big);
        for (int i = 0; i < n; i++) dist[i][i] = 0;
        for (int[] e : edges) dist[e[0]][e[1]] = Math.min(dist[e[0]][e[1]], e[2]);

        for (int k = 0; k < n; k++)                     // allow k as a middle stop
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j]) dist[i][j] = dist[i][k] + dist[k][j];
        return dist;
    }

    public static void main(String[] args) {
        // Directed edges:  0->1 (4), 0->2 (1), 2->1 (2), 1->3 (5), 2->3 (8)
        // Best path to 1 is 0->2->1 = 3 (not the direct edge 4). Best to 3 is 0->2->1->3 = 8.
        int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 5}, {2, 3, 8}};
        System.out.println(Arrays.toString(dijkstra(4, edges, 0)));      // [0, 3, 1, 8]
        System.out.println(Arrays.toString(bellmanFord(4, edges, 0)));   // [0, 3, 1, 8]

        int[][] negative = {{0, 1, 4}, {0, 2, 5}, {2, 1, -3}};            // negative edge, no cycle
        System.out.println(Arrays.toString(bellmanFord(3, negative, 0)));// [0, 2, 5]
        int[][] negCycle = {{0, 1, 1}, {1, 2, -2}, {2, 1, 1}};
        System.out.println(bellmanFord(3, negCycle, 0));                 // null (negative cycle)

        int[][] all = floydWarshall(4, edges);
        System.out.println(Arrays.toString(all[0]));                     // [0, 3, 1, 8]
        System.out.println(all[2][3]);                                   // 7 (2 -> 1 -> 3)
    }
}
