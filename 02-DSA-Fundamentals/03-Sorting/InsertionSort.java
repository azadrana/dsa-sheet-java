/*
 * Insertion Sort
 * Idea : Like sorting playing cards in your hand. Take the next card and slide it left
 *        until it sits in the right place among the already-sorted cards.
 * Time : O(n^2) worst (reverse sorted), O(n) best (already sorted)   Space: O(1)
 * Stable: Yes
 * Plus : very fast for SMALL or NEARLY SORTED arrays. Java's sort uses it for tiny ranges.
 */
import java.util.Arrays;

public class InsertionSort {

    static void insertionSort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int current = numbers[i];         // the card we are inserting
            int j = i - 1;
            // shift bigger elements one place right to make room
            while (j >= 0 && numbers[j] > current) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = current;         // drop the card into the gap
            System.out.println("insert " + current + ": " + Arrays.toString(numbers));
        }
    }

    public static void main(String[] args) {
        insertionSort(new int[]{12, 11, 13, 5, 6});
        // insert 11: [11, 12, 13, 5, 6]
        // insert 13: [11, 12, 13, 5, 6]
        // insert 5:  [5, 11, 12, 13, 6]
        // insert 6:  [5, 6, 11, 12, 13]
    }
}
