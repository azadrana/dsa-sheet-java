/*
 * Q29. Count all Subsequences having Product less than K
 * Companies: Goldman Sachs
 *
 * Problem : Count non-empty subsequences whose product is < K (positive integers).
 * Example : [1, 2, 3, 4], K = 10  ->  11
 *
 * Approach: dp[p][i] = number of subsequences using the first i elements with product <= p.
 *   dp[p][i] = dp[p][i-1]                         (skip arr[i-1])
 *            + dp[p / arr[i-1]][i-1] + 1           (take arr[i-1] alone or with others)
 *   Answer = dp[K - 1][n].
 * Time: O(K * n)   Space: O(K * n)
 */
public class Q29_CountSubsequencesProductLessThanK {

    static int countSubsequences(int[] arr, int k) {
        int n = arr.length;
        int[][] dp = new int[k][n + 1];
        for (int p = 1; p < k; p++) {
            for (int i = 1; i <= n; i++) {
                dp[p][i] = dp[p][i - 1];                                   // skip
                if (arr[i - 1] <= p) dp[p][i] += dp[p / arr[i - 1]][i - 1] + 1;   // take
            }
        }
        return dp[k - 1][n];
    }

    public static void main(String[] args) {
        System.out.println(countSubsequences(new int[]{1, 2, 3, 4}, 10)); // 11
        System.out.println(countSubsequences(new int[]{4, 8, 7, 2}, 50)); // 9
    }
}
