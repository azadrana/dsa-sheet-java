/*
 * Q15. Smallest Window in a String Containing all the Characters of Another String
 * Companies: Microsoft, Amazon
 *
 * Problem : Smallest substring of s that contains every character of p (with counts).
 * Example : s = "timetopractice", p = "toc"  ->  "toprac"
 *
 * Approach: Sliding window with a count of needed characters.
 *   - Expand 'end' until all characters of p are covered.
 *   - Then shrink 'start' as long as the window stays valid, recording the smallest.
 * Time: O(n + m)   Space: O(1) (256 sized array)
 */
public class Q15_SmallestWindowContainingAllChars {

    static String smallestWindow(String s, String p) {
        int[] need = new int[256];
        for (char ch : p.toCharArray()) need[ch]++;   // how many of each char we need

        int required = p.length();     // chars still missing
        int start = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;

        for (int end = 0; end < s.length(); end++) {
            if (need[s.charAt(end)] > 0) required--;  // this char was useful
            need[s.charAt(end)]--;

            while (required == 0) {                    // window has everything
                if (end - start + 1 < bestLen) {
                    bestLen = end - start + 1;
                    bestStart = start;
                }
                need[s.charAt(start)]++;               // remove left char
                if (need[s.charAt(start)] > 0) required++; // it was needed -> window broken
                start++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "-1" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(smallestWindow("timetopractice", "toc")); // toprac
        System.out.println(smallestWindow("zoomlazapzo", "oza"));    // apzo
    }
}
