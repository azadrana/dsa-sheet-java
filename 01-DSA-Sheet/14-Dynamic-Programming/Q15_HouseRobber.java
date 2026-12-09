/*
 * Q15. House Robber  (LeetCode 198)
 * Companies: Apple, Uber
 *
 * Problem : Rob houses in a line; you can't rob two adjacent houses. Maximize money.
 * Example : [2, 7, 9, 3, 1]  ->  12   (2 + 9 + 1)
 *
 * Approach: best(i) = max(best(i-1), best(i-2) + nums[i]). Keep only two previous values.
 * Time: O(n)   Space: O(1)
 */
public class Q15_HouseRobber {

    static int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;            // best up to i-2 and i-1
        for (int money : nums) {
            int current = Math.max(prev1, prev2 + money);   // skip or rob this house
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{2, 7, 9, 3, 1})); // 12
        System.out.println(rob(new int[]{1, 2, 3, 1}));    // 4
    }
}
