/*
 * Q28. Maximum Sum Increasing Subsequence
 * Companies: Amazon, Morgan Stanley, Microsoft
 *
 * Problem : Among all strictly increasing subsequences, find the maximum sum.
 * Example : [1, 101, 2, 3, 100, 4, 5]  ->  106   (1 + 2 + 3 + 100)
 *
 * Approach: Like LIS, but store sums. dp[i] = best sum of an increasing subsequence
 *           ending at i = arr[i] + max(dp[j]) for j < i with arr[j] < arr[i].
 * Time: O(n^2)   Space: O(n)
 */
public class Q28_MaxSumIncreasingSubsequence {

    static int maxSumIS(int[] arr) {
        int n = arr.length, best = 0;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = arr[i];                                       // subsequence of only arr[i]
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) dp[i] = Math.max(dp[i], dp[j] + arr[i]);
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSumIS(new int[]{1, 101, 2, 3, 100, 4, 5})); // 106
    }
}
