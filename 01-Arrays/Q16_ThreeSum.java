import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q16. 3Sum  (LeetCode 15)
 * Companies: Adobe, Amazon, Microsoft, Morgan Stanley, Samsung, Snapdeal, Times Internet
 *
 * Problem : Find all unique triplets [a, b, c] such that a + b + c = 0.
 * Example : [-1, 0, 1, 2, -1, -4]  ->  [[-1, -1, 2], [-1, 0, 1]]
 *
 * Approach: Sort the array. Fix one number, then use two pointers to find the other two.
 *           Skip duplicates so that each triplet appears only once.
 * Time: O(n^2)   Space: O(1) extra
 */
public class Q16_ThreeSum {

    static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;   // skip duplicate first number
            int left = i + 1, right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;    // skip duplicates
                    while (left < right && nums[right] == nums[right - 1]) right--; // skip duplicates
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;                                   // need a bigger sum
                } else {
                    right--;                                  // need a smaller sum
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(threeSum(new int[]{-1, 0, 1, 2, -1, -4})); // [[-1, -1, 2], [-1, 0, 1]]
    }
}
