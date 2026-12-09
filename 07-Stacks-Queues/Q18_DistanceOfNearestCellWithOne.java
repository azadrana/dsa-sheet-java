import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q18. Distance of Nearest Cell having 1
 * Companies: Flipkart, Facebook
 *
 * Problem : For every cell of a binary grid, find the distance to the nearest cell with 1.
 *           Distance moves are up/down/left/right.
 * Example : [[0,1,1,0],[1,1,0,0],[0,0,1,1]]  ->  [[1,0,0,1],[0,0,1,1],[1,1,0,0]]
 *
 * Approach: Multi-source BFS. Put ALL cells with 1 in the queue first (distance 0).
 *           Expand level by level; the first time we reach a cell is its shortest distance.
 * Time: O(rows * cols)   Space: O(rows * cols)
 */
public class Q18_DistanceOfNearestCellWithOne {

    static int[][] nearest(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] dist = new int[rows][cols];
        for (int[] row : dist) Arrays.fill(row, -1);            // -1 = not visited
        Queue<int[]> queue = new LinkedList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {                          // all sources at once
                    dist[r][c] = 0;
                    queue.add(new int[]{r, c});
                }
            }
        }
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int k = 0; k < 4; k++) {
                int nr = cell[0] + dr[k], nc = cell[1] + dc[k];
                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[cell[0]][cell[1]] + 1;  // one step further
                    queue.add(new int[]{nr, nc});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] grid = {{0, 1, 1, 0}, {1, 1, 0, 0}, {0, 0, 1, 1}};
        System.out.println(Arrays.deepToString(nearest(grid)));
    }
}
