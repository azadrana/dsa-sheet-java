/*
 * Q50. Matrix Chain Multiplication
 * Companies: Walmart, Flipkart
 *
 * Problem : Matrix i has size dims[i-1] x dims[i]. Find the minimum number of scalar
 *           multiplications to multiply the whole chain.
 * Example : dims = [40, 20, 30, 10, 30]  ->  26000
 *
 * Approach: Interval DP. cost[i][j] = min cost to multiply matrices i..j.
 *           Try every split k: cost[i][k] + cost[k+1][j] + dims[i-1]*dims[k]*dims[j].
 *           Fill by increasing chain length.
 * Time: O(n^3)   Space: O(n^2)
 */
public class Q50_MatrixChainMultiplication {

    static int matrixMultiplication(int[] dims) {
        int n = dims.length - 1;                          // number of matrices
        int[][] cost = new int[n + 1][n + 1];
        for (int len = 2; len <= n; len++) {
            for (int i = 1; i + len - 1 <= n; i++) {
                int j = i + len - 1;
                cost[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {             // split between k and k+1
                    int c = cost[i][k] + cost[k + 1][j] + dims[i - 1] * dims[k] * dims[j];
                    cost[i][j] = Math.min(cost[i][j], c);
                }
            }
        }
        return cost[1][n];
    }

    public static void main(String[] args) {
        System.out.println(matrixMultiplication(new int[]{40, 20, 30, 10, 30})); // 26000
        System.out.println(matrixMultiplication(new int[]{10, 20, 30}));         // 6000
    }
}
