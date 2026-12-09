/*
 * Q12. Palindromic Substrings  (LeetCode 647)
 * Companies: Microsoft
 *
 * Problem : Count how many substrings are palindromes.
 * Example : "aaa"  ->  6   ("a","a","a","aa","aa","aaa")
 *
 * Approach: Expand Around Center. Each successful expansion is one palindrome.
 * Time: O(n^2)   Space: O(1)
 */
public class Q12_PalindromicSubstrings {

    static int countSubstrings(String s) {
        int count = 0;
        for (int center = 0; center < s.length(); center++) {
            count += expand(s, center, center);       // odd length palindromes
            count += expand(s, center, center + 1);   // even length palindromes
        }
        return count;
    }

    // counts palindromes found while expanding from this center
    static int expand(String s, int left, int right) {
        int found = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            found++;
            left--;
            right++;
        }
        return found;
    }

    public static void main(String[] args) {
        System.out.println(countSubstrings("abc")); // 3
        System.out.println(countSubstrings("aaa")); // 6
    }
}
