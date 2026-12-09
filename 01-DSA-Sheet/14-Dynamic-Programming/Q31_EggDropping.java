/*
 * Q31. Egg Dropping Puzzle  (LeetCode 887)
 * Companies: Amazon, D-E-Shaw, Goldman Sachs, Google, Hike, MakeMyTrip, Samsung, VMWare, Microsoft ...
 *
 * Problem : With e eggs and f floors, minimum number of drops needed (worst case) to find
 *           the critical floor.
 * Example : e = 2, f = 10 -> 4,   e = 2, f = 36 -> 8
 *
 * Approach (best): flip the question. floors[m][e] = max floors we can check with m moves
 *   and e eggs. Drop once: if it breaks we can check floors[m-1][e-1] below, if not
 *   floors[m-1][e] above:  floors[m][e] = floors[m-1][e-1] + floors[m-1][e] + 1.
 *   Smallest m with floors[m][e] >= f is the answer.
 * Time: O(e * answer)   Space: O(e)
 */
public class Q31_EggDropping {

    static int eggDrop(int eggs, int floors) {
        int[] dp = new int[eggs + 1];                 // dp[k] = floors coverable with k eggs
        int moves = 0;
        while (dp[eggs] < floors) {
            moves++;
            for (int k = eggs; k >= 1; k--) {         // backwards uses previous move's values
                dp[k] = dp[k - 1] + dp[k] + 1;        // breaks (below) + survives (above) + this floor
            }
        }
        return moves;
    }

    public static void main(String[] args) {
        System.out.println(eggDrop(2, 10)); // 4
        System.out.println(eggDrop(2, 36)); // 8
    }
}
