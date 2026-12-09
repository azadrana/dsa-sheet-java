/*
 * Q51. Maximum Profit by Buying and Selling a Share at most Twice  (LeetCode 123)
 * Companies: Accolite, Amazon, Microsoft
 *
 * Problem : At most two transactions (buy before sell, no overlapping). Max profit.
 * Example : [2, 30, 15, 10, 8, 25, 80]  ->  100   (2->30, 8->80)
 *
 * Approach: Four running states:
 *   buy1  = best balance after first buy     = max(buy1, -price)
 *   sell1 = best after first sell            = max(sell1, buy1 + price)
 *   buy2  = best after second buy            = max(buy2, sell1 - price)
 *   sell2 = best after second sell           = max(sell2, buy2 + price)
 * Time: O(n)   Space: O(1)
 */
public class Q51_MaxProfitAtMostTwoTransactions {

    static int maxProfit(int[] prices) {
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);           // buy first share
            sell1 = Math.max(sell1, buy1 + price);   // sell first share
            buy2 = Math.max(buy2, sell1 - price);    // buy second using first profit
            sell2 = Math.max(sell2, buy2 + price);   // sell second share
        }
        return sell2;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{2, 30, 15, 10, 8, 25, 80})); // 100
        System.out.println(maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));    // 6
    }
}
