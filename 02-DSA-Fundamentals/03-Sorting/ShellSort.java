/*
 * Shell Sort
 * Idea : Insertion sort is slow because elements move only one step at a time.
 *        Shell sort first does insertion sort on elements that are `gap` apart
 *        (gap = n/2, n/4, ..., 1), so far-away elements move quickly. The last pass
 *        (gap = 1) is a normal insertion sort on an almost sorted array.
 * Time : depends on the gap sequence; about O(n^1.5) with n/2 gaps, O(n^2) worst
 * Space: O(1)   Stable: No
 */
import java.util.Arrays;

public class ShellSort {

    static void shellSort(int[] numbers) {
        int n = numbers.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // insertion sort, but comparing elements `gap` apart
            for (int i = gap; i < n; i++) {
                int current = numbers[i];
                int j = i;
                while (j >= gap && numbers[j - gap] > current) {
                    numbers[j] = numbers[j - gap];
                    j -= gap;
                }
                numbers[j] = current;
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {23, 12, 1, 8, 34, 54, 2, 3};
        shellSort(numbers);
        System.out.println(Arrays.toString(numbers));   // [1, 2, 3, 8, 12, 23, 34, 54]
    }
}
