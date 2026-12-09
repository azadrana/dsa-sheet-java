/*
 * Radix Sort (LSD - least significant digit first)
 * Idea : Sort the numbers digit by digit: first by the ones digit, then tens, then hundreds...
 *        Each digit pass uses a STABLE counting sort (digits are only 0-9), so the
 *        order from earlier passes is kept.
 * Time : O(d * (n + 10)) where d = number of digits of the max value   Space: O(n)
 * Stable: Yes. Works for non-negative integers (handle negatives separately).
 */
import java.util.Arrays;

public class RadixSort {

    static void radixSort(int[] numbers) {
        int max = Arrays.stream(numbers).max().orElse(0);
        // place = 1, 10, 100, ... while the max still has a digit at this place
        for (int place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(numbers, place);
            System.out.println("by digit place " + place + ": " + Arrays.toString(numbers));
        }
    }

    static void countingSortByDigit(int[] numbers, int place) {
        int[] count = new int[10];
        for (int value : numbers) count[(value / place) % 10]++;   // count each digit
        for (int d = 1; d < 10; d++) count[d] += count[d - 1];     // prefix sums -> positions

        int[] output = new int[numbers.length];
        for (int i = numbers.length - 1; i >= 0; i--) {             // right to left = stable
            int digit = (numbers[i] / place) % 10;
            output[--count[digit]] = numbers[i];
        }
        System.arraycopy(output, 0, numbers, 0, numbers.length);
    }

    public static void main(String[] args) {
        radixSort(new int[]{170, 45, 75, 90, 802, 24, 2, 66});
        // by digit place 1:   [170, 90, 802, 2, 24, 45, 75, 66]
        // by digit place 10:  [802, 2, 24, 45, 66, 170, 75, 90]
        // by digit place 100: [2, 24, 45, 66, 75, 90, 170, 802]
    }
}
