/*
 * Q20. Find the Smallest Positive Missing Number  (LeetCode 41)
 * Companies: Accolite, Amazon, Samsung, Snapdeal
 *
 * Problem : Smallest positive integer not present in the array. O(n) time, O(1) space.
 * Example : [3, 4, -1, 1] -> 2,   [1, 2, 0] -> 3
 *
 * Approach: Cyclic placement: put every value v (1 <= v <= n) at index v - 1 by swapping.
 *           Then the first index i where arr[i] != i + 1 gives the answer i + 1.
 * Time: O(n)   Space: O(1)
 */
public class Q20_SmallestMissingPositive {

    static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            // keep swapping until the current value is out of range or already in place
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int correct = nums[i] - 1;
                int temp = nums[i]; nums[i] = nums[correct]; nums[correct] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;     // first wrong place
        }
        return n + 1;                               // 1..n all present
    }

    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{3, 4, -1, 1})); // 2
        System.out.println(firstMissingPositive(new int[]{1, 2, 0}));     // 3
    }
}
