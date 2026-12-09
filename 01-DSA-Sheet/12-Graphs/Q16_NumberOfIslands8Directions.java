import java.util.LinkedList;
import java.util.Queue;

/*
 * Q16. Find the Number of Islands (8 directions, BFS)
 * Companies: Razorpay
 *
 * Problem : Count islands of 1s where cells connect in all 8 directions (including diagonals).
 *           (4-direction DFS version is in 2D-Arrays/Q06.)
 * Example : [[0,1],[1,0],[1,1],[1,0]]  ->  1   (diagonal connects them)
 *
 * Approach: For every unvisited land cell, run BFS to mark its whole island; count++.
 * Time: O(rows * cols)   Space: O(rows * cols)
 */
public class Q16_NumberOfIslands8Directions {

    static int numIslands(int[][] grid) {
        int rows = grid.length, cols = grid[0].length, count = 0;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    count++;                         // new island
                    bfs(grid, r, c, visited);
                }
            }
        }
        return count;
    }

    static void bfs(int[][] grid, int sr, int sc, boolean[][] visited) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sr, sc});
        visited[sr][sc] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {   // all 8 neighbours
                    int r = cell[0] + dr, c = cell[1] + dc;
                    if (r >= 0 && c >= 0 && r < grid.length && c < grid[0].length
                            && grid[r][c] == 1 && !visited[r][c]) {
                        visited[r][c] = true;
                        queue.add(new int[]{r, c});
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(numIslands(new int[][]{{0, 1}, {1, 0}, {1, 1}, {1, 0}}));                 // 1
        System.out.println(numIslands(new int[][]{{0, 1, 1, 1, 0, 0, 0}, {0, 0, 1, 1, 0, 1, 0}}));    // 2
    }
}
