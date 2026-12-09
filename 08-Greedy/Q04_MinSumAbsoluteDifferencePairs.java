import java.util.Arrays;

/*
 * Q4. Minimum Sum of Absolute Difference of Pairs of Two Arrays
 * Companies: Amazon
 *
 * Problem : Pair each element of a with exactly one element of b so that
 *           sum of |a[i] - b[i]| is minimum.
 * Example : a = [4, 1, 8, 7], b = [2, 3, 6, 5]  ->  6
 *
 * Approach: Sort both arrays and pair elements at the same index
 *           (smallest with smallest, etc.).
 * Time: O(n log n)   Space: O(1)
 */
public class Q04_MinSumAbsoluteDifferencePairs {

    static long findMinSum(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);
        long sum = 0;
        for (int i = 0; i < a.length; i++) sum += Math.abs(a[i] - b[i]);
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(findMinSum(new int[]{4, 1, 8, 7}, new int[]{2, 3, 6, 5})); // 6
    }
}
