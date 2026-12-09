/*
 * Q10. Sudoku (Valid Sudoku check)  (LeetCode 36)
 * Companies: Amazon, Adobe, Accolite, Traveloka
 *
 * Problem : Check whether a partially filled 9x9 Sudoku board is valid
 *           (no repeated digit in any row, column, or 3x3 box). '.' = empty.
 *           (Solving the Sudoku is covered in Q06_SolveSudoku.)
 *
 * Approach: Three boolean tables: rowSeen[9][10], colSeen[9][10], boxSeen[9][10].
 *           Box number for (r, c) = (r / 3) * 3 + (c / 3). A digit seen twice -> invalid.
 * Time: O(81)   Space: O(81)
 */
public class Q10_ValidSudoku {

    static boolean isValidSudoku(char[][] board) {
        boolean[][] rowSeen = new boolean[9][10];
        boolean[][] colSeen = new boolean[9][10];
        boolean[][] boxSeen = new boolean[9][10];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;          // empty cell
                int digit = board[r][c] - '0';
                int box = (r / 3) * 3 + (c / 3);           // which 3x3 box

                if (rowSeen[r][digit] || colSeen[c][digit] || boxSeen[box][digit]) return false;
                rowSeen[r][digit] = colSeen[c][digit] = boxSeen[box][digit] = true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] rows = {
            "53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
            "7...2...6", ".6....28.", "...419..5", "....8..79"
        };
        char[][] board = new char[9][];
        for (int i = 0; i < 9; i++) board[i] = rows[i].toCharArray();
        System.out.println(isValidSudoku(board)); // true
        board[0][1] = '5';                         // put a duplicate 5 in row 0
        System.out.println(isValidSudoku(board)); // false
    }
}
