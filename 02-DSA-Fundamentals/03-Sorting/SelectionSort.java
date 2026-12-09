/*
 * Selection Sort
 * Idea : Find the SMALLEST element in the unsorted part and swap it to the front.
 *        Repeat for the remaining part.
 * Time : O(n^2) in ALL cases (it always scans the rest)   Space: O(1)
 * Stable: No (the long swap can jump over equal elements)
 * Plus : at most n-1 swaps -> good when writing to memory is expensive.
 */
import java.util.Arrays;

public class SelectionSort {

    static void selectionSort(int[] numbers) {
        int n = numbers.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;                          // assume first unsorted is smallest
            for (int j = i + 1; j < n; j++) {
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;                      // found a smaller one
                }
            }
            int temp = numbers[i];                     // put the smallest at position i
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
            System.out.println("step " + (i + 1) + ": " + Arrays.toString(numbers));
        }
    }

    public static void main(String[] args) {
        selectionSort(new int[]{64, 25, 12, 22, 11});
        // step 1: [11, 25, 12, 22, 64]
        // step 2: [11, 12, 25, 22, 64]
        // step 3: [11, 12, 22, 25, 64]
        // step 4: [11, 12, 22, 25, 64]
    }
}
