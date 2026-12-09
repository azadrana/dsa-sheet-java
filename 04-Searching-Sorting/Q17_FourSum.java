import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q17. Find Four Elements that Sum to a Given Value (4Sum)  (LeetCode 18)
 * Companies: Adobe, Amazon, Google, Microsoft, OYO Rooms
 *
 * Problem : Find all unique quadruplets that sum to target.
 * Example : [1, 0, -1, 0, -2, 2], target = 0  ->  [[-2,-1,1,2], [-2,0,0,2], [-1,0,0,1]]
 *
 * Approach: Sort. Fix two numbers with two loops, find the other two with two pointers.
 *           Skip duplicates at every level. Use long for the sum to avoid overflow.
 * Time: O(n^3)   Space: O(1) extra
 */
public class Q17_FourSum {

    static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;          // skip duplicate
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;  // skip duplicate
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0));
    }
}
