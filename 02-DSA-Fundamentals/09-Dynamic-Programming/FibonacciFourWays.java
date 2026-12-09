/*
 * DP Introduction: Fibonacci in 4 ways (the path from recursion to DP)
 * fib(n) = fib(n-1) + fib(n-2), fib(0) = 0, fib(1) = 1
 *
 * 1. Plain recursion      : O(2^n) time  -> recomputes the same values again and again
 * 2. Memoization (top-down): O(n) time, O(n) space -> cache each answer the first time
 * 3. Tabulation (bottom-up): O(n) time, O(n) space -> fill a table from small to big
 * 4. Space optimized       : O(n) time, O(1) space -> only the last two values are needed
 *
 *                 fib(5)
 *              /          \
 *          fib(4)         fib(3)      <- fib(3) is computed twice,
 *          /    \         /    \         fib(2) three times...
 *      fib(3)  fib(2)  fib(2) fib(1)     = OVERLAPPING SUB-PROBLEMS -> use DP
 */
import java.util.Arrays;

public class FibonacciFourWays {

    // 1. Plain recursion
    static long fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    // 2. Memoization: same recursion + a cache
    static long fibMemo(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];                       // already solved
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);   // solve once, store
        return memo[n];
    }

    // 3. Tabulation: dp[i] = answer for i, built from the base cases upward
    static long fibTable(int n) {
        if (n <= 1) return n;
        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // 4. Space optimized: keep only the previous two numbers
    static long fibOptimized(int n) {
        if (n <= 1) return n;
        long previous2 = 0, previous1 = 1;
        for (int i = 2; i <= n; i++) {
            long current = previous1 + previous2;
            previous2 = previous1;
            previous1 = current;
        }
        return previous1;
    }

    public static void main(String[] args) {
        System.out.println(fibRecursive(10));                  // 55

        long[] memo = new long[51];
        Arrays.fill(memo, -1);
        System.out.println(fibMemo(50, memo));                 // 12586269025 (instant)
        System.out.println(fibTable(50));                      // 12586269025
        System.out.println(fibOptimized(50));                  // 12586269025
        // fibRecursive(50) would make about 40 billion calls. Don't try it!
    }
}
