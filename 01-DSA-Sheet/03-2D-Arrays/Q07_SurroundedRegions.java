import java.util.Arrays;

/*
 * Q7. Replace 'O' with 'X' if Surrounded by 'X'  (LeetCode 130 - Surrounded Regions)
 * Companies: Google
 *
 * Problem : Flip every 'O' region that is completely surrounded by 'X' into 'X'.
 *           An 'O' connected to the border can never be surrounded.
 * Example : X X X X        X X X X
 *           X O O X   ->   X X X X
 *           X X O X        X X X X
 *           X O X X        X O X X
 *
 * Approach: Start DFS from every border 'O' and mark connected cells as safe ('S').
 *           Then: remaining 'O' -> 'X', and 'S' -> back to 'O'.
 * Time: O(m * n)   Space: O(m * n) recursion
 */
public class Q07_SurroundedRegions {

    static void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;

        for (int i = 0; i < rows; i++) {         // left and right borders
            markSafe(board, i, 0);
            markSafe(board, i, cols - 1);
        }
        for (int j = 0; j < cols; j++) {         // top and bottom borders
            markSafe(board, 0, j);
            markSafe(board, rows - 1, j);
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';       // surrounded -> flip
                else if (board[i][j] == 'S') board[i][j] = 'O';  // safe -> restore
            }
        }
    }

    static void markSafe(char[][] board, int r, int c) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] != 'O') return;
        board[r][c] = 'S';
        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] board = {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}
        };
        solve(board);
        for (char[] row : board) System.out.println(Arrays.toString(row));
    }
}
