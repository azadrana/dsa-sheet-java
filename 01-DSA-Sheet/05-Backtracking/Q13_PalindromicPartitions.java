import java.util.ArrayList;
import java.util.List;

/*
 * Q13. Print all Palindromic Partitions of a String  (LeetCode 131)
 * Companies: Facebook, Amazon, Microsoft
 *
 * Problem : Split the string so that every part is a palindrome. Print all ways.
 * Example : "nitin"  ->  [n i t i n], [n iti n], [nitin]
 *
 * Approach: Backtracking. Take every palindromic prefix as the next part,
 *           then partition the remaining string.
 * Time: O(n * 2^n)   Space: O(n)
 */
public class Q13_PalindromicPartitions {

    static void partition(String s, int start, List<String> current, List<List<String>> result) {
        if (start == s.length()) {                         // reached the end
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                current.add(s.substring(start, end + 1));  // choose this part
                partition(s, end + 1, current, result);    // partition the rest
                current.remove(current.size() - 1);        // undo
            }
        }
    }

    static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        List<List<String>> result = new ArrayList<>();
        partition("nitin", 0, new ArrayList<>(), result);
        System.out.println(result); // [[n, i, t, i, n], [n, iti, n], [nitin]]
    }
}
