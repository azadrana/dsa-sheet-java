/*
 * Q37. Longest Common Substring
 * Companies: Webarch Club
 *
 * Problem : Length of the longest CONTIGUOUS substring common to both strings.
 * Example : "ABCDGH", "ACDGHR"  ->  4   ("CDGH")
 *
 * Approach: dp[i][j] = length of the common substring ENDING at a[i-1] and b[j-1].
 *           Equal chars -> dp[i-1][j-1] + 1, otherwise 0 (substring breaks). Track the max.
 * Time: O(n * m)   Space: O(n * m)
 */
public class Q37_LongestCommonSubstring {

    static int longestCommonSubstr(String a, String b) {
        int n = a.length(), m = b.length(), best = 0;
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;        // extend the diagonal run
                    best = Math.max(best, dp[i][j]);
                }                                            // else stays 0
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubstr("ABCDGH", "ACDGHR")); // 4
        System.out.println(longestCommonSubstr("ABC", "ACB"));       // 1
    }
}
