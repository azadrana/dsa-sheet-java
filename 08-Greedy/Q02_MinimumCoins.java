import java.util.ArrayList;
import java.util.List;

/*
 * Q2. Greedy Algorithm to Find Minimum Number of Coins
 * Companies: Accolite, Amazon, Morgan Stanley, Oracle, Paytm, Samsung, Snapdeal, Visa, Microsoft, Google
 *
 * Problem : Using Indian currency {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000},
 *           make amount V with the minimum number of coins/notes.
 * Example : V = 70  ->  [50, 20]   (2 coins)
 *
 * Approach: Greedy: always take the largest denomination that fits.
 *           (Works for canonical currency systems like this one. For arbitrary coins
 *            use DP — see DP/Coin Change.)
 * Time: O(V) worst   Space: O(1)
 */
public class Q02_MinimumCoins {

    static List<Integer> minCoins(int amount) {
        int[] coins = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};   // largest first
        List<Integer> result = new ArrayList<>();
        for (int coin : coins) {
            while (amount >= coin) {     // take this coin as many times as possible
                amount -= coin;
                result.add(coin);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(minCoins(70));  // [50, 20]
        System.out.println(minCoins(121)); // [100, 20, 1]
    }
}
