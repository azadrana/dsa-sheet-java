import java.util.Arrays;

/*
 * Q13. Radix Sort
 * Companies: Amazon, Microsoft
 *
 * Problem : Sort non-negative integers digit by digit.
 * Example : [170, 45, 75, 90, 802, 24, 2, 66]  ->  [2, 24, 45, 66, 75, 90, 170, 802]
 *
 * Approach: For each digit place (1s, 10s, 100s, ...) do a STABLE counting sort on
 *           that digit. After the last digit, the array is sorted.
 * Time: O(d * (n + 10))  d = number of digits   Space: O(n)
 */
public class Q13_RadixSort {

    static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        for (int place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(arr, place);         // sort by current digit
        }
    }

    static void countingSortByDigit(int[] arr, int place) {
        int[] output = new int[arr.length];
        int[] count = new int[10];

        for (int num : arr) count[(num / place) % 10]++;          // count each digit
        for (int d = 1; d < 10; d++) count[d] += count[d - 1];    // positions (prefix sum)
        for (int i = arr.length - 1; i >= 0; i--) {               // go backwards for stability
            int digit = (arr[i] / place) % 10;
            output[--count[digit]] = arr[i];
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void main(String[] args) {
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        radixSort(arr);
        System.out.println(Arrays.toString(arr)); // [2, 24, 45, 66, 75, 90, 170, 802]
    }
}
