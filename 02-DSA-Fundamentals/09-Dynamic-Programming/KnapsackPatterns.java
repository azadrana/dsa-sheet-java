/*
 * Knapsack Family (the most important DP pattern group)
 *
 * 0/1 knapsack : each item used AT MOST ONCE.  Max value within capacity W.
 *     dp[w] over items; loop w from HIGH to LOW so an item isn't reused.
 * Unbounded    : each item unlimited times (coin change ways, rod cutting).
 *     loop w from LOW to HIGH, so the same item can be added again.
 * Subset sum   : can some subset make sum S?  (0/1 knapsack with booleans)
 *
 * Time O(n * W), Space O(W) with the 1D array trick.
 */
public class KnapsackPatterns {

    // 0/1 Knapsack: weights, values, capacity -> max total value
    static int knapsack01(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];             // dp[w] = best value with capacity w
        for (int item = 0; item < weights.length; item++) {
            for (int w = capacity; w >= weights[item]; w--) {      // high -> low: item used once
                dp[w] = Math.max(dp[w],                            // skip item
                                 dp[w - weights[item]] + values[item]); // take item
            }
        }
        return dp[capacity];
    }

    // Subset sum: is there a subset with this exact sum?
    static boolean subsetSum(int[] numbers, int target) {
        boolean[] dp = new boolean[target + 1];       // dp[s] = can we make sum s?
        dp[0] = true;                                 // empty subset makes 0
        for (int number : numbers) {
            for (int s = target; s >= number; s--) {  // high -> low (0/1)
                dp[s] = dp[s] || dp[s - number];
            }
        }
        return dp[target];
    }

    // Unbounded: number of ways to make `amount` with unlimited coins (order doesn't matter)
    static int coinChangeWays(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;                                    // one way to make 0: pick nothing
        for (int coin : coins) {                      // coins outer loop -> combinations, not permutations
            for (int a = coin; a <= amount; a++) {    // low -> high: coin can be reused
                dp[a] += dp[a - coin];
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(knapsack01(new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}, 7)); // 9 (weights 3+4)
        System.out.println(subsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9));    // true (4 + 5)
        System.out.println(subsetSum(new int[]{3, 34, 4, 12, 5, 2}, 30));   // false
        System.out.println(coinChangeWays(new int[]{1, 2, 5}, 5));          // 4
    }
}
