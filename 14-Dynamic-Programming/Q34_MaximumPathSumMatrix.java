/*
 * Q34. Maximum Path Sum in a Matrix
 * Companies: Amazon, Microsoft, OYO, Directi
 *
 * Problem : Start from any cell of the top row, end at any cell of the bottom row.
 *           From (r, c) move to (r+1, c-1), (r+1, c) or (r+1, c+1). Maximize the sum.
 * Example : [[348,391],[618,193]]  ->  1009   (391 + 618)
 *
 * Approach: Row by row: best[r][c] = mat[r][c] + max of the three cells above it.
 *           Answer = max of the last row. Only the previous row is needed.
 * Time: O(n * m)   Space: O(m)
 */
public class Q34_MaximumPathSumMatrix {

    static int maximumPath(int[][] mat) {
        int n = mat.length, m = mat[0].length;
        int[] prev = mat[0].clone();
        for (int r = 1; r < n; r++) {
            int[] curr = new int[m];
            for (int c = 0; c < m; c++) {
                int best = prev[c];                              // from directly above
                if (c > 0) best = Math.max(best, prev[c - 1]);   // from above-left
                if (c < m - 1) best = Math.max(best, prev[c + 1]); // from above-right
                curr[c] = mat[r][c] + best;
            }
            prev = curr;
        }
        int answer = Integer.MIN_VALUE;
        for (int v : prev) answer = Math.max(answer, v);
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(maximumPath(new int[][]{{348, 391}, {618, 193}}));         // 1009
        System.out.println(maximumPath(new int[][]{{2, 2}, {2, 2}}));                 // 4
    }
}
