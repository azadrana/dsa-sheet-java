/*
 * Quick Sort (Divide and Conquer)
 * Idea : 1. Pick a PIVOT.
 *        2. Partition: move everything smaller than the pivot to its left and bigger to its right.
 *           Now the pivot is in its FINAL sorted position.
 *        3. Recursively sort the left part and the right part.
 * Partition used here: Lomuto (pivot = last element), the easiest to remember.
 * Time : O(n log n) average, O(n^2) worst (already sorted array + always picking last/first)
 *        -> fix: choose a RANDOM pivot (done below)
 * Space: O(log n) recursion stack on average   Stable: No   In-place: Yes
 * In practice usually faster than merge sort (cache friendly, no extra array).
 */
import java.util.Arrays;
import java.util.Random;

public class QuickSort {

    static Random random = new Random(42);

    static void quickSort(int[] numbers, int low, int high) {
        if (low >= high) return;                        // 0 or 1 element

        int pivotIndex = partition(numbers, low, high);
        quickSort(numbers, low, pivotIndex - 1);        // left of pivot
        quickSort(numbers, pivotIndex + 1, high);       // right of pivot
    }

    // Lomuto partition. Returns the final index of the pivot.
    static int partition(int[] numbers, int low, int high) {
        // random pivot avoids the O(n^2) worst case on sorted input
        int randomIndex = low + random.nextInt(high - low + 1);
        swap(numbers, randomIndex, high);               // move pivot to the end

        int pivot = numbers[high];
        int smallerEnd = low - 1;                       // end of the "< pivot" region
        for (int i = low; i < high; i++) {
            if (numbers[i] < pivot) {
                smallerEnd++;
                swap(numbers, smallerEnd, i);           // grow the smaller region
            }
        }
        swap(numbers, smallerEnd + 1, high);            // place pivot right after smaller region
        return smallerEnd + 1;
    }

    static void swap(int[] numbers, int a, int b) {
        int temp = numbers[a];
        numbers[a] = numbers[b];
        numbers[b] = temp;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 80, 30, 90, 40, 50, 70};
        quickSort(numbers, 0, numbers.length - 1);
        System.out.println(Arrays.toString(numbers));   // [10, 30, 40, 50, 70, 80, 90]

        int[] sorted = {1, 2, 3, 4, 5, 6};              // worst case without random pivot
        quickSort(sorted, 0, sorted.length - 1);
        System.out.println(Arrays.toString(sorted));    // [1, 2, 3, 4, 5, 6]
    }
}
