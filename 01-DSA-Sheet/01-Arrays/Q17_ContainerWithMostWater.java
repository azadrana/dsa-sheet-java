/*
 * Q17. Container With Most Water  (LeetCode 11)
 * Companies: Flipkart, Dunzo
 *
 * Problem : Pick two lines that together with x-axis hold the most water.
 * Example : [1,8,6,2,5,4,8,3,7]  ->  49
 *
 * Approach: Two pointers at both ends. Area = width * shorter height.
 *           Move the pointer with the shorter line (moving the taller one can never help).
 * Time: O(n)   Space: O(1)
 */
public class Q17_ContainerWithMostWater {

    static int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int h = Math.min(height[left], height[right]);   // water level = shorter line
            maxWater = Math.max(maxWater, width * h);

            if (height[left] < height[right]) left++;        // move the shorter line
            else right--;
        }
        return maxWater;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
    }
}
