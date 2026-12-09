/*
 * Q14. Combination Sum IV  (LeetCode 377)
 * Companies: Adobe, Amazon, Microsoft
 *
 * Problem : Number of ORDERED sequences of nums (repetition allowed) that sum to target.
 * Example : nums = [1, 2, 3], target = 4  ->  7
 *
 * Approach: dp[t] = number of sequences summing to t.
 *           dp[t] = sum of dp[t - num] for every num (last number of the sequence is num).
 *           Target in the OUTER loop => different orders are counted separately.
 * Time: O(target * n)   Space: O(target)
 */
public class Q14_CombinationSumIV {

    static int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;                                  // empty sequence
        for (int t = 1; t <= target; t++) {
            for (int num : nums) {
                if (num <= t) dp[t] += dp[t - num];
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(combinationSum4(new int[]{1, 2, 3}, 4)); // 7
    }
}
