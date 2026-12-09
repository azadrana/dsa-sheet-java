import java.util.Arrays;

/*
 * Q6. Minimum Cost for Acquiring all Coins with k Extra Coins Allowed with Every Coin
 *
 * Problem : Each coin has a price. When you buy one coin you may take up to k other coins
 *           for free. Find the minimum cost to get all coins.
 * Example : prices = [100, 20, 50, 10, 2, 5], k = 3  ->  7   (buy 2 and 5, take the rest free)
 *
 * Approach: Greedy: buy the cheapest coins and take the most expensive ones for free.
 *           Each purchase covers (k + 1) coins, so we must buy ceil(n / (k + 1)) coins.
 *           Sort and add the smallest that many prices.
 * Time: O(n log n)   Space: O(1)
 */
public class Q06_MinCostAcquireAllCoins {

    static int minCost(int[] prices, int k) {
        Arrays.sort(prices);
        int n = prices.length;
        int toBuy = (n + k) / (k + 1);          // ceil(n / (k + 1))
        int cost = 0;
        for (int i = 0; i < toBuy; i++) cost += prices[i];   // cheapest ones
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new int[]{100, 20, 50, 10, 2, 5}, 3)); // 7
        System.out.println(minCost(new int[]{1, 2, 5, 10, 20, 50}, 3));   // 3
    }
}
