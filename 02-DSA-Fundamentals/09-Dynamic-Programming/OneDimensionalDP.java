/*
 * 1D DP classics: the state is one index (dp[i])
 *
 *  Climbing stairs : dp[i] = dp[i-1] + dp[i-2]                         (ways)
 *  House robber    : dp[i] = max(dp[i-1], dp[i-2] + money[i])          (skip or take)
 *  Coin change     : dp[a] = min(dp[a - coin] + 1) over coins          (min coins)
 *  LIS             : dp[i] = 1 + max(dp[j]) for j < i with a[j] < a[i]  (longest increasing subsequence)
 *
 * Recipe for every DP problem:
 *  1. STATE      : what does dp[i] mean? (write it in words!)
 *  2. TRANSITION : how do I get dp[i] from smaller states?
 *  3. BASE CASE  : the smallest states I know directly
 *  4. ANSWER     : which state holds the final answer?
 */
import java.util.Arrays;

public class OneDimensionalDP {

    // dp[i] = number of ways to reach step i taking 1 or 2 steps. O(n)
    static int climbStairs(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;                          // one way: [1]
        dp[2] = 2;                          // two ways: [1,1], [2]
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];  // last step was 1 or 2
        }
        return dp[n];
    }

    // dp[i] = max money robbing houses 0..i without robbing two neighbours. O(n)
    static int rob(int[] money) {
        if (money.length == 1) return money[0];
        int[] dp = new int[money.length];
        dp[0] = money[0];
        dp[1] = Math.max(money[0], money[1]);
        for (int i = 2; i < money.length; i++) {
            dp[i] = Math.max(dp[i - 1],              // skip house i
                             dp[i - 2] + money[i]);  // rob house i (so i-1 was skipped)
        }
        return dp[money.length - 1];
    }

    // dp[a] = fewest coins to make amount a (-1 if impossible). O(amount * coins)
    static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);          // "infinity" (more coins than ever needed)
        dp[0] = 0;                            // 0 coins make amount 0
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);   // use this coin last
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // dp[i] = length of the longest increasing subsequence ENDING at index i. O(n^2)
    // (An O(n log n) version with binary search exists, see the DP sheet.)
    static int longestIncreasingSubsequence(int[] numbers) {
        int[] dp = new int[numbers.length];
        Arrays.fill(dp, 1);                   // each element alone is length 1
        int best = 1;
        for (int i = 1; i < numbers.length; i++) {
            for (int j = 0; j < i; j++) {
                if (numbers[j] < numbers[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);   // extend the subsequence ending at j
                }
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(5));                                  // 8
        System.out.println(rob(new int[]{2, 7, 9, 3, 1}));                   // 12 (2 + 9 + 1)
        System.out.println(coinChange(new int[]{1, 2, 5}, 11));              // 3 (5 + 5 + 1)
        System.out.println(coinChange(new int[]{2}, 3));                     // -1
        System.out.println(longestIncreasingSubsequence(new int[]{10, 9, 2, 5, 3, 7, 101, 18})); // 4
    }
}
