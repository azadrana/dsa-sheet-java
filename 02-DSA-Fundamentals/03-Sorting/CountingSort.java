/*
 * Counting Sort (non-comparison sort)
 * Idea : When values are small integers in a known range [0..k], count how many times
 *        each value appears, then write them back in order.
 * Time : O(n + k)   Space: O(k)   Stable: Yes (with the prefix-sum version below)
 * Use  : ages, marks (0-100), digits, characters. Bad when k is huge (e.g. values up to 10^9).
 */
import java.util.Arrays;

public class CountingSort {

    // Simple version: just counts and rewrites (fine for plain integers).
    static void countingSortSimple(int[] numbers, int maxValue) {
        int[] count = new int[maxValue + 1];
        for (int value : numbers) count[value]++;          // 1. count each value

        int index = 0;
        for (int value = 0; value <= maxValue; value++) {  // 2. write values in order
            while (count[value] > 0) {
                numbers[index++] = value;
                count[value]--;
            }
        }
    }

    // Stable version: prefix sums tell the final position of each value.
    // Needed when sorting records by a key (and inside radix sort).
    static int[] countingSortStable(int[] numbers, int maxValue) {
        int[] count = new int[maxValue + 1];
        for (int value : numbers) count[value]++;

        // count[v] becomes "how many elements are <= v"  -> last position of v
        for (int v = 1; v <= maxValue; v++) count[v] += count[v - 1];

        int[] output = new int[numbers.length];
        // go from right to left so equal values keep their original order (stability)
        for (int i = numbers.length - 1; i >= 0; i--) {
            int value = numbers[i];
            count[value]--;
            output[count[value]] = value;
        }
        return output;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 2, 2, 8, 3, 3, 1};
        countingSortSimple(numbers, 8);
        System.out.println(Arrays.toString(numbers));   // [1, 2, 2, 3, 3, 4, 8]

        int[] stable = countingSortStable(new int[]{1, 4, 1, 2, 7, 5, 2}, 7);
        System.out.println(Arrays.toString(stable));    // [1, 1, 2, 2, 4, 5, 7]
    }
}
