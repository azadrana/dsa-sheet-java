/*
 * Q7. Partition Equal Subset Sum  (LeetCode 416)
 * Companies: Amazon, Adobe, Accolite, Traveloka
 *
 * Problem : Can the array be split into two subsets with equal sum?
 * Example : [1, 5, 11, 5]  ->  true   ([1, 5, 5] and [11])
 *
 * Approach: If total is odd -> false. Otherwise find a subset with sum = total / 2.
 *           Recursion (include / exclude each number) + memoization so each
 *           (index, remaining) state is solved only once.
 *           (Bottom-up DP version is in the DP folder.)
 * Time: O(n * sum)   Space: O(n * sum)
 */
public class Q07_PartitionEqualSubsetSum {

    static Boolean[][] memo;

    static boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) total += num;
        if (total % 2 != 0) return false;            // odd sum can't be halved
        memo = new Boolean[nums.length][total / 2 + 1];
        return canMake(nums, 0, total / 2);
    }

    static boolean canMake(int[] nums, int index, int remaining) {
        if (remaining == 0) return true;             // subset found
        if (index == nums.length || remaining < 0) return false;
        if (memo[index][remaining] != null) return memo[index][remaining];

        boolean result = canMake(nums, index + 1, remaining - nums[index])  // include
                      || canMake(nums, index + 1, remaining);               // exclude
        memo[index][remaining] = result;
        return result;
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{1, 5, 11, 5})); // true
        System.out.println(canPartition(new int[]{1, 2, 3, 5}));  // false
    }
}
