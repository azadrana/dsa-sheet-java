/*
 * Q18. Unique Paths  (LeetCode 62)
 * Companies: Google, Microsoft
 *
 * Problem : Robot at top-left of m x n grid moves only right or down. Paths to bottom-right?
 * Example : m = 3, n = 7  ->  28
 *
 * Approach: paths[i][j] = paths[i-1][j] + paths[i][j-1]. First row/col have 1 path.
 *           Only the previous row is needed -> 1D array.
 * Time: O(m * n)   Space: O(n)
 */
public class Q18_UniquePaths {

    static int uniquePaths(int m, int n) {
        int[] row = new int[n];
        java.util.Arrays.fill(row, 1);            // first row: only one way
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                row[j] += row[j - 1];             // from top (old row[j]) + from left
            }
        }
        return row[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7)); // 28
        System.out.println(uniquePaths(3, 2)); // 3
    }
}
