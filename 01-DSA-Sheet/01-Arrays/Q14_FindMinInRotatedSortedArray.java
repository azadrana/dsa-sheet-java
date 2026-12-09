/*
 * Q14. Find Minimum in Rotated Sorted Array  (LeetCode 153)
 * Companies: Adobe, Amazon, Microsoft, Morgan Stanley, Samsung, Snapdeal, Times Internet
 *
 * Problem : Find the minimum element in a rotated sorted array (all unique).
 * Example : [3, 4, 5, 1, 2]  ->  1
 *
 * Approach: Binary Search. Compare mid with the last element (high).
 *           If nums[mid] > nums[high], minimum is on the right side, else it is mid or on the left.
 * Time: O(log n)   Space: O(1)
 */
public class Q14_FindMinInRotatedSortedArray {

    static int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) low = mid + 1; // min is right of mid
            else high = mid;                           // mid could be the min
        }
        return nums[low];                              // low == high -> minimum
    }

    public static void main(String[] args) {
        System.out.println(findMin(new int[]{3, 4, 5, 1, 2}));       // 1
        System.out.println(findMin(new int[]{4, 5, 6, 7, 0, 1, 2})); // 0
    }
}
