/*
 * Q39. Longest Palindromic Subsequence  (LeetCode 516)
 * Companies: Amazon, Google
 *
 * Problem : Length of the longest subsequence that is a palindrome.
 * Example : "bbbab"  ->  4   ("bbbb")
 *
 * Approach: dp[i][j] = LPS length inside s[i..j].
 *   s[i] == s[j] -> dp[i+1][j-1] + 2
 *   otherwise    -> max(dp[i+1][j], dp[i][j-1])
 *   (Equivalently: LCS of s and reverse(s).)
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q39_LongestPalindromicSubsequence {

    static int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;                                     // single character
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) dp[i][j] = dp[i + 1][j - 1] + 2;   // wrap both ends
                else dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(longestPalindromeSubseq("bbbab"));     // 4
        System.out.println(longestPalindromeSubseq("bbabcbcab")); // 7
    }
}
