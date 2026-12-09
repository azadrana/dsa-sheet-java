/*
 * Q38. Partition Equal Subset Sum (bottom-up DP)
 * Companies: Amazon, Accolite, Traveloka, Adobe
 *
 * Problem : Can the array be split into two subsets of equal sum?
 *           (Memoized recursion version is in Backtracking/Q07.)
 * Example : [1, 5, 11, 5] -> true,   [1, 3, 5] -> false
 *
 * Approach: Total must be even; then it's Subset Sum with target = total / 2
 *           using a 1D boolean array (iterate sums backwards).
 * Time: O(n * sum)   Space: O(sum)
 */
public class Q38_PartitionEqualSubsetSumDP {

    static boolean canPartition(int[] nums) {
        int total = 0;
        for (int x : nums) total += x;
        if (total % 2 == 1) return false;
        int target = total / 2;
        boolean[] can = new boolean[target + 1];
        can[0] = true;
        for (int x : nums) {
            for (int s = target; s >= x; s--) can[s] = can[s] || can[s - x];
        }
        return can[target];
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{1, 5, 11, 5})); // true
        System.out.println(canPartition(new int[]{1, 3, 5}));     // false
    }
}
