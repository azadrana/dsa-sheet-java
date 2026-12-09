import java.util.ArrayList;
import java.util.List;

/*
 * Q20. Find Paths from Corner Cell to Middle Cell in Maze
 * Companies: Meta
 *
 * Problem : n x n maze (n odd). Value in a cell = exact number of steps you must jump
 *           (up/down/left/right). Starting from any of the 4 corners, find a path to the
 *           middle cell.
 * Example : maze in main()  ->  prints a path from corner (0,0) to middle (4,4)
 *
 * Approach: Backtracking DFS from each corner. From a cell with value v, try jumping
 *           v cells in each of the 4 directions; mark visited cells to avoid loops.
 * Time: O(4^(n*n)) worst   Space: O(n*n)
 */
public class Q20_PathsCornerToMiddle {

    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    static boolean findPath(int[][] maze, int r, int c, boolean[][] visited, List<String> path) {
        int n = maze.length;
        if (r < 0 || c < 0 || r >= n || c >= n || visited[r][c]) return false;

        path.add("(" + r + "," + c + ")");
        if (r == n / 2 && c == n / 2) return true;           // reached the middle

        visited[r][c] = true;
        int jump = maze[r][c];
        for (int k = 0; k < 4; k++) {
            if (findPath(maze, r + dr[k] * jump, c + dc[k] * jump, visited, path)) return true;
        }
        visited[r][c] = false;                               // backtrack
        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {3, 5, 4, 4, 7, 3, 4, 6, 3},
            {6, 7, 5, 6, 6, 2, 6, 6, 2},
            {3, 3, 4, 3, 2, 5, 4, 7, 2},
            {6, 5, 5, 1, 2, 3, 6, 5, 6},
            {3, 3, 4, 3, 0, 1, 4, 3, 4},
            {3, 5, 4, 3, 2, 2, 3, 3, 5},
            {3, 5, 4, 3, 2, 6, 4, 4, 3},
            {3, 5, 1, 3, 7, 5, 3, 6, 4},
            {6, 2, 4, 3, 4, 5, 4, 5, 1}
        };
        int n = maze.length;
        int[][] corners = {{0, 0}, {0, n - 1}, {n - 1, 0}, {n - 1, n - 1}};
        for (int[] corner : corners) {
            List<String> path = new ArrayList<>();
            if (findPath(maze, corner[0], corner[1], new boolean[n][n], path)) {
                System.out.println(String.join(" -> ", path));
                break;
            }
        }
    }
}
