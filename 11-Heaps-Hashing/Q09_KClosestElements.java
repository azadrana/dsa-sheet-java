import java.util.ArrayList;
import java.util.List;

/*
 * Q9. Find k Closest Elements to a Given Value  (LeetCode 658)
 * Companies: Amazon, OYO Rooms
 *
 * Problem : Sorted array. Return k elements closest to x, in sorted order
 *           (ties -> smaller element preferred).
 * Example : [1, 2, 3, 4, 5], k = 4, x = 3  ->  [1, 2, 3, 4]
 *
 * Approach: Binary search for the LEFT edge of the answer window [left, left + k).
 *           Compare x - arr[mid] with arr[mid + k] - x: if the right end is closer,
 *           move the window right; otherwise move it left.
 * Time: O(log(n - k) + k)   Space: O(1)
 */
public class Q09_KClosestElements {

    static List<Integer> findClosest(int[] arr, int k, int x) {
        int low = 0, high = arr.length - k;
        while (low < high) {
            int mid = (low + high) / 2;
            if (x - arr[mid] > arr[mid + k] - x) low = mid + 1;   // window should move right
            else high = mid;
        }
        List<Integer> result = new ArrayList<>();
        for (int i = low; i < low + k; i++) result.add(arr[i]);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(findClosest(new int[]{1, 2, 3, 4, 5}, 4, 3));  // [1, 2, 3, 4]
        System.out.println(findClosest(new int[]{1, 2, 3, 4, 5}, 4, -1)); // [1, 2, 3, 4]
    }
}
