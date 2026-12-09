/*
 * Q18. Median of Two Sorted Arrays of Different Size  (LeetCode 4)
 * Companies: Amazon, Samsung, Microsoft, Google
 *
 * Problem : Find the median of two sorted arrays in O(log(min(n, m))).
 * Example : [1, 3] and [2]     ->  2.0
 *           [1, 2] and [3, 4]  ->  2.5
 *
 * Approach: Binary search on the SMALLER array to find a partition such that
 *           left part (from both arrays) has half the elements and
 *           every element on the left <= every element on the right.
 *           i.e.  maxLeftA <= minRightB  and  maxLeftB <= minRightA
 * Time: O(log(min(n, m)))   Space: O(1)
 */
public class Q18_MedianOfTwoSortedArrays {

    static double findMedian(int[] a, int[] b) {
        if (a.length > b.length) return findMedian(b, a);    // binary search on smaller array
        int n = a.length, m = b.length;
        int half = (n + m + 1) / 2;                          // size of the left part
        int low = 0, high = n;

        while (low <= high) {
            int cutA = (low + high) / 2;                     // elements taken from a
            int cutB = half - cutA;                          // elements taken from b

            int maxLeftA = (cutA == 0) ? Integer.MIN_VALUE : a[cutA - 1];
            int minRightA = (cutA == n) ? Integer.MAX_VALUE : a[cutA];
            int maxLeftB = (cutB == 0) ? Integer.MIN_VALUE : b[cutB - 1];
            int minRightB = (cutB == m) ? Integer.MAX_VALUE : b[cutB];

            if (maxLeftA <= minRightB && maxLeftB <= minRightA) {          // correct partition
                if ((n + m) % 2 == 1) return Math.max(maxLeftA, maxLeftB); // odd total
                return (Math.max(maxLeftA, maxLeftB) + Math.min(minRightA, minRightB)) / 2.0;
            } else if (maxLeftA > minRightB) {
                high = cutA - 1;                             // took too many from a
            } else {
                low = cutA + 1;                              // took too few from a
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        System.out.println(findMedian(new int[]{1, 3}, new int[]{2}));     // 2.0
        System.out.println(findMedian(new int[]{1, 2}, new int[]{3, 4}));  // 2.5
    }
}
