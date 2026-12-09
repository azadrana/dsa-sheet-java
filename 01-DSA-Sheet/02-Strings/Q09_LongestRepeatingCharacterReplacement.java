/*
 * Q9. Longest Repeating Character Replacement  (LeetCode 424)
 * Companies: Amazon, Google
 *
 * Problem : You can replace at most k characters. Find the longest substring that
 *           can be made of one repeating letter.
 * Example : s = "AABABBA", k = 1  ->  4
 *
 * Approach: Sliding window. A window is valid if
 *              (window length - count of most frequent letter) <= k
 *           (those other letters are the ones we replace). Shrink when invalid.
 * Time: O(n)   Space: O(1)
 */
public class Q09_LongestRepeatingCharacterReplacement {

    static int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int start = 0, maxFreq = 0, best = 0;

        for (int end = 0; end < s.length(); end++) {
            count[s.charAt(end) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(end) - 'A']); // most common letter in window

            while ((end - start + 1) - maxFreq > k) {   // too many replacements needed
                count[s.charAt(start) - 'A']--;
                start++;                                // shrink from the left
            }
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(characterReplacement("AABABBA", 1)); // 4
        System.out.println(characterReplacement("ABAB", 2));    // 4
    }
}
