import java.util.LinkedList;
import java.util.Queue;

/*
 * Q8. Steps by Knight (minimum moves to reach target)
 * Companies: Samsung
 *
 * Problem : On an n x n board, minimum knight moves from start to target (1-indexed).
 * Example : n = 6, start = (4,5), target = (1,1)  ->  3
 *
 * Approach: BFS on board cells (each cell is a node, knight moves are edges).
 *           BFS gives the minimum number of moves in an unweighted graph.
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q08_StepsByKnight {

    static int minSteps(int n, int[] start, int[] target) {
        int[] dr = {2, 2, -2, -2, 1, 1, -1, -1};
        int[] dc = {1, -1, 1, -1, 2, -2, 2, -2};
        boolean[][] visited = new boolean[n + 1][n + 1];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{start[0], start[1], 0});       // {row, col, steps}
        visited[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            if (cur[0] == target[0] && cur[1] == target[1]) return cur[2];
            for (int k = 0; k < 8; k++) {
                int r = cur[0] + dr[k], c = cur[1] + dc[k];
                if (r >= 1 && c >= 1 && r <= n && c <= n && !visited[r][c]) {
                    visited[r][c] = true;
                    queue.add(new int[]{r, c, cur[2] + 1});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(minSteps(6, new int[]{4, 5}, new int[]{1, 1})); // 3
    }
}
