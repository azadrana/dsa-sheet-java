import java.util.HashMap;

/*
 * Q53. Largest Submatrix with Sum 0
 * Companies: Amazon, MakeMyTrip, Microsoft
 *
 * Problem : Area of the largest rectangular submatrix whose elements sum to 0.
 * Example : [[1,2,3],[-3,-2,-1],[1,7,5]]  ->  6   (first two rows)
 *
 * Approach: Fix a pair of columns (left, right). Compress rows between them into one array
 *           temp[r] = sum of row r from left to right. Now find the longest subarray of temp
 *           with sum 0 (prefix sum + HashMap). Area = (rows in subarray) * (right - left + 1).
 * Time: O(cols^2 * rows)   Space: O(rows)
 */
public class Q53_LargestSubmatrixSumZero {

    static int largestZeroSubmatrix(int[][] mat) {
        int rows = mat.length, cols = mat[0].length, best = 0;
        for (int left = 0; left < cols; left++) {
            int[] temp = new int[rows];
            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) temp[r] += mat[r][right];   // add column 'right'
                int len = longestZeroSum(temp);
                best = Math.max(best, len * (right - left + 1));
            }
        }
        return best;
    }

    static int longestZeroSum(int[] arr) {
        HashMap<Integer, Integer> first = new HashMap<>();
        first.put(0, -1);
        int sum = 0, best = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (first.containsKey(sum)) best = Math.max(best, i - first.get(sum));
            else first.put(sum, i);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(largestZeroSubmatrix(new int[][]{{1, 2, 3}, {-3, -2, -1}, {1, 7, 5}})); // 6
        System.out.println(largestZeroSubmatrix(new int[][]{{9, 7, 16, 5}, {1, -6, -7, 3}, {1, 8, 7, 9}, {7, -2, 0, 10}})); // 6
    }
}
