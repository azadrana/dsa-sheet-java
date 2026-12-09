/*
 * Q46. Optimal Strategy for a Game
 * Companies: Google, IBM
 *
 * Problem : Coins in a row (even count). Two players alternately take from either end,
 *           BOTH play optimally. Maximum amount the first player can collect.
 * Example : [5, 3, 7, 10]  ->  15   (10 + 5);   [8, 15, 3, 7]  ->  22
 *
 * Approach: dp[i][j] = max amount the current player gets from coins i..j.
 *   Take coins[i]: opponent then leaves us min(dp[i+2][j], dp[i+1][j-1])
 *   Take coins[j]: opponent then leaves us min(dp[i+1][j-1], dp[i][j-2])
 *   (opponent plays optimally, so we get the MINIMUM of what remains)
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q46_OptimalStrategyGame {

    static int maxValue(int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][n];
        for (int gap = 0; gap < n; gap++) {
            for (int i = 0, j = gap; j < n; i++, j++) {
                int a = (i + 2 <= j) ? dp[i + 2][j] : 0;
                int b = (i + 1 <= j - 1) ? dp[i + 1][j - 1] : 0;
                int c = (i <= j - 2) ? dp[i][j - 2] : 0;
                int takeLeft = coins[i] + Math.min(a, b);
                int takeRight = coins[j] + Math.min(b, c);
                dp[i][j] = Math.max(takeLeft, takeRight);
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(maxValue(new int[]{5, 3, 7, 10})); // 15
        System.out.println(maxValue(new int[]{8, 15, 3, 7})); // 22
    }
}
