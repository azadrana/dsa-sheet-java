/*
 * Q6. Search in Rotated Sorted Array  (LeetCode 33)
 * Companies: Microsoft, Google, Adobe, Amazon, D-E-Shaw, Flipkart, Hike, Intuit, MakeMyTrip, Paytm
 *
 * Problem : A sorted array is rotated at some pivot. Find the index of target, else -1.
 * Example : [4,5,6,7,0,1,2], target = 0  ->  4
 *
 * Approach: Modified Binary Search.
 *           At any mid, at least one half (left or right) is sorted.
 *           Check if the target lies inside the sorted half; if yes go there, else go to the other half.
 * Time: O(log n)   Space: O(1)
 */
public class Q06_SearchInRotatedSortedArray {

    static int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;          // middle index (avoids overflow)
            if (nums[mid] == target) return mid;       // found it

            if (nums[low] <= nums[mid]) {              // left half is sorted
                if (target >= nums[low] && target < nums[mid]) high = mid - 1; // target in left half
                else low = mid + 1;                    // otherwise go right
            } else {                                   // right half is sorted
                if (target > nums[mid] && target <= nums[high]) low = mid + 1; // target in right half
                else high = mid - 1;                   // otherwise go left
            }
        }
        return -1;                                     // target not present
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(search(nums, 0)); // 4
        System.out.println(search(nums, 3)); // -1
    }
}
