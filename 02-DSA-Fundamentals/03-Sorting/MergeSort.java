/*
 * Merge Sort (Divide and Conquer)
 * Idea : 1. Divide the array into two halves.
 *        2. Sort each half recursively.
 *        3. Merge the two sorted halves (two pointers, pick the smaller each time).
 *
 *            [38 27 43 3 9 82 10]
 *           /                    \
 *      [38 27 43 3]          [9 82 10]
 *       /      \              /     \
 *   [38 27]  [43 3]       [9 82]   [10]
 *     ...  merge back up  ...
 *            [3 9 10 27 38 43 82]
 *
 * Time : O(n log n) in ALL cases (log n levels, O(n) merge work per level)
 * Space: O(n) for the temporary array   Stable: Yes
 * Used for: sorting linked lists, external sorting, counting inversions.
 */
import java.util.Arrays;

public class MergeSort {

    static void mergeSort(int[] numbers, int left, int right) {
        if (left >= right) return;                 // 0 or 1 element: already sorted

        int mid = left + (right - left) / 2;
        mergeSort(numbers, left, mid);             // sort left half
        mergeSort(numbers, mid + 1, right);        // sort right half
        merge(numbers, left, mid, right);          // combine
    }

    // Merge two sorted parts: [left..mid] and [mid+1..right]
    static void merge(int[] numbers, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;        // pointer in left part
        int j = mid + 1;     // pointer in right part
        int k = 0;           // pointer in temp

        while (i <= mid && j <= right) {
            // "<=" keeps equal elements in original order -> stable
            if (numbers[i] <= numbers[j]) temp[k++] = numbers[i++];
            else temp[k++] = numbers[j++];
        }
        while (i <= mid) temp[k++] = numbers[i++];      // leftovers from left part
        while (j <= right) temp[k++] = numbers[j++];    // leftovers from right part

        // copy back into the original array
        for (int index = 0; index < temp.length; index++) {
            numbers[left + index] = temp[index];
        }
    }

    public static void main(String[] args) {
        int[] numbers = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(numbers, 0, numbers.length - 1);
        System.out.println(Arrays.toString(numbers));   // [3, 9, 10, 27, 38, 43, 82]
    }
}
