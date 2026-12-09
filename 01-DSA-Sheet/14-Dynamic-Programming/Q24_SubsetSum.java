/*
 * Q24. Subset Sum Problem
 * Companies: Amazon, Google
 *
 * Problem : Is there a subset with sum exactly equal to target?
 * Example : [3, 34, 4, 12, 5, 2], target = 9  ->  true  (4 + 5)
 *
 * Approach: possible[s] = can we make sum s with items seen so far.
 *           For each number, go s from target down to num:
 *           possible[s] = possible[s] || possible[s - num].
 * Time: O(n * target)   Space: O(target)
 */
public class Q24_SubsetSum {

    static boolean isSubsetSum(int[] arr, int target) {
        boolean[] possible = new boolean[target + 1];
        possible[0] = true;                              // empty subset
        for (int num : arr) {
            for (int s = target; s >= num; s--) {        // backwards: each number once
                if (possible[s - num]) possible[s] = true;
            }
        }
        return possible[target];
    }

    public static void main(String[] args) {
        System.out.println(isSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9));  // true
        System.out.println(isSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 30)); // false
    }
}
