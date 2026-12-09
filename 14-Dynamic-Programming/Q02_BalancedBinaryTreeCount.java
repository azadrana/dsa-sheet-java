/*
 * Q2. BBT Counter (count Balanced Binary Trees of height h)
 * Companies: Microsoft
 *
 * Problem : Number of balanced binary trees of height h (answer mod 1e9+7).
 *           Balanced: left and right heights differ by at most 1 at every node.
 * Example : h = 2 -> 3,   h = 3 -> 15
 *
 * Approach: A tree of height h has subtrees of heights (h-1, h-1), (h-1, h-2) or (h-2, h-1).
 *           dp[h] = dp[h-1]^2 + 2 * dp[h-1] * dp[h-2],  dp[0] = dp[1] = 1.
 * Time: O(h)   Space: O(h)
 */
public class Q02_BalancedBinaryTreeCount {

    static final long MOD = 1_000_000_007L;

    static long countBT(int h) {
        long[] dp = new long[Math.max(2, h + 1)];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= h; i++) {
            dp[i] = (dp[i - 1] * dp[i - 1] % MOD + 2 * dp[i - 1] % MOD * dp[i - 2] % MOD) % MOD;
        }
        return dp[h];
    }

    public static void main(String[] args) {
        System.out.println(countBT(2)); // 3
        System.out.println(countBT(3)); // 15
    }
}
