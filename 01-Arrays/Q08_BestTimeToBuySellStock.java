/*
 * Q8. Best Time to Buy and Sell Stock  (LeetCode 121)
 * Companies: Amazon, D-E-Shaw, Flipkart, Goldman Sachs, Microsoft, Oracle, Paytm, Walmart, Google ...
 *
 * Problem : prices[i] is the price on day i. Buy once and sell once later. Find max profit.
 * Example : [7, 1, 5, 3, 6, 4]  ->  5   (buy at 1, sell at 6)
 *
 * Approach: Track the minimum price seen so far. On each day, profit if we sell today
 *           = price - minPrice. Keep the maximum profit.
 * Time: O(n)   Space: O(1)
 */
public class Q08_BestTimeToBuySellStock {

    static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;   // cheapest price seen till now
        int maxProfit = 0;                  // best profit till now

        for (int price : prices) {
            minPrice = Math.min(minPrice, price);              // best day to buy so far
            maxProfit = Math.max(maxProfit, price - minPrice); // sell today?
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
    }
}
