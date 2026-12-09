import java.util.ArrayList;
import java.util.List;

/*
 * Q2. Combination Sum  (LeetCode 39)
 * Companies: Adobe, Amazon, Microsoft
 *
 * Problem : Find all unique combinations of candidates that sum to target.
 *           A number can be used unlimited times.
 * Example : candidates = [2, 3, 6, 7], target = 7  ->  [[2, 2, 3], [7]]
 *
 * Approach: Backtracking. At index i, either use candidates[i] again (stay at i)
 *           or move to the next index. Stop when the remaining target is 0 or negative.
 * Time: O(2^target) roughly   Space: O(target)
 */
public class Q02_CombinationSum {

    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    static void backtrack(int[] nums, int remaining, int start, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {                       // found a valid combination
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            if (nums[i] > remaining) continue;      // too big, skip
            current.add(nums[i]);                   // choose
            backtrack(nums, remaining - nums[i], i, current, result); // i (not i+1): reuse allowed
            current.remove(current.size() - 1);     // undo
        }
    }

    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2, 3, 6, 7}, 7)); // [[2, 2, 3], [7]]
    }
}
