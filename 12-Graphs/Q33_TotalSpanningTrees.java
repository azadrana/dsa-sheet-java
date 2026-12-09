/*
 * Q33. Total Number of Spanning Trees in a Graph
 * Companies: Amazon, Cisco, Samsung, Microsoft, Flipkart
 *
 * Problem : Count all spanning trees of a connected undirected graph.
 * Example : complete graph with 4 vertices (K4)  ->  16
 *
 * Approach: Kirchhoff's Matrix Tree Theorem.
 *   1. Laplacian L = Degree matrix - Adjacency matrix.
 *   2. Remove any one row and the same column.
 *   3. The determinant of the remaining matrix = number of spanning trees.
 *   Determinant via Gaussian elimination.
 * Time: O(V^3)   Space: O(V^2)
 */
public class Q33_TotalSpanningTrees {

    static long countSpanningTrees(int[][] adj) {
        int n = adj.length;
        double[][] m = new double[n - 1][n - 1];          // Laplacian without row/col 0
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                if (i == j) {
                    int degree = 0;
                    for (int k = 0; k < n; k++) degree += adj[i][k];
                    m[i - 1][j - 1] = degree;
                } else {
                    m[i - 1][j - 1] = -adj[i][j];
                }
            }
        }
        return Math.round(determinant(m));
    }

    static double determinant(double[][] a) {
        int n = a.length;
        double det = 1;
        for (int col = 0; col < n; col++) {
            int pivot = col;
            for (int r = col + 1; r < n; r++) if (Math.abs(a[r][col]) > Math.abs(a[pivot][col])) pivot = r;
            if (Math.abs(a[pivot][col]) < 1e-9) return 0;            // singular
            if (pivot != col) { double[] t = a[pivot]; a[pivot] = a[col]; a[col] = t; det = -det; }
            det *= a[col][col];
            for (int r = col + 1; r < n; r++) {                      // eliminate below
                double factor = a[r][col] / a[col][col];
                for (int c = col; c < n; c++) a[r][c] -= factor * a[col][c];
            }
        }
        return det;
    }

    public static void main(String[] args) {
        int[][] k4 = {{0, 1, 1, 1}, {1, 0, 1, 1}, {1, 1, 0, 1}, {1, 1, 1, 0}};
        System.out.println(countSpanningTrees(k4)); // 16
    }
}
