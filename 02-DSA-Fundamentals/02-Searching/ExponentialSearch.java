/*
 * Exponential Search
 * Idea : Find a range where the target can be by doubling the index: 1, 2, 4, 8, ...
 *        until arr[index] >= target. Then binary search inside [index/2, index].
 * Use  : Unbounded / infinite sorted arrays (you don't know the size), or when the
 *        target is near the beginning.
 * Time : O(log i) where i is the target's position   Space: O(1)
 */
public class ExponentialSearch {

    static int exponentialSearch(int[] numbers, int target) {
        int n = numbers.length;
        if (n == 0) return -1;
        if (numbers[0] == target) return 0;

        // 1. Double the bound until we pass the target or the end
        int bound = 1;
        while (bound < n && numbers[bound] < target) {
            bound *= 2;
        }

        // 2. Normal binary search between bound/2 and min(bound, n-1)
        int left = bound / 2;
        int right = Math.min(bound, n - 1);
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) return mid;
            if (numbers[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 3, 4, 10, 40, 55, 60, 70, 80, 95};
        System.out.println(exponentialSearch(numbers, 10));   // 3
        System.out.println(exponentialSearch(numbers, 95));   // 9
        System.out.println(exponentialSearch(numbers, 5));    // -1
    }
}
