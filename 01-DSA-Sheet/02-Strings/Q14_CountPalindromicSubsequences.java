/*
 * Q14. Count Palindromic Subsequences
 * Companies: Myntra
 *
 * Problem : Count all palindromic subsequences (not necessarily distinct) in a string.
 * Example : "abcd" -> 4,   "aab" -> 4  ("a","a","b","aa")
 *
 * Approach: Dynamic Programming on intervals. dp[i][j] = count in s[i..j].
 *   if s[i] == s[j]:  dp[i][j] = dp[i+1][j] + dp[i][j-1] + 1
 *   else           :  dp[i][j] = dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]
 *   (inclusion-exclusion: the middle part was counted twice)
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q14_CountPalindromicSubsequences {

    static long countPS(String s) {
        int n = s.length();
        long[][] dp = new long[n][n];

        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;                                   // single char is a palindrome
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j] + dp[i][j - 1] + 1;
                } else {
                    dp[i][j] = dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1];
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(countPS("abcd")); // 4
        System.out.println(countPS("aab"));  // 4
    }
}
