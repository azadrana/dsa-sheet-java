/*
 * Q23. Check for Palindrome (can the characters form a palindrome?) - hashing
 * Companies: Amazon, Cisco, D-E-Shaw, Facebook, FactSet, Morgan Stanley, Paytm, Zoho
 *
 * Problem : (Hashing version) Check if any permutation of the string is a palindrome.
 *           The two-pointer "is this string a palindrome" version is in Strings/Q01.
 * Example : "geeksogeeks" -> true ("geeksoskeeg"),  "geeksforgeeks" -> false
 *
 * Approach: Count every character (hash/count array). A palindrome can have at most ONE
 *           character with an odd count (the middle one).
 * Time: O(n)   Space: O(256)
 */
public class Q23_PalindromePermutationCheck {

    static boolean canFormPalindrome(String s) {
        int[] count = new int[256];
        for (char ch : s.toCharArray()) count[ch]++;
        int oddCount = 0;
        for (int c : count) {
            if (c % 2 == 1) oddCount++;          // characters that can't be paired
            if (oddCount > 1) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(canFormPalindrome("geeksogeeks"));   // true
        System.out.println(canFormPalindrome("geeksforgeeks")); // false
    }
}
