/*
 * Q2. Valid Anagram  (LeetCode 242)
 * Companies: Nagarro, Media.net, Directi, Google, Adobe, Flipkart
 *
 * Problem : Check if t is an anagram of s (same letters, same counts).
 * Example : s = "anagram", t = "nagaram"  ->  true
 *
 * Approach: Count array of 26 letters. Add for s, subtract for t.
 *           If every count is 0 at the end, they are anagrams.
 * Time: O(n)   Space: O(1)  (fixed 26 size)
 */
public class Q02_ValidAnagram {

    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;  // different lengths can't match
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;   // letter from s
            count[t.charAt(i) - 'a']--;   // letter from t
        }
        for (int c : count) {
            if (c != 0) return false;     // some letter count differs
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram")); // true
        System.out.println(isAnagram("rat", "car"));         // false
    }
}
