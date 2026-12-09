/*
 * Q5. Climbing Stairs  (LeetCode 70)
 * Companies: Intuit
 *
 * Problem : You can climb 1 or 2 steps at a time. How many ways to reach step n?
 * Example : n = 3 -> 3  (1+1+1, 1+2, 2+1),   n = 5 -> 8
 *
 * Approach: ways(n) = ways(n-1) + ways(n-2)  (last move was 1 step or 2 steps).
 *           Same as Fibonacci; keep only the last two values.
 * Time: O(n)   Space: O(1)
 */
public class Q05_ClimbingStairs {

    static int climbStairs(int n) {
        int prev2 = 1, prev1 = 1;          // ways(0) = 1, ways(1) = 1
        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(3)); // 3
        System.out.println(climbStairs(5)); // 8
    }
}
