/*
 * Q16. House Robber II (houses in a circle)  (LeetCode 213)
 * Companies: -
 *
 * Problem : Houses form a circle, so the first and last are adjacent. Maximize money.
 * Example : [2, 3, 2] -> 3,   [1, 2, 3, 1] -> 4
 *
 * Approach: First and last can't both be robbed. So answer =
 *           max(rob houses 0..n-2, rob houses 1..n-1) using the linear House Robber.
 * Time: O(n)   Space: O(1)
 */
public class Q16_HouseRobberII {

    static int robRange(int[] nums, int start, int end) {
        int prev2 = 0, prev1 = 0;
        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    static int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(robRange(nums, 0, nums.length - 2),   // skip last
                        robRange(nums, 1, nums.length - 1));  // skip first
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{2, 3, 2}));    // 3
        System.out.println(rob(new int[]{1, 2, 3, 1})); // 4
    }
}
