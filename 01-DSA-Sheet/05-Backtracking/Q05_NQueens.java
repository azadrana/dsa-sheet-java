import java.util.ArrayList;
import java.util.List;

/*
 * Q5. Printing all Solutions in N-Queen Problem  (LeetCode 51)
 * Companies: Accolite, Amazon, Amdocs, D-E-Shaw, MAQ Software, Twitter, Visa, Microsoft
 *
 * Problem : Place n queens on an n x n board so that no two attack each other.
 *           Print all solutions.
 * Example : n = 4  ->  2 solutions: [".Q..","...Q","Q...","..Q."] and ["..Q.","Q...","...Q",".Q.."]
 *
 * Approach: Backtracking row by row. For each row, try every column.
 *   A column / diagonal is "busy" if a queen already uses it:
 *     cols[c], diag1[r + c], diag2[r - c + n - 1]  (O(1) safety check)
 * Time: O(n!)   Space: O(n)
 */
public class Q05_NQueens {

    static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) java.util.Arrays.fill(row, '.');
        place(0, n, board, new boolean[n], new boolean[2 * n], new boolean[2 * n], result);
        return result;
    }

    static void place(int row, int n, char[][] board, boolean[] cols, boolean[] diag1, boolean[] diag2,
                      List<List<String>> result) {
        if (row == n) {                                   // all queens placed
            List<String> solution = new ArrayList<>();
            for (char[] r : board) solution.add(new String(r));
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (cols[col] || diag1[row + col] || diag2[row - col + n - 1]) continue; // attacked

            board[row][col] = 'Q';                        // place queen
            cols[col] = diag1[row + col] = diag2[row - col + n - 1] = true;
            place(row + 1, n, board, cols, diag1, diag2, result);
            board[row][col] = '.';                        // remove queen (backtrack)
            cols[col] = diag1[row + col] = diag2[row - col + n - 1] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(solveNQueens(4));
    }
}
