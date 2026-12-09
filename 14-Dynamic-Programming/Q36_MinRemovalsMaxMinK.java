import java.util.Arrays;

/*
 * Q36. Minimum Removals from Array to make (max - min) <= K
 * Companies: Amazon
 *
 * Problem : Remove the fewest elements so that max - min of the rest is <= k.
 * Example : [1, 3, 4, 9, 10, 11, 12, 17, 20], k = 4  ->  5   (keep 9, 10, 11, 12)
 *
 * Approach: Sort. Keep the LONGEST window [i, j] with arr[j] - arr[i] <= k (two pointers).
 *           Answer = n - longest window.
 * Time: O(n log n)   Space: O(1)
 */
public class Q36_MinRemovalsMaxMinK {

    static int minRemovals(int[] arr, int k) {
        Arrays.sort(arr);
        int n = arr.length, longest = 0, i = 0;
        for (int j = 0; j < n; j++) {
            while (arr[j] - arr[i] > k) i++;          // shrink until valid
            longest = Math.max(longest, j - i + 1);
        }
        return n - longest;
    }

    public static void main(String[] args) {
        System.out.println(minRemovals(new int[]{1, 3, 4, 9, 10, 11, 12, 17, 20}, 4)); // 5
        System.out.println(minRemovals(new int[]{1, 5, 6, 2, 8}, 2));                  // 3
    }
}
