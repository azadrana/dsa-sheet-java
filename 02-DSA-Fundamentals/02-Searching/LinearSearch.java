/*
 * Linear Search
 * Idea : Check every element one by one from left to right until you find the target.
 * Works: on ANY array (sorted or unsorted).
 * Time : O(n) worst/average, O(1) best (target at index 0)   Space: O(1)
 */
public class LinearSearch {

    // Returns the index of target, or -1 if it is not present.
    static int linearSearch(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {   // visit every index
            if (numbers[i] == target) {               // found it
                return i;
            }
        }
        return -1;                                    // checked everything, not found
    }

    // Variation: count how many times target appears (still one pass).
    static int countOccurrences(int[] numbers, int target) {
        int count = 0;
        for (int value : numbers) {
            if (value == target) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {7, 3, 9, 3, 1};
        System.out.println(linearSearch(numbers, 9));      // 2
        System.out.println(linearSearch(numbers, 5));      // -1
        System.out.println(countOccurrences(numbers, 3));  // 2
    }
}
