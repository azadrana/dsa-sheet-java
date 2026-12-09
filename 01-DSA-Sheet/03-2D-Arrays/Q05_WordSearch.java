/*
 * Q5. Word Search  (LeetCode 79)
 * Companies: Google, Ola, Goldman Sachs
 *
 * Problem : Check if a word exists in the grid using adjacent (up/down/left/right) cells.
 *           A cell cannot be used twice.
 * Example : board = [[A,B,C,E],[S,F,C,S],[A,D,E,E]], word = "ABCCED"  ->  true
 *
 * Approach: DFS + Backtracking from every cell. Mark a cell as used ('#') while exploring,
 *           and restore it after.
 * Time: O(m * n * 4^L)  L = word length   Space: O(L) recursion
 */
public class Q05_WordSearch {

    static boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i, j, 0)) return true;    // try every starting cell
            }
        }
        return false;
    }

    static boolean dfs(char[][] board, String word, int row, int col, int index) {
        if (index == word.length()) return true;                         // matched all letters
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length) return false;
        if (board[row][col] != word.charAt(index)) return false;         // letter mismatch

        char saved = board[row][col];
        board[row][col] = '#';                                           // mark as used
        boolean found = dfs(board, word, row + 1, col, index + 1)
                     || dfs(board, word, row - 1, col, index + 1)
                     || dfs(board, word, row, col + 1, index + 1)
                     || dfs(board, word, row, col - 1, index + 1);
        board[row][col] = saved;                                         // backtrack
        return found;
    }

    public static void main(String[] args) {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println(exist(board, "ABCCED")); // true
        System.out.println(exist(board, "ABCB"));   // false
    }
}
