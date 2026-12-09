/*
 * Q5. Count of Range Sum  (LeetCode 327)
 * Companies: Walmart
 *
 * Problem : Count subarrays whose sum lies in [lower, upper].
 * Example : [-2, 5, -1], lower = -2, upper = 2  ->  3   ([-2], [-1], [-2, 5, -1])
 *
 * Approach: Prefix sums P. Need pairs i < j with lower <= P[j] - P[i] <= upper.
 *           Merge sort on P: while both halves are sorted, for each i in the left half
 *           move two pointers in the right half to count j with P[j] in
 *           [P[i] + lower, P[i] + upper]. Then merge normally.
 * Time: O(n log n)   Space: O(n)
 */
public class Q05_CountOfRangeSum {

    static int lower, upper;

    static int countRangeSum(int[] nums, int lo, int hi) {
        lower = lo;
        upper = hi;
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        return mergeCount(prefix, 0, prefix.length - 1);
    }

    static int mergeCount(long[] p, int left, int right) {
        if (left >= right) return 0;
        int mid = (left + right) / 2;
        int count = mergeCount(p, left, mid) + mergeCount(p, mid + 1, right);

        int low = mid + 1, high = mid + 1;
        for (int i = left; i <= mid; i++) {                       // count valid j for each i
            while (low <= right && p[low] - p[i] < lower) low++;
            while (high <= right && p[high] - p[i] <= upper) high++;
            count += high - low;
        }

        long[] merged = new long[right - left + 1];               // standard merge
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) merged[k++] = (p[i] <= p[j]) ? p[i++] : p[j++];
        while (i <= mid) merged[k++] = p[i++];
        while (j <= right) merged[k++] = p[j++];
        System.arraycopy(merged, 0, p, left, merged.length);
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countRangeSum(new int[]{-2, 5, -1}, -2, 2)); // 3
        System.out.println(countRangeSum(new int[]{0}, 0, 0));          // 1
    }
}
