/*
 * Q12. Longest Common Subsequence (LCS)  (LeetCode 1143)
 * Companies: Siemens, Amazon, Google
 *
 * Problem : Length of the longest subsequence present in both strings.
 * Example : "abcde", "ace"  ->  3   ("ace")
 *
 * Approach: dp[i][j] = LCS of a[0..i-1] and b[0..j-1].
 *   chars equal -> dp[i-1][j-1] + 1
 *   otherwise   -> max(dp[i-1][j], dp[i][j-1])  (drop one char from either string)
 * Time: O(n * m)   Space: O(n * m)
 */
public class Q12_LongestCommonSubsequence {

    static int lcs(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1] + 1;   // match
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);                       // skip one
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        System.out.println(lcs("abcde", "ace"));     // 3
        System.out.println(lcs("ABCDGH", "AEDFHR")); // 3
    }
}
