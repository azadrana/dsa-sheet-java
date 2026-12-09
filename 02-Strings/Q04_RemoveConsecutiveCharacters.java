/*
 * Q4. Remove Consecutive Characters
 * Companies: Samsung, Adobe
 *
 * Problem : Remove consecutive duplicate characters (keep one of each group).
 * Example : "aabaa"  ->  "aba"
 *
 * Approach: Build a new string. Add a character only if it differs from the last added one.
 * Time: O(n)   Space: O(n)
 */
public class Q04_RemoveConsecutiveCharacters {

    static String removeConsecutive(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            // add if it is the first char OR different from the previous char
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeConsecutive("aabaa"));    // aba
        System.out.println(removeConsecutive("aabbccdd")); // abcd
    }
}
