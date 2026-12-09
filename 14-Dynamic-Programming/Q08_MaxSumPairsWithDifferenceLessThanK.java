import java.util.Arrays;

/*
 * Q8. Pairs with Specific Difference (maximum sum of disjoint pairs with difference < K)
 * Companies: Ola
 *
 * Problem : Form disjoint pairs (a, b) with |a - b| < K. Maximize the sum of all paired numbers.
 * Example : [3, 5, 10, 15, 17, 12, 9], K = 4  ->  62   (3,5) (10,12) (15,17) = 8 + 22 + 32
 *
 * Approach: Sort. dp[i] = best sum using the first i+1 elements.
 *           dp[i] = dp[i-1]                         (don't pair arr[i])
 *                 or dp[i-2] + arr[i] + arr[i-1]    (pair arr[i] with arr[i-1] if diff < K)
 *           Pairing neighbours in sorted order is always optimal.
 * Time: O(n log n)   Space: O(n)
 */
public class Q08_MaxSumPairsWithDifferenceLessThanK {

    static int maxSumPairs(int[] arr, int k) {
        Arrays.sort(arr);
        int n = arr.length;
        int[] dp = new int[n];
        for (int i = 1; i < n; i++) {
            dp[i] = dp[i - 1];                                   // skip arr[i]
            if (arr[i] - arr[i - 1] < k) {
                int pairSum = arr[i] + arr[i - 1] + (i >= 2 ? dp[i - 2] : 0);
                dp[i] = Math.max(dp[i], pairSum);                // pair arr[i-1], arr[i]
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(maxSumPairs(new int[]{3, 5, 10, 15, 17, 12, 9}, 4)); // 62
    }
}
