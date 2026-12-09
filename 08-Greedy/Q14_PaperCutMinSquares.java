/*
 * Q14. Paper Cut into Minimum Number of Squares
 * Companies: Google
 *
 * Problem : Cut an a x b paper into squares (straight cuts) using the minimum number of squares.
 * Example : 36 x 30  ->  5   (greedy gives 6: one 30x30 + five 6x6)
 *           13 x 29  ->  9
 *
 * Approach:
 *   Greedy idea (repeatedly cut the biggest square) is easy but NOT always optimal.
 *   Best approach: DP with memo.
 *     squares(a, b) = 1 if a == b
 *     otherwise min over every horizontal cut and vertical cut of the two pieces.
 * Time: O(a * b * (a + b))   Space: O(a * b)
 */
public class Q14_PaperCutMinSquares {

    static int[][] memo;

    static int minSquares(int a, int b) {
        if (a == b) return 1;                       // already a square
        if (memo[a][b] != 0) return memo[a][b];

        int best = Integer.MAX_VALUE;
        for (int cut = 1; cut <= a / 2; cut++) {    // horizontal cuts
            best = Math.min(best, minSquares(cut, b) + minSquares(a - cut, b));
        }
        for (int cut = 1; cut <= b / 2; cut++) {    // vertical cuts
            best = Math.min(best, minSquares(a, cut) + minSquares(a, b - cut));
        }
        return memo[a][b] = best;
    }

    // simple greedy version for comparison
    static int greedySquares(int a, int b) {
        int count = 0;
        while (a > 0 && b > 0) {
            if (a < b) { int t = a; a = b; b = t; }   // keep a >= b
            count += a / b;                           // cut as many b x b squares as possible
            a = a % b;
        }
        return count;
    }

    public static void main(String[] args) {
        memo = new int[40][40];
        System.out.println("Greedy 36x30 = " + greedySquares(36, 30)); // 6  (not optimal)
        System.out.println("DP     36x30 = " + minSquares(36, 30));    // 5  (optimal)
        System.out.println("DP     13x29 = " + minSquares(13, 29));    // 9
    }
}
