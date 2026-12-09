/*
 * Q42. Longest Alternating Subsequence (Wiggle Subsequence)  (LeetCode 376)
 * Companies: Ola
 *
 * Problem : Longest subsequence where differences alternate between positive and negative.
 * Example : [1, 5, 4]  ->  3;    [1, 17, 5, 10, 13, 15, 10, 5, 16, 8]  ->  7
 *
 * Approach: Two counters:
 *   up   = longest alternating subsequence ending with a rise
 *   down = longest alternating subsequence ending with a fall
 *   arr[i] > arr[i-1] -> up = down + 1;  arr[i] < arr[i-1] -> down = up + 1.
 * Time: O(n)   Space: O(1)
 */
public class Q42_LongestAlternatingSubsequence {

    static int alternatingMaxLength(int[] arr) {
        int up = 1, down = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) up = down + 1;        // rise after a fall
            else if (arr[i] < arr[i - 1]) down = up + 1;   // fall after a rise
        }
        return Math.max(up, down);
    }

    public static void main(String[] args) {
        System.out.println(alternatingMaxLength(new int[]{1, 5, 4}));                           // 3
        System.out.println(alternatingMaxLength(new int[]{1, 17, 5, 10, 13, 15, 10, 5, 16, 8})); // 7
    }
}
