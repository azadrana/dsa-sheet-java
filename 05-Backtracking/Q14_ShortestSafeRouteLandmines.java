import java.util.LinkedList;
import java.util.Queue;

/*
 * Q14. Find Shortest Safe Route in a Path with Landmines
 * Companies: Facebook, Amazon, Microsoft
 *
 * Problem : 0 = landmine, 1 = safe. Cells next to a landmine (up/down/left/right) are
 *           also unsafe. Find the shortest route from ANY cell of the first column to
 *           ANY cell of the last column. Moves: up/down/left/right.
 * Example : see main()  ->  13
 *
 * Approach:
 *   1. Mark all neighbours of every landmine as unsafe.
 *   2. Multi-source BFS starting from all safe cells of the first column.
 *      BFS gives the shortest path in an unweighted grid.
 *      (A backtracking DFS also works but BFS is the optimal approach.)
 * Time: O(rows * cols)   Space: O(rows * cols)
 */
public class Q14_ShortestSafeRouteLandmines {

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int shortestPath(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        boolean[][] unsafe = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {                 // step 1: mark unsafe cells
            for (int c = 0; c < cols; c++) {
                if (mat[r][c] == 0) {
                    unsafe[r][c] = true;
                    for (int k = 0; k < 4; k++) {
                        int nr = r + dr[k], nc = c + dc[k];
                        if (nr >= 0 && nc >= 0 && nr < rows && nc < cols) unsafe[nr][nc] = true;
                    }
                }
            }
        }

        int[][] dist = new int[rows][cols];
        Queue<int[]> queue = new LinkedList<>();
        for (int r = 0; r < rows; r++) {                 // step 2: all safe first-column cells
            if (!unsafe[r][0]) {
                queue.add(new int[]{r, 0});
                dist[r][0] = 1;
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            if (cell[1] == cols - 1) return dist[cell[0]][cell[1]] - 1;   // reached last column
            for (int k = 0; k < 4; k++) {
                int nr = cell[0] + dr[k], nc = cell[1] + dc[k];
                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !unsafe[nr][nc] && dist[nr][nc] == 0) {
                    dist[nr][nc] = dist[cell[0]][cell[1]] + 1;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
        return -1;                                       // no safe route
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 0, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 0, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 0, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 0, 1, 1, 1, 1},
            {1, 0, 1, 1, 1, 1, 1, 1, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {0, 1, 1, 1, 1, 0, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 0, 1, 1, 1, 1, 1, 1}
        };
        System.out.println(shortestPath(mat)); // 13
    }
}
