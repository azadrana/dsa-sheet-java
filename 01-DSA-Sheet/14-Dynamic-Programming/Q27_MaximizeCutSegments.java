import java.util.Arrays;

/*
 * Q27. Maximize the Cut Segments
 * Companies: Amazon, OYO Rooms, Microsoft
 *
 * Problem : Cut a rod of length n into pieces of length x, y or z only. Maximize the number
 *           of pieces (0 if impossible).
 * Example : n = 4, x = 2, y = 1, z = 1  ->  4
 *           n = 5, x = 5, y = 3, z = 2  ->  2   (3 + 2)
 *
 * Approach: dp[i] = max pieces for length i (-1 = impossible).
 *           dp[i] = 1 + max(dp[i-x], dp[i-y], dp[i-z]) over valid options.
 * Time: O(n)   Space: O(n)
 */
public class Q27_MaximizeCutSegments {

    static int maximizeCuts(int n, int x, int y, int z) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int cut : new int[]{x, y, z}) {
                if (i >= cut && dp[i - cut] != -1) dp[i] = Math.max(dp[i], dp[i - cut] + 1);
            }
        }
        return Math.max(dp[n], 0);
    }

    public static void main(String[] args) {
        System.out.println(maximizeCuts(4, 2, 1, 1)); // 4
        System.out.println(maximizeCuts(5, 5, 3, 2)); // 2
    }
}
