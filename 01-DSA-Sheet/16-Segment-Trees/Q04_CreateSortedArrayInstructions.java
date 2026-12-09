/*
 * Q4. Create Sorted Array through Instructions  (LeetCode 1649)
 * Companies: Samsung, Accolite
 *
 * Problem : Insert numbers one by one into a sorted container. Cost of inserting x =
 *           min(count of elements < x, count of elements > x). Return total cost mod 1e9+7.
 * Example : [1, 5, 6, 2]  ->  1;    [1, 2, 3, 6, 5, 4]  ->  3
 *
 * Approach: Fenwick Tree (Binary Indexed Tree) over values storing counts.
 *   less    = prefixSum(x - 1)
 *   greater = inserted so far - prefixSum(x)
 *   BIT gives prefix sums and point updates in O(log maxValue).
 * Time: O(n log maxValue)   Space: O(maxValue)
 */
public class Q04_CreateSortedArrayInstructions {

    static int[] bit;

    static void add(int index, int delta) {
        for (; index < bit.length; index += index & -index) bit[index] += delta;   // go up
    }

    static int prefixSum(int index) {
        int sum = 0;
        for (; index > 0; index -= index & -index) sum += bit[index];              // go down
        return sum;
    }

    static int createSortedArray(int[] instructions) {
        int maxValue = 0;
        for (int x : instructions) maxValue = Math.max(maxValue, x);
        bit = new int[maxValue + 1];
        long cost = 0;
        for (int i = 0; i < instructions.length; i++) {
            int x = instructions[i];
            int less = prefixSum(x - 1);
            int greater = i - prefixSum(x);              // i elements inserted before x
            cost += Math.min(less, greater);
            add(x, 1);                                   // insert x
        }
        return (int) (cost % 1_000_000_007L);
    }

    public static void main(String[] args) {
        System.out.println(createSortedArray(new int[]{1, 5, 6, 2}));          // 1
        System.out.println(createSortedArray(new int[]{1, 2, 3, 6, 5, 4}));    // 3
    }
}
