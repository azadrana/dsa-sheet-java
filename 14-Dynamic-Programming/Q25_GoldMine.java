/*
 * Q25. Gold Mine Problem
 * Companies: Samsung
 *
 * Problem : n x m grid of gold. Start in ANY row of the first column. From (r, c) move to
 *           (r-1, c+1), (r, c+1) or (r+1, c+1). Maximum gold collected.
 * Example : [[1,3,3],[2,1,4],[0,6,4]]  ->  12   (2 -> 6 -> 4)
 *
 * Approach: Fill from the LAST column to the first:
 *           gold[r][c] += max(right-up, right, right-down). Answer = max of first column.
 * Time: O(n * m)   Space: O(1) extra (modifies grid)
 */
public class Q25_GoldMine {

    static int maxGold(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        for (int c = m - 2; c >= 0; c--) {
            for (int r = 0; r < n; r++) {
                int rightUp = (r > 0) ? grid[r - 1][c + 1] : 0;
                int right = grid[r][c + 1];
                int rightDown = (r < n - 1) ? grid[r + 1][c + 1] : 0;
                grid[r][c] += Math.max(right, Math.max(rightUp, rightDown));   // best next step
            }
        }
        int best = 0;
        for (int r = 0; r < n; r++) best = Math.max(best, grid[r][0]);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxGold(new int[][]{{1, 3, 3}, {2, 1, 4}, {0, 6, 4}})); // 12
    }
}
