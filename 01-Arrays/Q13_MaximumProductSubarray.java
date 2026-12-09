/*
 * Q13. Maximum Product Subarray  (LeetCode 152)
 * Companies: Amazon, D-E-Shaw, Microsoft, Morgan Stanley, OYO Rooms, Google
 *
 * Problem : Find the contiguous subarray with the largest product.
 * Example : [2, 3, -2, 4]  ->  6
 *
 * Approach: A negative number turns the smallest product into the largest.
 *           So track both maxProduct and minProduct ending at each index.
 * Time: O(n)   Space: O(1)
 */
public class Q13_MaximumProductSubarray {

    static int maxProduct(int[] nums) {
        int maxEnding = nums[0];   // largest product ending here
        int minEnding = nums[0];   // smallest product ending here
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            if (num < 0) {                       // negative flips max and min
                int temp = maxEnding;
                maxEnding = minEnding;
                minEnding = temp;
            }
            maxEnding = Math.max(num, maxEnding * num); // start new or extend
            minEnding = Math.min(num, minEnding * num);
            result = Math.max(result, maxEnding);       // best so far
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{2, 3, -2, 4}));  // 6
        System.out.println(maxProduct(new int[]{-2, 3, -4}));    // 24
    }
}
