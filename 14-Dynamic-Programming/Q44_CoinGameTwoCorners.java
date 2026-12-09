/*
 * Q44. Coin Game (Coin game of two corners)
 * Companies: Salesforce
 *
 * Problem : Even number of coins in a row. Two players alternately take a coin from either
 *           end. Show that the FIRST player can never lose, and find a winning strategy.
 * Example : [8, 15, 3, 7]  ->  even indexes give 8 + 3 = 11, odd indexes give 15 + 7 = 22
 *           -> take all coins at odd indexes, total 22.
 *
 * Approach: Simple strategy: compare sum of coins at odd indexes and at even indexes.
 *           The first player can always force taking all coins of one parity (because the
 *           opponent is always left with ends of the other parity). Pick the larger sum.
 *           (This guarantees not losing; the exact OPTIMAL value is in Q46 using DP.)
 * Time: O(n)   Space: O(1)
 */
public class Q44_CoinGameTwoCorners {

    static String strategy(int[] coins) {
        int evenSum = 0, oddSum = 0;                       // by 0-based index
        for (int i = 0; i < coins.length; i++) {
            if (i % 2 == 0) evenSum += coins[i];
            else oddSum += coins[i];
        }
        return evenSum >= oddSum
                ? "Take coins at even indexes (0, 2, ...), total " + evenSum
                : "Take coins at odd indexes (1, 3, ...), total " + oddSum;
    }

    public static void main(String[] args) {
        System.out.println(strategy(new int[]{8, 15, 3, 7})); // odd indexes, total 22
    }
}
