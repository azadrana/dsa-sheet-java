/*
 * Bubble Sort
 * Idea : Compare neighbours and swap if they are in the wrong order.
 *        After pass 1 the LARGEST element has "bubbled" to the end,
 *        after pass 2 the second largest is in place, and so on.
 * Optimization: if a whole pass makes no swap, the array is already sorted -> stop.
 * Time : O(n^2) worst/average, O(n) best (already sorted, with the optimization)
 * Space: O(1)   Stable: Yes   In-place: Yes
 */
import java.util.Arrays;

public class BubbleSort {

    static void bubbleSort(int[] numbers) {
        int n = numbers.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            // last `pass` elements are already in their final place, skip them
            for (int i = 0; i < n - 1 - pass; i++) {
                if (numbers[i] > numbers[i + 1]) {      // wrong order
                    int temp = numbers[i];              // swap neighbours
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                    swapped = true;
                }
            }
            System.out.println("after pass " + (pass + 1) + ": " + Arrays.toString(numbers));
            if (!swapped) break;                        // no swaps -> sorted
        }
    }

    public static void main(String[] args) {
        int[] numbers = {5, 1, 4, 2, 8};
        bubbleSort(numbers);
        // after pass 1: [1, 4, 2, 5, 8]
        // after pass 2: [1, 2, 4, 5, 8]
        // after pass 3: [1, 2, 4, 5, 8]   (no swap -> stop early)
    }
}
