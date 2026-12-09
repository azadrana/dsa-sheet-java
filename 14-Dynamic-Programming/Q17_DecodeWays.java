/*
 * Q17. Decode Ways  (LeetCode 91)
 * Companies: Adobe, Uber
 *
 * Problem : 'A' = 1 ... 'Z' = 26. Count ways to decode a digit string.
 * Example : "12" -> 2 ("AB", "L"),   "226" -> 3,   "06" -> 0
 *
 * Approach: dp[i] = ways to decode the first i characters.
 *   single digit s[i-1] != '0'       -> dp[i] += dp[i-1]
 *   two digits s[i-2..i-1] in 10..26 -> dp[i] += dp[i-2]
 * Time: O(n)   Space: O(n)
 */
public class Q17_DecodeWays {

    static int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;                                         // empty string
        for (int i = 1; i <= n; i++) {
            if (s.charAt(i - 1) != '0') dp[i] += dp[i - 1];                  // one digit
            if (i >= 2) {
                int twoDigit = Integer.parseInt(s.substring(i - 2, i));
                if (twoDigit >= 10 && twoDigit <= 26) dp[i] += dp[i - 2];    // two digits
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(numDecodings("12"));  // 2
        System.out.println(numDecodings("226")); // 3
        System.out.println(numDecodings("06"));  // 0
    }
}
