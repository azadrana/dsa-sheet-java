import java.util.ArrayList;
import java.util.List;

/*
 * Q3. Spiral Matrix  (LeetCode 54)
 * Companies: Flipkart, Apple, Societe Generale
 *
 * Problem : Return all elements of the matrix in spiral order.
 * Example : [[1,2,3],[4,5,6],[7,8,9]]  ->  [1,2,3,6,9,8,7,4,5]
 *
 * Approach: Keep four boundaries: top, bottom, left, right.
 *           Go right along top, down along right, left along bottom, up along left,
 *           shrinking the boundaries after each side.
 * Time: O(m * n)   Space: O(1) extra
 */
public class Q03_SpiralMatrix {

    static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) result.add(matrix[top][j]);     // left -> right
            top++;
            for (int i = top; i <= bottom; i++) result.add(matrix[i][right]);   // top -> bottom
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) result.add(matrix[bottom][j]); // right -> left
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) result.add(matrix[i][left]);   // bottom -> top
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(spiralOrder(matrix)); // [1, 2, 3, 6, 9, 8, 7, 4, 5]
    }
}
