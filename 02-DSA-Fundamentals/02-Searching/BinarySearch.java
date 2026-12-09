/*
 * Binary Search
 * Idea : The array is SORTED. Look at the middle element:
 *          - equal to target  -> done
 *          - smaller          -> target can only be on the RIGHT half
 *          - bigger           -> target can only be on the LEFT half
 *        Every step throws away half of the remaining elements.
 * Time : O(log n)   Space: O(1) iterative, O(log n) recursive (call stack)
 */
public class BinarySearch {

    // Iterative version (preferred in interviews: no stack usage).
    static int binarySearch(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {                     // range [left, right] is not empty
            int mid = left + (right - left) / 2;    // same as (left+right)/2 but no int overflow

            if (numbers[mid] == target) {
                return mid;                         // found
            } else if (numbers[mid] < target) {
                left = mid + 1;                     // discard left half including mid
            } else {
                right = mid - 1;                    // discard right half including mid
            }
        }
        return -1;                                  // range became empty -> not present
    }

    // Recursive version: same logic, the range is passed as parameters.
    static int binarySearchRecursive(int[] numbers, int target, int left, int right) {
        if (left > right) return -1;                // base case: empty range

        int mid = left + (right - left) / 2;
        if (numbers[mid] == target) return mid;
        if (numbers[mid] < target) {
            return binarySearchRecursive(numbers, target, mid + 1, right);
        }
        return binarySearchRecursive(numbers, target, left, mid - 1);
    }

    public static void main(String[] args) {
        int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        System.out.println(binarySearch(numbers, 23));    // 5
        System.out.println(binarySearch(numbers, 2));     // 0
        System.out.println(binarySearch(numbers, 91));    // 9
        System.out.println(binarySearch(numbers, 10));    // -1
        System.out.println(binarySearchRecursive(numbers, 72, 0, numbers.length - 1)); // 8
    }
}
