import java.util.Arrays;

/*
 * Q34. Travelling Salesman Problem   [IMPORTANT]
 * Companies: Google, Microsoft, Opera
 *
 * Problem : Start at city 0, visit every city exactly once, return to 0, minimum total cost.
 * Example : cost matrix in main()  ->  80   (0 -> 1 -> 3 -> 2 -> 0)
 *
 * Approach: DP with bitmask (Held-Karp).
 *   dp[mask][i] = minimum cost to start at 0, visit exactly the cities in 'mask',
 *                 and currently be at city i.
 *   Transition: go from i to an unvisited city j.
 *   Answer = min over i of dp[all][i] + cost[i][0].
 * Time: O(2^n * n^2)   Space: O(2^n * n)
 */
public class Q34_TravellingSalesman {

    static int tsp(int[][] cost) {
        int n = cost.length, full = (1 << n) - 1;
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE / 2);
        dp[1][0] = 0;                                       // only city 0 visited, standing at 0

        for (int mask = 1; mask <= full; mask++) {
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 || dp[mask][i] >= Integer.MAX_VALUE / 2) continue;
                for (int j = 0; j < n; j++) {
                    if ((mask & (1 << j)) != 0) continue;   // already visited
                    int nextMask = mask | (1 << j);
                    dp[nextMask][j] = Math.min(dp[nextMask][j], dp[mask][i] + cost[i][j]);
                }
            }
        }
        int best = Integer.MAX_VALUE;
        for (int i = 1; i < n; i++) best = Math.min(best, dp[full][i] + cost[i][0]);   // return home
        return best;
    }

    public static void main(String[] args) {
        int[][] cost = {{0, 10, 15, 20}, {10, 0, 35, 25}, {15, 35, 0, 30}, {20, 25, 30, 0}};
        System.out.println(tsp(cost)); // 80
    }
}
