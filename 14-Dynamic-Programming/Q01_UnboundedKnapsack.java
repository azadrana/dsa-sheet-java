/*
 * Q1. Knapsack with Duplicate Items (Unbounded Knapsack)
 * Companies: Amazon
 *
 * Problem : Each item can be taken any number of times. Maximize value within capacity W.
 * Example : W = 8, values = [1, 4, 5, 7], weights = [1, 3, 4, 5]  ->  11  (take weights 3 and 5 -> values 4 + 7)
 *
 * Approach: dp[w] = best value with capacity w.
 *           dp[w] = max over items (dp[w - weight] + value). Since an item can repeat,
 *           we read dp of the SAME array (loop capacity forward).
 * Time: O(n * W)   Space: O(W)
 */
public class Q01_UnboundedKnapsack {

    static int knapsack(int W, int[] values, int[] weights) {
        int[] dp = new int[W + 1];
        for (int w = 1; w <= W; w++) {
            for (int i = 0; i < values.length; i++) {
                if (weights[i] <= w) dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[W];
    }

    public static void main(String[] args) {
        System.out.println(knapsack(8, new int[]{1, 4, 5, 7}, new int[]{1, 3, 4, 5})); // 11
    }
}
