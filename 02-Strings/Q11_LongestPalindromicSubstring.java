/*
 * Q11. Longest Palindromic Substring  (LeetCode 5)
 * Companies: Microsoft, Google, Samsung, Visa
 *
 * Problem : Return the longest substring which is a palindrome.
 * Example : "babad"  ->  "bab"  (or "aba")
 *
 * Approach: Expand Around Center. Every palindrome has a center: one char (odd length)
 *           or between two chars (even length). Expand from each center while both
 *           sides match.
 * Time: O(n^2)   Space: O(1)
 */
public class Q11_LongestPalindromicSubstring {

    static String longestPalindrome(String s) {
        int bestStart = 0, bestLength = 0;

        for (int center = 0; center < s.length(); center++) {
            int oddLen = expand(s, center, center);       // like "aba"
            int evenLen = expand(s, center, center + 1);  // like "abba"
            int len = Math.max(oddLen, evenLen);
            if (len > bestLength) {
                bestLength = len;
                bestStart = center - (len - 1) / 2;       // start index of this palindrome
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    // expands while characters on both sides match, returns palindrome length
    static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad")); // bab
        System.out.println(longestPalindrome("cbbd"));  // bb
    }
}
