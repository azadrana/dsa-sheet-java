/*
 * Q1. Range Sum Query - Immutable  (LeetCode 303)
 * Companies: -
 *
 * Problem : Array never changes. Answer many queries sum(left..right).
 * Example : [-2, 0, 3, -5, 2, -1]: sum(0,2) = 1, sum(2,5) = -1, sum(0,5) = -3
 *
 * Approach: Prefix sums (no segment tree needed when there are no updates).
 *           prefix[i] = sum of first i elements. sum(l..r) = prefix[r+1] - prefix[l].
 * Time: O(n) build, O(1) per query   Space: O(n)
 */
public class Q01_RangeSumQueryImmutable {

    static long[] prefix;

    static void build(int[] nums) {
        prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
    }

    static long sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {
        build(new int[]{-2, 0, 3, -5, 2, -1});
        System.out.println(sumRange(0, 2)); // 1
        System.out.println(sumRange(2, 5)); // -1
        System.out.println(sumRange(0, 5)); // -3
    }
}
