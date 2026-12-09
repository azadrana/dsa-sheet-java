/*
 * Q41. Longest Palindromic Substring (DP table version)
 * Companies: Amazon, Microsoft, Samsung, Visa
 *
 * Problem : Longest substring that is a palindrome.
 *           (Expand-around-center O(1)-space version is in Strings/Q11.)
 * Example : "forgeeksskeegfor"  ->  "geeksskeeg"
 *
 * Approach: isPal[i][j] = true if s[i..j] is a palindrome:
 *           s[i] == s[j] AND (length <= 3 OR isPal[i+1][j-1]).
 *           Fill by increasing i from the end so isPal[i+1][...] is ready.
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q41_LongestPalindromicSubstringDP {

    static String longestPalindrome(String s) {
        int n = s.length(), start = 0, maxLen = 1;
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i < 3 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                    if (j - i + 1 > maxLen) {          // longer palindrome found
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("forgeeksskeegfor")); // geeksskeeg
    }
}
