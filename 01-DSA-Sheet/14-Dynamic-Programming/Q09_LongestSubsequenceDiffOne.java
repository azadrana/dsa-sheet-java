/*
 * Q9. Longest Subsequence such that Difference between Adjacents is One
 * Companies: Amazon
 *
 * Problem : Longest subsequence where neighbouring elements differ by exactly 1.
 * Example : [10, 9, 4, 5, 4, 8, 6]  ->  3   (10 9 8 or 4 5 4 or 4 5 6)
 *
 * Approach: LIS-style DP. dp[i] = longest valid subsequence ending at i
 *           = 1 + max(dp[j]) over j < i with |arr[i] - arr[j]| == 1.
 * Time: O(n^2)   Space: O(n)
 */
public class Q09_LongestSubsequenceDiffOne {

    static int longest(int[] arr) {
        int n = arr.length, best = 1;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;                                         // just arr[i]
            for (int j = 0; j < i; j++) {
                if (Math.abs(arr[i] - arr[j]) == 1) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longest(new int[]{10, 9, 4, 5, 4, 8, 6})); // 3
        System.out.println(longest(new int[]{1, 2, 3, 2, 3, 7, 2, 1})); // 7
    }
}
