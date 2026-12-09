/*
 * Q1. Zigzag (or Diagonal) Traversal of Matrix
 * Companies: Amazon
 *
 * Problem : Print the matrix diagonal by diagonal (each diagonal goes from bottom-left
 *           to top-right), starting from the top-left corner.
 * Example : 1 2 3
 *           4 5 6     ->   1 | 4 2 | 7 5 3 | 8 6 | 9
 *           7 8 9
 *
 * Approach: All cells on one diagonal have the same (row + col).
 *           For d = 0 .. rows+cols-2, walk cells with row + col = d from bottom to top.
 * Time: O(rows * cols)   Space: O(1)
 */
public class Q01_DiagonalTraversal {

    static void diagonalPrint(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        StringBuilder sb = new StringBuilder();

        for (int d = 0; d <= rows + cols - 2; d++) {          // each diagonal
            int row = Math.min(d, rows - 1);                  // start from lowest valid row
            int col = d - row;
            while (row >= 0 && col < cols) {                  // go up-right
                sb.append(matrix[row][col]).append(" ");
                row--;
                col++;
            }
            sb.append("| ");
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        diagonalPrint(matrix); // 1 | 4 2 | 7 5 3 | 8 6 | 9 |
    }
}
