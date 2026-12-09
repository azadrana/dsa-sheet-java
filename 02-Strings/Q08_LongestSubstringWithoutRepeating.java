import java.util.HashMap;

/*
 * Q8. Longest Substring Without Repeating Characters  (LeetCode 3)
 * Companies: Morgan Stanley, Amazon
 *
 * Problem : Length of the longest substring with all unique characters.
 * Example : "abcabcbb"  ->  3   ("abc")
 *
 * Approach: Sliding window + HashMap (char -> last index).
 *           When a repeated char is found inside the window, move 'start'
 *           just after its last position.
 * Time: O(n)   Space: O(k)
 */
public class Q08_LongestSubstringWithoutRepeating {

    static int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> lastIndex = new HashMap<>();
        int start = 0, maxLength = 0;

        for (int end = 0; end < s.length(); end++) {
            char ch = s.charAt(end);
            if (lastIndex.containsKey(ch) && lastIndex.get(ch) >= start) {
                start = lastIndex.get(ch) + 1;        // jump past the duplicate
            }
            lastIndex.put(ch, end);                   // update last seen position
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
    }
}
