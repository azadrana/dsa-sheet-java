import java.util.Arrays;

/*
 * Q32. Max Length Chain (DP version)
 * Companies: Amazon, Microsoft
 *
 * Problem : Pairs (a, b) with a < b. (c, d) can follow (a, b) if b < c. Longest chain.
 * Example : [(5,24), (39,60), (15,28), (27,40), (50,90)]  ->  3
 *
 * Approach: LIS-style DP after sorting by the first value.
 *           dp[i] = 1 + max(dp[j]) for j < i with pairs[j][1] < pairs[i][0].
 *           (The greedy O(n log n) solution is in Greedy/Q11 — interviewers like both.)
 * Time: O(n^2)   Space: O(n)
 */
public class Q32_MaxLengthChainDP {

    static int maxChainLen(int[][] pairs) {
        Arrays.sort(pairs, (x, y) -> x[0] - y[0]);
        int n = pairs.length, best = 0;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (pairs[j][1] < pairs[i][0]) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxChainLen(new int[][]{{5, 24}, {39, 60}, {15, 28}, {27, 40}, {50, 90}})); // 3
    }
}
