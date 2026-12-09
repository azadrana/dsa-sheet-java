import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q21. Boyer Moore Algorithm for Pattern Searching (Bad Character Heuristic)
 * Companies: Amdocs
 *
 * Problem : Find all occurrences of pattern in text.
 * Example : text = "ABAAABCD", pattern = "ABC"  ->  [4]
 *
 * Approach: Compare the pattern from RIGHT to LEFT.
 *   On mismatch with text char c, shift the pattern so that the last occurrence of c
 *   in the pattern lines up with it (or skip past c if it is not in the pattern).
 *   badChar[c] = last index of c in the pattern.
 * Time: O(n / m) best, O(n * m) worst   Space: O(256)
 */
public class Q21_BoyerMoore {

    static List<Integer> search(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        int[] badChar = new int[256];
        Arrays.fill(badChar, -1);
        for (int i = 0; i < m; i++) badChar[pattern.charAt(i)] = i;  // last position of each char

        List<Integer> result = new ArrayList<>();
        int shift = 0;                                  // where the pattern starts in text
        while (shift <= n - m) {
            int j = m - 1;
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) j--; // match from right

            if (j < 0) {                                // full match
                result.add(shift);
                shift += (shift + m < n) ? m - badChar[text.charAt(shift + m)] : 1;
            } else {                                    // mismatch at j
                shift += Math.max(1, j - badChar[text.charAt(shift + j)]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(search("ABAAABCD", "ABC"));   // [4]
        System.out.println(search("AABAACAADAABAABA", "AABA")); // [0, 9, 12]
    }
}
