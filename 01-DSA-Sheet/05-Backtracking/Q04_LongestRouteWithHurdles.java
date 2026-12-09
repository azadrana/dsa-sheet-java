/*
 * Q4. Longest Possible Route in a Matrix with Hurdles
 * Companies: Microsoft
 *
 * Problem : Matrix of 1 (open) and 0 (hurdle). Find the longest path (no cell repeated)
 *           from source to destination, moving up/down/left/right. -1 if impossible.
 * Example : 3x10 matrix in main(), source (0,0), destination (1,7)  ->  24
 *
 * Approach: Backtracking DFS. Try all 4 directions, mark the cell visited while inside
 *           the path, and keep the maximum length when the destination is reached.
 * Time: O(4^(rows*cols))   Space: O(rows*cols)
 */
public class Q04_LongestRouteWithHurdles {

    static int best = -1;

    static void dfs(int[][] mat, boolean[][] visited, int r, int c, int destR, int destC, int length) {
        if (r < 0 || c < 0 || r >= mat.length || c >= mat[0].length) return;  // outside
        if (mat[r][c] == 0 || visited[r][c]) return;                           // hurdle or used
        if (r == destR && c == destC) {                                        // reached
            best = Math.max(best, length);
            return;
        }
        visited[r][c] = true;
        dfs(mat, visited, r + 1, c, destR, destC, length + 1);
        dfs(mat, visited, r - 1, c, destR, destC, length + 1);
        dfs(mat, visited, r, c + 1, destR, destC, length + 1);
        dfs(mat, visited, r, c - 1, destR, destC, length + 1);
        visited[r][c] = false;                                                 // backtrack
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 0, 1, 1, 0, 1, 1, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
        dfs(mat, new boolean[3][10], 0, 0, 1, 7, 0);
        System.out.println(best); // 24
    }
}
