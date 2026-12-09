import java.util.LinkedList;
import java.util.Queue;

/*
 * Q19. Rotten Oranges  (LeetCode 994)
 * Companies: Facebook
 *
 * Problem : 0 = empty, 1 = fresh, 2 = rotten. Every minute, rotten oranges rot their
 *           4 neighbours. Minimum minutes until no fresh orange is left (-1 if impossible).
 * Example : [[2,1,1],[1,1,0],[0,1,1]]  ->  4
 *
 * Approach: Multi-source BFS starting from all rotten oranges. Each BFS level = 1 minute.
 *           Count fresh oranges; if some remain at the end, return -1.
 * Time: O(rows * cols)   Space: O(rows * cols)
 */
public class Q19_RottenOranges {

    static int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length, fresh = 0;
        Queue<int[]> queue = new LinkedList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) queue.add(new int[]{r, c});   // starting rotten oranges
                else if (grid[r][c] == 1) fresh++;
            }
        }

        int minutes = 0;
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();                   // all oranges rotting this minute
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int k = 0; k < 4; k++) {
                    int nr = cell[0] + dr[k], nc = cell[1] + dc[k];
                    if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;              // becomes rotten
                        fresh--;
                        queue.add(new int[]{nr, nc});
                    }
                }
            }
            minutes++;                                 // one minute passed
        }
        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        System.out.println(orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}})); // 4
        System.out.println(orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}})); // -1
    }
}
