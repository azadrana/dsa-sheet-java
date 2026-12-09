import java.util.Arrays;

/*
 * Q28. Bellman Ford Algorithm (single source shortest path, negative weights allowed)
 * Companies: ShareChat, Directi
 *
 * Problem : Shortest distances from src; report if a negative cycle is reachable.
 * Example : edges (0,1,-1) (0,2,4) (1,2,3) (1,3,2) (1,4,2) (3,2,5) (3,1,1) (4,3,-3)
 *           src 0  ->  [0, -1, 2, -2, 1]
 *
 * Approach: Relax every edge V - 1 times (a shortest path has at most V - 1 edges).
 *           One extra round: if anything still improves -> negative cycle.
 * Time: O(V * E)   Space: O(V)
 */
public class Q28_BellmanFord {

    static int[] bellmanFord(int v, int[][] edges, int src) {
        int[] dist = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 1; i < v; i++) {
            for (int[] e : edges) {
                if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]] + e[2] < dist[e[1]]) {
                    dist[e[1]] = dist[e[0]] + e[2];         // relax edge
                }
            }
        }
        for (int[] e : edges) {
            if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]] + e[2] < dist[e[1]]) {
                return null;                                // negative cycle
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, -1}, {0, 2, 4}, {1, 2, 3}, {1, 3, 2}, {1, 4, 2}, {3, 2, 5}, {3, 1, 1}, {4, 3, -3}};
        System.out.println(Arrays.toString(bellmanFord(5, edges, 0))); // [0, -1, 2, -2, 1]
    }
}
