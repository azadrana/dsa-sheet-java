import java.util.Arrays;

/*
 * Q16. CHOCOLA (SPOJ) - Chocolate Bar Cutting
 * Companies: Flipkart
 *
 * Problem : An m x n chocolate bar must be broken into 1x1 pieces. Each horizontal line i
 *           costs x[i], each vertical line j costs y[j]. A cut's cost is multiplied by the
 *           number of pieces it passes through. Find the minimum total cost.
 * Example : x = [2, 1, 3, 1, 4], y = [4, 1, 2]  ->  42
 *
 * Approach: Greedy: always make the most expensive cut first (while it crosses the fewest
 *           pieces). A horizontal cut crosses (vertical pieces) pieces and vice versa.
 *           Sort both lists in descending order and merge.
 * Time: O(m log m + n log n)   Space: O(1)
 */
public class Q16_ChocolaCutting {

    static long minCost(Integer[] x, Integer[] y) {
        Arrays.sort(x, (a, b) -> b - a);        // most expensive first
        Arrays.sort(y, (a, b) -> b - a);
        int i = 0, j = 0;
        int horizontalPieces = 1, verticalPieces = 1;
        long cost = 0;

        while (i < x.length && j < y.length) {
            if (x[i] >= y[j]) {
                cost += (long) x[i++] * verticalPieces;   // horizontal cut crosses vertical pieces
                horizontalPieces++;
            } else {
                cost += (long) y[j++] * horizontalPieces; // vertical cut crosses horizontal pieces
                verticalPieces++;
            }
        }
        while (i < x.length) cost += (long) x[i++] * verticalPieces;
        while (j < y.length) cost += (long) y[j++] * horizontalPieces;
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new Integer[]{2, 1, 3, 1, 4}, new Integer[]{4, 1, 2})); // 42
    }
}
