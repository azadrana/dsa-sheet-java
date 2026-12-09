/*
 * Cyclic Sort (interview pattern)
 * When to use: the array contains numbers in the range 1..n (or 0..n).
 * Idea : The number `x` belongs at index x-1. Keep swapping the current number into its
 *        correct index until the current position holds the right number, then move on.
 * Time : O(n) (every swap puts at least one number in its final place)   Space: O(1)
 * Solves: missing number, find duplicate, all missing numbers, first missing positive.
 */
import java.util.*;

public class CyclicSort {

    static void cyclicSort(int[] numbers) {
        int i = 0;
        while (i < numbers.length) {
            int correctIndex = numbers[i] - 1;            // where numbers[i] should be
            if (numbers[i] != numbers[correctIndex]) {
                int temp = numbers[i];                    // send it home
                numbers[i] = numbers[correctIndex];
                numbers[correctIndex] = temp;
            } else {
                i++;                                      // already correct (or duplicate)
            }
        }
    }

    // Pattern use: numbers 1..n with some duplicates -> which numbers are missing?
    static List<Integer> findMissingNumbers(int[] numbers) {
        cyclicSort(numbers);
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] != i + 1) missing.add(i + 1);  // wrong number sits here
        }
        return missing;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 1, 5, 4, 2};
        cyclicSort(numbers);
        System.out.println(Arrays.toString(numbers));                         // [1, 2, 3, 4, 5]
        System.out.println(findMissingNumbers(new int[]{4, 3, 2, 7, 8, 2, 3, 1})); // [5, 6]
    }
}
