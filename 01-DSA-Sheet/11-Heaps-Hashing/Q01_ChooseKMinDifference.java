import java.util.Arrays;

/*
 * Q1. Choose k Array Elements such that Difference of Maximum and Minimum is Minimized
 *
 * Problem : Pick k elements so that (max - min) of the chosen ones is as small as possible.
 * Example : [10, 100, 300, 200, 1000, 20, 30], k = 3  ->  20   (10, 20, 30)
 *
 * Approach: Sort. The best k elements are consecutive in sorted order.
 *           Check every window of size k.
 * Time: O(n log n)   Space: O(1)
 */
public class Q01_ChooseKMinDifference {

    static int minDiff(int[] arr, int k) {
        Arrays.sort(arr);
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + k - 1 < arr.length; i++) {
            best = Math.min(best, arr[i + k - 1] - arr[i]);   // window max - window min
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(minDiff(new int[]{10, 100, 300, 200, 1000, 20, 30}, 3)); // 20
    }
}
