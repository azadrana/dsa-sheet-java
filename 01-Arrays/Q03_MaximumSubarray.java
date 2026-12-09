/*
 * Q3. Maximum Subarray  (LeetCode 53)
 * Companies: Microsoft, Facebook
 *
 * Problem : Find the contiguous subarray with the largest sum.
 * Example : [-2,1,-3,4,-1,2,1,-5,4]  ->  6   (subarray [4,-1,2,1])
 *
 * Approach: Kadane's Algorithm.
 *           Keep a running sum. If the running sum becomes negative, it can only
 *           hurt future subarrays, so reset it to 0. Track the best sum seen.
 * Time: O(n)   Space: O(1)
 */
public class Q03_MaximumSubarray {

    static int maxSubArray(int[] nums) {
        int currentSum = 0;                   // sum of the current subarray
        int maxSum = nums[0];                 // best answer so far

        for (int num : nums) {
            currentSum += num;                // extend the current subarray
            maxSum = Math.max(maxSum, currentSum); // update the best answer
            if (currentSum < 0) currentSum = 0;    // negative sum -> start fresh
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums)); // 6
    }
}
