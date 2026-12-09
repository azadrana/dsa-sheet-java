import java.util.ArrayList;
import java.util.List;

/*
 * Q1. Rat in a Maze
 * Companies: Microsoft, Amazon
 *
 * Problem : Rat starts at (0,0) and must reach (n-1,n-1). 1 = open, 0 = blocked.
 *           Moves: D (down), L (left), R (right), U (up). Print all paths in sorted order.
 * Example : [[1,0,0,0],[1,1,0,1],[1,1,0,0],[0,1,1,1]]  ->  [DDRDRR, DRDDRR]
 *
 * Approach: Backtracking. From each cell try D, L, R, U (alphabetical => sorted output).
 *           Mark the cell visited while exploring, unmark when coming back.
 * Time: O(4^(n*n))   Space: O(n*n)
 */
public class Q01_RatInAMaze {

    static int[] rowMove = {1, 0, 0, -1};      // D, L, R, U
    static int[] colMove = {0, -1, 1, 0};
    static char[] moveName = {'D', 'L', 'R', 'U'};

    static List<String> findPaths(int[][] maze) {
        List<String> paths = new ArrayList<>();
        int n = maze.length;
        if (maze[0][0] == 0 || maze[n - 1][n - 1] == 0) return paths;   // start/end blocked
        solve(maze, 0, 0, new boolean[n][n], new StringBuilder(), paths);
        return paths;
    }

    static void solve(int[][] maze, int row, int col, boolean[][] visited, StringBuilder path, List<String> paths) {
        int n = maze.length;
        if (row == n - 1 && col == n - 1) {        // reached destination
            paths.add(path.toString());
            return;
        }
        visited[row][col] = true;
        for (int d = 0; d < 4; d++) {
            int newRow = row + rowMove[d], newCol = col + colMove[d];
            if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < n
                    && maze[newRow][newCol] == 1 && !visited[newRow][newCol]) {
                path.append(moveName[d]);                       // choose
                solve(maze, newRow, newCol, visited, path, paths); // explore
                path.deleteCharAt(path.length() - 1);           // un-choose
            }
        }
        visited[row][col] = false;                 // backtrack
    }

    public static void main(String[] args) {
        int[][] maze = {{1, 0, 0, 0}, {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}};
        System.out.println(findPaths(maze)); // [DDRDRR, DRDDRR]
    }
}
