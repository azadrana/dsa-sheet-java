/*
 * Q52. Optimal Binary Search Tree
 * Companies: Google
 *
 * Problem : Sorted keys with search frequencies. Build a BST minimizing
 *           sum(freq[i] * depth(key i)), root depth = 1.
 * Example : keys [10, 12, 20], freq [34, 8, 50]  ->  142
 *
 * Approach: Interval DP. cost[i][j] = min cost for keys i..j.
 *           Try every key r as root: cost[i][r-1] + cost[r+1][j] + sum(freq[i..j])
 *           (every key in the range goes one level deeper, so add the whole frequency sum).
 * Time: O(n^3)   Space: O(n^2)
 */
public class Q52_OptimalBST {

    static int optimalCost(int[] freq) {
        int n = freq.length;
        int[][] cost = new int[n + 1][n + 1];
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + freq[i];

        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                int sum = prefix[j + 1] - prefix[i];            // total freq of keys i..j
                cost[i][j] = Integer.MAX_VALUE;
                for (int r = i; r <= j; r++) {                   // r is the root
                    int left = (r > i) ? cost[i][r - 1] : 0;
                    int right = (r < j) ? cost[r + 1][j] : 0;
                    cost[i][j] = Math.min(cost[i][j], left + right + sum);
                }
            }
        }
        return cost[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(optimalCost(new int[]{34, 8, 50})); // 142
        System.out.println(optimalCost(new int[]{34, 50}));    // 118
    }
}
