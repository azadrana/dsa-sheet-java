import java.util.Arrays;

/*
 * Q10. Coin Change  (LeetCode 322 + 518)
 * Companies: Microsoft, Samsung, Barclays, Apple, Adobe
 *
 * Problem : (a) Minimum number of coins to make 'amount' (-1 if impossible).
 *           (b) Number of combinations that make 'amount'.
 * Example : coins = [1, 2, 5], amount = 11  ->  min = 3 (5+5+1), ways = 11
 *
 * Approach:
 *   (a) minCoins[x] = 1 + min(minCoins[x - coin]) over all coins.
 *   (b) ways[x] += ways[x - coin], with coins in the OUTER loop (combinations, not orders).
 * Time: O(amount * coins)   Space: O(amount)
 */
public class Q10_CoinChange {

    static int minCoins(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);                   // "infinity"
        dp[0] = 0;
        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x) dp[x] = Math.min(dp[x], dp[x - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    static long countWays(int[] coins, int amount) {
        long[] ways = new long[amount + 1];
        ways[0] = 1;
        for (int coin : coins) {                       // each coin once in outer loop
            for (int x = coin; x <= amount; x++) ways[x] += ways[x - coin];
        }
        return ways[amount];
    }

    public static void main(String[] args) {
        System.out.println(minCoins(new int[]{1, 2, 5}, 11));   // 3
        System.out.println(countWays(new int[]{1, 2, 5}, 11));  // 11
        System.out.println(minCoins(new int[]{2}, 3));          // -1
    }
}
