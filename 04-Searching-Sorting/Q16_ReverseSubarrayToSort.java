/*
 * Q16. Check if Reversing a Sub Array Makes the Array Sorted
 * Companies: Amazon
 *
 * Problem : Can we sort the array by reversing exactly one subarray?
 * Example : [1, 2, 5, 4, 3]  ->  Yes   (reverse [5, 4, 3])
 *           [1, 2, 4, 5, 3]  ->  No
 *
 * Approach: Find the first dip (start) and the last dip (end).
 *           Reverse-check: arr[start..end] must be strictly decreasing, and after reversing
 *           it must fit with its neighbours.
 * Time: O(n)   Space: O(1)
 */
public class Q16_ReverseSubarrayToSort {

    static boolean canSortByReversing(int[] arr) {
        int n = arr.length;
        int start = 0;
        while (start < n - 1 && arr[start] <= arr[start + 1]) start++;   // first dip
        if (start == n - 1) return true;                                 // already sorted

        int end = n - 1;
        while (end > 0 && arr[end] >= arr[end - 1]) end--;               // last dip

        for (int i = start; i < end; i++) {
            if (arr[i] < arr[i + 1]) return false;     // middle must be decreasing
        }
        boolean leftOk = (start == 0) || arr[start - 1] <= arr[end];     // fits on left
        boolean rightOk = (end == n - 1) || arr[start] <= arr[end + 1];  // fits on right
        return leftOk && rightOk;
    }

    public static void main(String[] args) {
        System.out.println(canSortByReversing(new int[]{1, 2, 5, 4, 3}) ? "Yes" : "No"); // Yes
        System.out.println(canSortByReversing(new int[]{1, 2, 4, 5, 3}) ? "Yes" : "No"); // No
    }
}
