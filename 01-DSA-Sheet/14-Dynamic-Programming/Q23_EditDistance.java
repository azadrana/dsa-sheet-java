/*
 * Q23. Edit Distance  (LeetCode 72)
 * Companies: Google, Goldman Sachs, Citrix
 *
 * Problem : Minimum insert / delete / replace operations to turn word1 into word2.
 * Example : "horse" -> "ros"  =  3
 *
 * Approach: dp[i][j] = edit distance between word1[0..i-1] and word2[0..j-1].
 *   chars equal -> dp[i-1][j-1]
 *   otherwise   -> 1 + min(dp[i-1][j]   (delete),
 *                          dp[i][j-1]   (insert),
 *                          dp[i-1][j-1] (replace))
 *   Base: dp[i][0] = i, dp[0][j] = j.
 * Time: O(n * m)   Space: O(n * m)
 */
public class Q23_EditDistance {

    static int minDistance(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;     // delete everything
        for (int j = 0; j <= m; j++) dp[0][j] = j;     // insert everything
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        System.out.println(minDistance("horse", "ros"));         // 3
        System.out.println(minDistance("intention", "execution")); // 5
    }
}
