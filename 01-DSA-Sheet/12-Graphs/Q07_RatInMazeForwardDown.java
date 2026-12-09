/*
 * Q7. Rat in a Maze Problem (moves: right and down only)
 * Companies: ShareChat, Directi
 *
 * Problem : 1 = open, 0 = blocked. Rat moves only RIGHT or DOWN from (0,0) to (n-1,n-1).
 *           Print the solution path matrix. (4-direction version: Backtracking/Q01.)
 * Example : [[1,0,0,0],[1,1,0,1],[0,1,0,0],[1,1,1,1]]
 *           -> 1 0 0 0 / 1 1 0 0 / 0 1 0 0 / 0 1 1 1
 *
 * Approach: DFS/backtracking on the grid graph. Mark the cell in the solution, try right,
 *           then down. If neither leads to the end, unmark it.
 * Time: O(2^(n*n)) worst   Space: O(n*n)
 */
public class Q07_RatInMazeForwardDown {

    static boolean solve(int[][] maze, int r, int c, int[][] path) {
        int n = maze.length;
        if (r == n - 1 && c == n - 1 && maze[r][c] == 1) { path[r][c] = 1; return true; }
        if (r >= n || c >= n || maze[r][c] == 0) return false;

        path[r][c] = 1;                                   // take this cell
        if (solve(maze, r, c + 1, path)) return true;     // right
        if (solve(maze, r + 1, c, path)) return true;     // down
        path[r][c] = 0;                                   // dead end -> undo
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {{1, 0, 0, 0}, {1, 1, 0, 1}, {0, 1, 0, 0}, {1, 1, 1, 1}};
        int[][] path = new int[4][4];
        if (solve(maze, 0, 0, path)) {
            for (int[] row : path) {
                StringBuilder sb = new StringBuilder();
                for (int x : row) sb.append(x).append(' ');
                System.out.println(sb.toString().trim());
            }
        }
    }
}
