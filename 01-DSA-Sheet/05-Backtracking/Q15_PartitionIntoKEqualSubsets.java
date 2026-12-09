/*
 * Q15. Partition of a Set into K Subsets with Equal Sum  (LeetCode 698)
 * Companies: Amazon
 *
 * Problem : Can the array be divided into k subsets, all having the same sum?
 * Example : [2, 1, 4, 5, 3, 3], k = 3  ->  true   ({2,4}, {1,5}, {3,3})
 *
 * Approach: target = total / k. Backtracking: fill one bucket at a time.
 *   Pick unused numbers until the bucket reaches target, then start the next bucket.
 *   When k-1 buckets are full, the last one is automatically full.
 * Time: O(k * 2^n)   Space: O(n)
 */
public class Q15_PartitionIntoKEqualSubsets {

    static boolean canPartition(int[] nums, int k) {
        int total = 0;
        for (int num : nums) total += num;
        if (total % k != 0) return false;                    // can't divide equally
        return fill(nums, new boolean[nums.length], 0, k, 0, total / k);
    }

    static boolean fill(int[] nums, boolean[] used, int start, int bucketsLeft, int currentSum, int target) {
        if (bucketsLeft == 1) return true;                    // last bucket gets the rest
        if (currentSum == target) {                           // this bucket is full
            return fill(nums, used, 0, bucketsLeft - 1, 0, target);
        }
        for (int i = start; i < nums.length; i++) {
            if (used[i] || currentSum + nums[i] > target) continue;
            used[i] = true;                                   // put nums[i] in bucket
            if (fill(nums, used, i + 1, bucketsLeft, currentSum + nums[i], target)) return true;
            used[i] = false;                                  // take it out
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{2, 1, 4, 5, 3, 3}, 3)); // true
        System.out.println(canPartition(new int[]{2, 1, 5, 5, 6}, 3));    // false
    }
}
