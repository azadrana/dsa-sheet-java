import java.util.HashMap;

/*
 * Q54. Largest Area Rectangular Sub-matrix with Equal Number of 1's and 0's
 * Companies: Amazon, Directi, Intuit, MakeMyTrip, Microsoft, Samsung, Google, Flipkart
 *
 * Problem : Binary matrix. Largest-area rectangle with as many 0s as 1s.
 * Example : [[0,0,1,1],[0,1,1,0],[1,1,1,0],[1,0,0,1]]  ->  8
 *
 * Approach: Replace 0 with -1. Now "equal 0s and 1s" means "sum = 0".
 *           Solve exactly like Q53 (largest zero-sum submatrix).
 * Time: O(cols^2 * rows)   Space: O(rows)
 */
public class Q54_LargestAreaEqualZerosOnes {

    static int largestEqualArea(int[][] mat) {
        int rows = mat.length, cols = mat[0].length, best = 0;
        for (int left = 0; left < cols; left++) {
            int[] temp = new int[rows];
            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) temp[r] += (mat[r][right] == 0) ? -1 : 1;   // 0 -> -1
                HashMap<Integer, Integer> first = new HashMap<>();
                first.put(0, -1);
                int sum = 0;
                for (int r = 0; r < rows; r++) {
                    sum += temp[r];
                    if (first.containsKey(sum)) best = Math.max(best, (r - first.get(sum)) * (right - left + 1));
                    else first.put(sum, r);
                }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] mat = {{0, 0, 1, 1}, {0, 1, 1, 0}, {1, 1, 1, 0}, {1, 0, 0, 1}};
        System.out.println(largestEqualArea(mat)); // 8
    }
}
