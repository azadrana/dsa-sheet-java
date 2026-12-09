/*
 * Q16. Wildcard String Matching  (LeetCode 44)
 * Companies: Microsoft, Amazon, Ola
 *
 * Problem : '?' matches any one character, '*' matches any sequence (even empty).
 *           Check if pattern matches the whole text.
 * Example : text = "baaabab", pattern = "ba*a?"  ->  true
 *
 * Approach: DP. dp[i][j] = does text[0..i-1] match pattern[0..j-1]?
 *   - pattern char is '*'          : dp[i][j] = dp[i][j-1] (* = empty) || dp[i-1][j] (* eats one char)
 *   - pattern char is '?' or same  : dp[i][j] = dp[i-1][j-1]
 * Time: O(n * m)   Space: O(n * m)
 */
public class Q16_WildcardMatching {

    static boolean isMatch(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;                                   // empty matches empty

        for (int j = 1; j <= m; j++) {                     // empty text vs pattern of only '*'
            if (pattern.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 1];
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char p = pattern.charAt(j - 1);
                if (p == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (p == '?' || p == text.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        System.out.println(isMatch("baaabab", "ba*a?")); // true
        System.out.println(isMatch("baaabab", "a*ab"));  // false
    }
}
