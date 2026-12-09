/*
 * Q15. Find Pair with Given Sum in a Sorted & Rotated Array
 * Companies: Microsoft, Google, Apple
 *
 * Problem : Check if there is a pair whose sum equals x in a sorted & rotated array.
 * Example : [11, 15, 6, 8, 9, 10], x = 16  ->  true  (6 + 10)
 *
 * Approach: Find the pivot (largest element). Smallest element is next to it.
 *           Use two pointers like a normal sorted array, but move them circularly.
 * Time: O(n)   Space: O(1)
 */
public class Q15_PairSumInSortedRotatedArray {

    static boolean pairInSortedRotated(int[] arr, int x) {
        int n = arr.length;
        int pivot = 0;                                   // index of largest element
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) { pivot = i; break; }
            pivot = n - 1;                               // array not rotated
        }

        int left = (pivot + 1) % n;                      // smallest element
        int right = pivot;                               // largest element

        while (left != right) {
            int sum = arr[left] + arr[right];
            if (sum == x) return true;                   // pair found
            if (sum < x) left = (left + 1) % n;          // need bigger sum
            else right = (right - 1 + n) % n;            // need smaller sum
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {11, 15, 6, 8, 9, 10};
        System.out.println(pairInSortedRotated(arr, 16)); // true
        System.out.println(pairInSortedRotated(arr, 45)); // false
    }
}
