import java.util.Arrays;

/*
 * Q2. Heap Sort
 * Companies: Adobe
 *
 * Problem : Sort an array using a binary heap.
 * Example : [12, 11, 13, 5, 6, 7]  ->  [5, 6, 7, 11, 12, 13]
 *
 * Approach:
 *   1. Build a max-heap (heapify from the last parent down to index 0).
 *   2. Repeatedly swap the root (maximum) with the last element, shrink the heap,
 *      and heapify the root again.
 *   heapify(i): push arr[i] down until both children are smaller.
 * Time: O(n log n)   Space: O(1)
 */
public class Q02_HeapSort {

    static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);   // build max-heap

        for (int end = n - 1; end > 0; end--) {
            swap(arr, 0, end);          // largest goes to the end
            heapify(arr, end, 0);       // fix heap of the remaining elements
        }
    }

    static void heapify(int[] arr, int size, int i) {
        int largest = i;
        int left = 2 * i + 1, right = 2 * i + 2;
        if (left < size && arr[left] > arr[largest]) largest = left;
        if (right < size && arr[right] > arr[largest]) largest = right;
        if (largest != i) {
            swap(arr, i, largest);      // move bigger child up
            heapify(arr, size, largest);
        }
    }

    static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        heapSort(arr);
        System.out.println(Arrays.toString(arr)); // [5, 6, 7, 11, 12, 13]
    }
}
