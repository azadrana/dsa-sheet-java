/*
 * Q5. Ceiling in a Sorted Array
 * Companies: TCS
 *
 * Problem : Ceiling of x = smallest element >= x. Return its index (or -1).
 * Example : [1, 2, 8, 10, 10, 12, 19], x = 5  ->  index 2 (value 8)
 *
 * Approach: Binary search. If arr[mid] >= x, it is a candidate; search left for a smaller one.
 * Time: O(log n)   Space: O(1)
 */
public class Q05_CeilingInSortedArray {

    static int ceilIndex(int[] arr, int x) {
        int low = 0, high = arr.length - 1, answer = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= x) {
                answer = mid;          // candidate ceiling
                high = mid - 1;        // look for a smaller one on the left
            } else {
                low = mid + 1;         // too small, go right
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        System.out.println(ceilIndex(arr, 5));  // 2
        System.out.println(ceilIndex(arr, 20)); // -1
    }
}
