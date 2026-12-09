/*
 * Q20. 0/1 Knapsack Problem
 * Companies: Amazon, Directi, Flipkart, GreyOrange, Microsoft, Morgan Stanley, Oracle, Payu, Snapdeal, Visa
 *
 * Problem : Each item can be taken at most ONCE. Maximize value within capacity W.
 * Example : values = [60, 100, 120], weights = [10, 20, 30], W = 50  ->  220
 *
 * Approach: dp[w] = best value with capacity w using items seen so far.
 *           For each item, loop w from W DOWN to weight (so each item is used once):
 *           dp[w] = max(dp[w], dp[w - weight] + value)
 * Time: O(n * W)   Space: O(W)
 */
public class Q20_ZeroOneKnapsack {

    static int knapsack(int W, int[] values, int[] weights) {
        int[] dp = new int[W + 1];
        for (int i = 0; i < values.length; i++) {
            for (int w = W; w >= weights[i]; w--) {          // backwards = item used once
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[W];
    }

    public static void main(String[] args) {
        System.out.println(knapsack(50, new int[]{60, 100, 120}, new int[]{10, 20, 30})); // 220
    }
}
