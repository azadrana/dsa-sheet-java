import java.util.Arrays;

/*
 * Q7. Next Permutation  (LeetCode 31)
 * Companies: Uber, Goldman Sachs, Adobe
 *
 * Problem : Rearrange numbers into the next lexicographically greater permutation.
 *           If not possible (already the largest), make it the smallest (sorted ascending).
 * Example : [1, 2, 3] -> [1, 3, 2]      [3, 2, 1] -> [1, 2, 3]
 *
 * Approach:
 *   1. From the right, find the first index i where nums[i] < nums[i+1]  (the "dip").
 *   2. If found, from the right find the first nums[j] > nums[i] and swap them.
 *   3. Reverse the part after index i (it is in descending order, make it ascending).
 * Time: O(n)   Space: O(1)
 */
public class Q07_NextPermutation {

    static void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;   // step 1: find the dip

        if (i >= 0) {                                    // dip exists
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) j--;              // step 2: find just-bigger element
            swap(nums, i, j);
        }
        reverse(nums, i + 1, nums.length - 1);           // step 3: reverse the suffix
    }

    static void swap(int[] a, int i, int j) {
        int temp = a[i]; a[i] = a[j]; a[j] = temp;
    }

    static void reverse(int[] a, int left, int right) {
        while (left < right) swap(a, left++, right--);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        nextPermutation(a);
        System.out.println(Arrays.toString(a)); // [1, 3, 2]
        int[] b = {3, 2, 1};
        nextPermutation(b);
        System.out.println(Arrays.toString(b)); // [1, 2, 3]
    }
}
