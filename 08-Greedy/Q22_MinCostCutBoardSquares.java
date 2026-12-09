import java.util.Arrays;

/*
 * Q22. Minimum Cost to Cut a Board into Squares
 * Companies: Maccafe
 *
 * Problem : An m x n board. Cutting along horizontal edge i costs x[i], vertical edge j
 *           costs y[j]. Each cut's cost is multiplied by the number of pieces it crosses.
 *           Find the minimum total cost to cut into 1x1 squares.
 * Example : x = [2, 1, 3, 1, 4], y = [4, 1, 2]  ->  42
 *
 * Approach: Greedy — make expensive cuts EARLY (when they cross few pieces).
 *           Sort both cost lists in descending order and always take the bigger one.
 *           (Same problem as CHOCOLA — Q16.)
 * Time: O(m log m + n log n)   Space: O(1)
 */
public class Q22_MinCostCutBoardSquares {

    static int minimumCost(int[] x, int[] y) {
        Arrays.sort(x);                          // we'll read from the end (largest first)
        Arrays.sort(y);
        int i = x.length - 1, j = y.length - 1;
        int horizontalPieces = 1, verticalPieces = 1, cost = 0;

        while (i >= 0 || j >= 0) {
            boolean takeX = (j < 0) || (i >= 0 && x[i] >= y[j]);
            if (takeX) {
                cost += x[i--] * verticalPieces;     // crosses all vertical pieces
                horizontalPieces++;
            } else {
                cost += y[j--] * horizontalPieces;   // crosses all horizontal pieces
                verticalPieces++;
            }
        }
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minimumCost(new int[]{2, 1, 3, 1, 4}, new int[]{4, 1, 2})); // 42
    }
}
