import java.util.HashMap;

/*
 * Q20. Minimum Window Substring  (LeetCode 76)
 * Companies: Amazon, Google, MakeMyTrip, Microsoft, Media.net, Atlassian, Flipkart
 *
 * Problem : Smallest substring of s containing all characters of t (with duplicates).
 * Example : s = "ADOBECODEBANC", t = "ABC"  ->  "BANC"
 *
 * Approach: Sliding window with two HashMaps.
 *   'formed' = how many distinct chars currently satisfy their required count.
 *   Expand right; when formed == required, shrink from left while recording the answer.
 * Time: O(n + m)   Space: O(k)
 */
public class Q20_MinimumWindowSubstring {

    static String minWindow(String s, String t) {
        HashMap<Character, Integer> need = new HashMap<>();
        for (char ch : t.toCharArray()) need.put(ch, need.getOrDefault(ch, 0) + 1);

        HashMap<Character, Integer> window = new HashMap<>();
        int required = need.size(), formed = 0;
        int left = 0, bestLeft = 0, bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            window.put(ch, window.getOrDefault(ch, 0) + 1);
            if (need.containsKey(ch) && window.get(ch).intValue() == need.get(ch).intValue()) {
                formed++;                                   // this char is now fully covered
            }

            while (formed == required) {                    // valid window -> try to shrink
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestLeft = left;
                }
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    formed--;                               // window no longer valid
                }
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC")); // BANC
    }
}
