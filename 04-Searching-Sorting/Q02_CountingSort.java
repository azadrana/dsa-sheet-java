import java.util.Arrays;

/*
 * Q2. Counting Sort
 * Companies: Samsung, Morgan Stanley, Snapdeal, EPAM Systems
 *
 * Problem : Sort an array of small non-negative integers without comparisons.
 * Example : [1, 4, 1, 2, 7, 5, 2]  ->  [1, 1, 2, 2, 4, 5, 7]
 *
 * Approach: Count how many times each value appears, then rewrite the array
 *           value by value in increasing order.
 * Time: O(n + maxValue)   Space: O(maxValue)
 */
public class Q02_CountingSort {

    static void countingSort(int[] arr) {
        int max = 0;
        for (int num : arr) max = Math.max(max, num);   // size of count array

        int[] count = new int[max + 1];
        for (int num : arr) count[num]++;               // frequency of each value

        int index = 0;
        for (int value = 0; value <= max; value++) {
            while (count[value] > 0) {                  // write value count[value] times
                arr[index++] = value;
                count[value]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 1, 2, 7, 5, 2};
        countingSort(arr);
        System.out.println(Arrays.toString(arr)); // [1, 1, 2, 2, 4, 5, 7]
    }
}
