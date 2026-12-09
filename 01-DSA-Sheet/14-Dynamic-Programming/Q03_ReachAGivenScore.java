/*
 * Q3. Reach a Given Score
 * Companies: Samsung
 *
 * Problem : In a game a move scores 3, 5 or 10 points. Count the distinct COMBINATIONS
 *           (order doesn't matter) to reach total n.
 * Example : n = 20 -> 4   (10+10, 5+5+10, 5+5+5+5, 3+3+3+3+3+5)
 *           n = 13 -> 2   (3+10, 3+5+5)
 *
 * Approach: Coin-change counting. For each move value (outer loop), update
 *           ways[i] += ways[i - move]. Outer loop over moves avoids counting orders.
 * Time: O(n)   Space: O(n)
 */
public class Q03_ReachAGivenScore {

    static long count(int n) {
        long[] ways = new long[n + 1];
        ways[0] = 1;                                   // one way to make 0: no moves
        for (int move : new int[]{3, 5, 10}) {
            for (int i = move; i <= n; i++) ways[i] += ways[i - move];
        }
        return ways[n];
    }

    public static void main(String[] args) {
        System.out.println(count(20)); // 4
        System.out.println(count(13)); // 2
    }
}
