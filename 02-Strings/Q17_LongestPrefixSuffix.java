/*
 * Q17. Longest Prefix Suffix (LPS array of KMP)
 * Companies: Flipkart, Swiggy
 *
 * Problem : Length of the longest proper prefix which is also a suffix.
 * Example : "abab" -> 2 ("ab"),   "aabcdaabc" -> 4 ("aabc")
 *
 * Approach: Build the KMP 'lps' array.
 *   len = length of current matching prefix.
 *   - match     -> len++, lps[i] = len
 *   - mismatch  -> fall back to lps[len-1] (try a shorter prefix), or 0
 *   Answer is lps[n-1].
 * Time: O(n)   Space: O(n)
 */
public class Q17_LongestPrefixSuffix {

    static int longestPrefixSuffix(String s) {
        int n = s.length();
        int[] lps = new int[n];
        int len = 0;      // length of previous longest prefix-suffix
        int i = 1;

        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;          // extend the match
                i++;
            } else if (len > 0) {
                len = lps[len - 1];    // try a shorter prefix (don't move i)
            } else {
                lps[i] = 0;            // no prefix matches
                i++;
            }
        }
        return n == 0 ? 0 : lps[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(longestPrefixSuffix("abab"));      // 2
        System.out.println(longestPrefixSuffix("aabcdaabc")); // 4
    }
}
