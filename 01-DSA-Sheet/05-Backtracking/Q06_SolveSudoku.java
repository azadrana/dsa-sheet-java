/*
 * Q6. Solve the Sudoku  (LeetCode 37)
 * Companies: Amazon, Directi, Flipkart, MakeMyTrip, MAQ Software, Microsoft, Ola, Oracle, PayPal, Zoho
 *
 * Problem : Fill the 9x9 grid (0 = empty) so every row, column and 3x3 box has 1-9 once.
 *
 * Approach: Backtracking. Find an empty cell, try digits 1..9 that are valid there,
 *           recurse; if stuck, reset the cell to 0 and try the next digit.
 * Time: O(9^(empty cells)) worst   Space: O(81)
 */
public class Q06_SolveSudoku {

    static boolean solve(int[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] != 0) continue;           // already filled

                for (int digit = 1; digit <= 9; digit++) {
                    if (isValid(board, row, col, digit)) {
                        board[row][col] = digit;              // try this digit
                        if (solve(board)) return true;        // solved the rest
                        board[row][col] = 0;                  // undo
                    }
                }
                return false;                                 // no digit fits here
            }
        }
        return true;                                          // no empty cell left
    }

    static boolean isValid(int[][] board, int row, int col, int digit) {
        int boxRow = (row / 3) * 3, boxCol = (col / 3) * 3;   // top-left of 3x3 box
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == digit) return false;                         // same row
            if (board[i][col] == digit) return false;                         // same column
            if (board[boxRow + i / 3][boxCol + i % 3] == digit) return false; // same box
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] board = {
            {3, 0, 6, 5, 0, 8, 4, 0, 0}, {5, 2, 0, 0, 0, 0, 0, 0, 0}, {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0}, {9, 0, 0, 8, 6, 3, 0, 0, 5}, {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0}, {0, 0, 0, 0, 0, 0, 0, 7, 4}, {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
        if (solve(board)) {
            for (int[] row : board) {
                StringBuilder sb = new StringBuilder();
                for (int v : row) sb.append(v).append(' ');
                System.out.println(sb.toString().trim());
            }
        }
    }
}
