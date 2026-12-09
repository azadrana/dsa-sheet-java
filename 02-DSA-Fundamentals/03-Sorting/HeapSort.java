/*
 * Heap Sort
 * Idea : 1. Build a MAX-HEAP from the array (largest element at index 0).
 *        2. Swap the root (max) with the last element -> max is now in its final place.
 *        3. Shrink the heap by one and "heapify" the root down to restore the heap.
 *        4. Repeat.
 * Heap in an array: children of index i are 2i+1 and 2i+2, parent is (i-1)/2.
 * Time : O(n log n) in ALL cases   Space: O(1)   Stable: No
 * Plus : guaranteed n log n with no extra memory.
 */
import java.util.Arrays;

public class HeapSort {

    static void heapSort(int[] numbers) {
        int n = numbers.length;

        // 1. Build max-heap: heapify every non-leaf node, from the last one up to the root
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(numbers, n, i);
        }

        // 2. Move the current max to the end, then fix the smaller heap
        for (int end = n - 1; end > 0; end--) {
            int temp = numbers[0];
            numbers[0] = numbers[end];
            numbers[end] = temp;
            heapify(numbers, end, 0);      // heap size is now `end`
        }
    }

    // Push numbers[index] down until both children are smaller (heap of size `size`).
    static void heapify(int[] numbers, int size, int index) {
        int largest = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        if (leftChild < size && numbers[leftChild] > numbers[largest]) largest = leftChild;
        if (rightChild < size && numbers[rightChild] > numbers[largest]) largest = rightChild;

        if (largest != index) {                     // a child is bigger -> swap and continue down
            int temp = numbers[index];
            numbers[index] = numbers[largest];
            numbers[largest] = temp;
            heapify(numbers, size, largest);
        }
    }

    public static void main(String[] args) {
        int[] numbers = {12, 11, 13, 5, 6, 7};
        heapSort(numbers);
        System.out.println(Arrays.toString(numbers));   // [5, 6, 7, 11, 12, 13]
    }
}
