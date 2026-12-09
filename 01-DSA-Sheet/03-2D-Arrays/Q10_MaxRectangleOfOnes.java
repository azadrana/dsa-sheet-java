import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q10. Maximum Size Rectangle of all 1s  (LeetCode 85 - Maximal Rectangle)
 * Companies: Amazon, Microsoft
 *
 * Problem : Find the area of the largest rectangle containing only 1s.
 * Example : 0 1 1 0
 *           1 1 1 1     ->  8
 *           1 1 1 1
 *           1 1 0 0
 *
 * Approach: Treat each row as the base of a histogram:
 *           height[j] = number of continuous 1s above (and including) this row in column j.
 *           For each row, solve "Largest Rectangle in Histogram" using a stack.
 * Time: O(rows * cols)   Space: O(cols)
 */
public class Q10_MaxRectangleOfOnes {

    static int maxRectangle(int[][] matrix) {
        int cols = matrix[0].length;
        int[] height = new int[cols];
        int best = 0;

        for (int[] row : matrix) {
            for (int j = 0; j < cols; j++) {
                height[j] = (row[j] == 1) ? height[j] + 1 : 0;   // build histogram
            }
            best = Math.max(best, largestRectangleInHistogram(height));
        }
        return best;
    }

    // classic stack solution: for every bar, find how far it can stretch left and right
    static int largestRectangleInHistogram(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();     // indexes with increasing heights
        int maxArea = 0, n = heights.length;

        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];  // 0 at end flushes the stack
            while (!stack.isEmpty() && heights[stack.peek()] > currentHeight) {
                int h = heights[stack.pop()];               // bar that ends here
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                int width = i - leftBoundary - 1;
                maxArea = Math.max(maxArea, h * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int[][] matrix = {{0, 1, 1, 0}, {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 0, 0}};
        System.out.println(maxRectangle(matrix)); // 8
    }
}
