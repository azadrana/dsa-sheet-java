import java.util.Arrays;

/*
 * Q2. Set Matrix Zeroes  (LeetCode 73)
 * Companies: Amazon, Microsoft
 *
 * Problem : If a cell is 0, set its whole row and column to 0 (in place).
 * Example : [[1,1,1],[1,0,1],[1,1,1]]  ->  [[1,0,1],[0,0,0],[1,0,1]]
 *
 * Approach: Remember which rows and columns contain a zero (two boolean arrays),
 *           then make those rows/columns zero in a second pass.
 * Time: O(m * n)   Space: O(m + n)
 * (Follow-up O(1) space: use first row/column of the matrix itself as the markers.)
 */
public class Q02_SetMatrixZeroes {

    static void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {      // remember this row and column
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRow[i] || zeroCol[j]) matrix[i][j] = 0;  // make zero
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix)); // [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
    }
}
