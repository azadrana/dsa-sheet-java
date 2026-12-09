/*
 * Prefix Sum pattern
 * prefix[i] = sum of the first i elements (prefix[0] = 0).
 * Then the sum of any range [l, r] = prefix[r + 1] - prefix[l]   -> O(1) per query
 * Build O(n). Great for many range-sum queries, subarray sums, 2D matrix sums.
 *
 * numbers: [3, 1, 4, 1, 5]
 * prefix : [0, 3, 4, 8, 9, 14]
 * sum(1..3) = prefix[4] - prefix[1] = 9 - 3 = 6  (1 + 4 + 1)
 */
public class PrefixSum {

    static int[] buildPrefix(int[] numbers) {
        int[] prefix = new int[numbers.length + 1];
        for (int i = 0; i < numbers.length; i++) prefix[i + 1] = prefix[i] + numbers[i];
        return prefix;
    }

    static int rangeSum(int[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    // Pivot index: left sum == right sum
    static int pivotIndex(int[] numbers) {
        int total = 0;
        for (int value : numbers) total += value;
        int leftSum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (leftSum == total - leftSum - numbers[i]) return i;
            leftSum += numbers[i];
        }
        return -1;
    }

    // Difference array: add `value` to every element in [l, r] many times, then rebuild. O(1) per update
    static int[] rangeAdd(int n, int[][] updates) {
        int[] diff = new int[n + 1];
        for (int[] u : updates) {
            diff[u[0]] += u[2];          // start adding here
            diff[u[1] + 1] -= u[2];      // stop after r
        }
        int[] result = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            result[i] = running;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] prefix = buildPrefix(new int[]{3, 1, 4, 1, 5});
        System.out.println(rangeSum(prefix, 1, 3));                     // 6
        System.out.println(rangeSum(prefix, 0, 4));                     // 14
        System.out.println(pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));    // 3
        System.out.println(java.util.Arrays.toString(
                rangeAdd(5, new int[][]{{1, 3, 2}, {2, 4, 3}})));      // [0, 2, 5, 5, 3]
    }
}
