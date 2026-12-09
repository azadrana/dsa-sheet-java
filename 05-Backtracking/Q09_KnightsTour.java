/*
 * Q9. Knight's Tour
 * Companies: IBM
 *
 * Problem : Move a knight on an n x n board so that it visits every square exactly once.
 *           Print the order of visits.
 *
 * Approach: Backtracking. From the current square try all 8 knight moves; if a move
 *           lands on an unvisited square, take it and recurse. Undo if it leads nowhere.
 *           (The move order below is the classic one that finds a tour quickly.)
 * Time: O(8^(n*n)) worst   Space: O(n*n)
 */
public class Q09_KnightsTour {

    static int[] rowMove = {2, 1, -1, -2, -2, -1, 1, 2};
    static int[] colMove = {1, 2, 2, 1, -1, -2, -2, -1};

    static boolean solve(int[][] board, int row, int col, int moveNumber) {
        int n = board.length;
        if (moveNumber == n * n) return true;                 // visited every square

        for (int k = 0; k < 8; k++) {
            int nextRow = row + rowMove[k], nextCol = col + colMove[k];
            if (nextRow >= 0 && nextCol >= 0 && nextRow < n && nextCol < n && board[nextRow][nextCol] == -1) {
                board[nextRow][nextCol] = moveNumber;         // make the move
                if (solve(board, nextRow, nextCol, moveNumber + 1)) return true;
                board[nextRow][nextCol] = -1;                 // undo
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 8;
        int[][] board = new int[n][n];
        for (int[] row : board) java.util.Arrays.fill(row, -1);
        board[0][0] = 0;                                      // knight starts at top-left
        if (solve(board, 0, 0, 1)) {
            for (int[] row : board) {
                StringBuilder sb = new StringBuilder();
                for (int v : row) sb.append(String.format("%3d", v));
                System.out.println(sb);
            }
        }
    }
}
