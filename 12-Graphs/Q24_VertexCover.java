/*
 * Q24. Vertex Cover (minimum, small graphs)
 * Companies: Intuit
 *
 * Problem : Smallest set of vertices such that every edge has at least one endpoint in the set.
 * Example : n = 5, edges 0-1, 0-2, 1-3, 3-4, 2-3  ->  2   ({0, 3})
 *
 * Approach: The problem is NP-hard, so for small n (<= 20) try every subset with a bitmask
 *           and keep the smallest one that covers all edges.
 *           (For big graphs, a 2-approximation: repeatedly pick any uncovered edge and add
 *            BOTH endpoints.)
 * Time: O(2^n * E)   Space: O(1)
 */
public class Q24_VertexCover {

    static int minVertexCover(int n, int[][] edges) {
        int best = n;
        for (int mask = 0; mask < (1 << n); mask++) {
            int size = Integer.bitCount(mask);
            if (size >= best) continue;                     // can't improve
            boolean coversAll = true;
            for (int[] e : edges) {
                boolean covered = ((mask >> e[0]) & 1) == 1 || ((mask >> e[1]) & 1) == 1;
                if (!covered) { coversAll = false; break; }
            }
            if (coversAll) best = size;
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(minVertexCover(5, new int[][]{{0, 1}, {0, 2}, {1, 3}, {3, 4}, {2, 3}})); // 2
    }
}
