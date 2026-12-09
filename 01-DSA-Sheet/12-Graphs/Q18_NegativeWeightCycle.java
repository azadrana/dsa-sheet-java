/*
 * Q18. Detect a Negative Weighted Cycle
 * Companies: Amazon
 *
 * Problem : Does a directed weighted graph contain a cycle whose total weight is negative?
 * Example : edges (0,1,-1) (1,2,-2) (2,0,-3)  ->  true
 *
 * Approach: Bellman-Ford. Relax all edges V - 1 times (enough for all shortest paths).
 *           If any edge can STILL be relaxed, a negative cycle exists.
 *           Start with all distances 0 so cycles anywhere are detected.
 * Time: O(V * E)   Space: O(V)
 */
public class Q18_NegativeWeightCycle {

    static boolean hasNegativeCycle(int v, int[][] edges) {
        long[] dist = new long[v];                       // all 0 = virtual source to every vertex
        for (int i = 0; i < v - 1; i++) {
            for (int[] e : edges) {
                if (dist[e[0]] + e[2] < dist[e[1]]) dist[e[1]] = dist[e[0]] + e[2];
            }
        }
        for (int[] e : edges) {
            if (dist[e[0]] + e[2] < dist[e[1]]) return true;   // still improving -> negative cycle
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasNegativeCycle(3, new int[][]{{0, 1, -1}, {1, 2, -2}, {2, 0, -3}})); // true
        System.out.println(hasNegativeCycle(3, new int[][]{{0, 1, 1}, {1, 2, 2}, {2, 0, 3}}));    // false
    }
}
