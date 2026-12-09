/*
 * Q1. Valid Palindrome  (LeetCode 125)
 * Companies: Amazon, Cisco, D-E-Shaw, Facebook, FactSet, Morgan Stanley, Paytm, Zoho
 *
 * Problem : Ignoring non-alphanumeric characters and case, check if string is a palindrome.
 * Example : "A man, a plan, a canal: Panama"  ->  true
 *
 * Approach: Two pointers from both ends. Skip characters that are not letters/digits,
 *           compare the rest in lowercase.
 * Time: O(n)   Space: O(1)
 */
public class Q01_ValidPalindrome {

    static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;   // skip junk
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--; // skip junk

            char a = Character.toLowerCase(s.charAt(left));
            char b = Character.toLowerCase(s.charAt(right));
            if (a != b) return false;          // mismatch -> not a palindrome
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindrome("race a car"));                     // false
    }
}
