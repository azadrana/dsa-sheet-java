/*
 * Q5. Longest Common Prefix  (LeetCode 14)
 * Companies: Adobe, Grofers, Dunzo
 *
 * Problem : Find the longest prefix shared by all strings.
 * Example : ["flower", "flow", "flight"]  ->  "fl"
 *
 * Approach: Take the first word as the prefix. Keep cutting its last character
 *           until every other word starts with it.
 * Time: O(total characters)   Space: O(1)
 */
public class Q05_LongestCommonPrefix {

    static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];                       // start with the first word

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {      // shrink until it matches
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";       // nothing in common
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"})); // fl
    }
}
