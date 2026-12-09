/*
 * Q33. Largest Square Formed in a Matrix (Maximal Square)  (LeetCode 221)
 * Companies: Amazon, Samsung
 *
 * Problem : Side length of the largest square containing only 1s.
 * Example : [[0,1,1,0,1],[1,1,0,1,0],[0,1,1,1,0],[1,1,1,1,0],[1,1,1,1,1],[0,0,0,0,0]]  ->  3
 *
 * Approach: dp[i][j] = side of the largest all-1 square whose bottom-right corner is (i, j).
 *           If mat[i][j] == 1: dp[i][j] = 1 + min(top, left, top-left).
 * Time: O(n * m)   Space: O(n * m)
 */
public class Q33_LargestSquareInMatrix {

    static int maxSquare(int[][] mat) {
        int n = mat.length, m = mat[0].length, best = 0;
        int[][] dp = new int[n + 1][m + 1];             // extra row/col of zeros
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (mat[i - 1][j - 1] == 1) {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                    best = Math.max(best, dp[i][j]);
                }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] mat = {{0, 1, 1, 0, 1}, {1, 1, 0, 1, 0}, {0, 1, 1, 1, 0}, {1, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {0, 0, 0, 0, 0}};
        System.out.println(maxSquare(mat)); // 3
    }
}
