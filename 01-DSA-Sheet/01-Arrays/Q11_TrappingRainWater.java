/*
 * Q11. Trapping Rain Water  (LeetCode 42)
 * Companies: Samsung
 *
 * Problem : Given bar heights, find how much rain water can be trapped between bars.
 * Example : [0,1,0,2,1,0,1,3,2,1,2,1]  ->  6
 *
 * Approach: Auxiliary arrays.
 *   leftMax[i]  = tallest bar from 0 to i
 *   rightMax[i] = tallest bar from i to end
 *   Water above bar i = min(leftMax[i], rightMax[i]) - height[i]
 * Time: O(n)   Space: O(n)
 * (Follow-up: the two-pointer version uses O(1) space.)
 */
public class Q11_TrappingRainWater {

    static int trap(int[] height) {
        int n = height.length;
        if (n == 0) return 0;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) leftMax[i] = Math.max(leftMax[i - 1], height[i]);   // fill from left

        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMax[i] = Math.max(rightMax[i + 1], height[i]); // fill from right

        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i]; // water on top of bar i
        }
        return water;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
    }
}
