import java.util.Arrays;

/*
 * Q15. Lexicographically Smallest Array after at most K Consecutive Swaps
 * Companies: Amazon
 *
 * Problem : You may swap ADJACENT elements at most k times. Make the array as small as
 *           possible lexicographically.
 * Example : [7, 6, 9, 2, 1], k = 3  ->  [2, 7, 6, 9, 1]
 *
 * Approach: Greedy. For each position i, find the smallest element within the next k
 *           positions (i .. i+k). Bring it to i by shifting (costs its distance in swaps).
 * Time: O(n * k)   Space: O(1)
 */
public class Q15_LexSmallestArrayKSwaps {

    static void minimize(int[] arr, int k) {
        int n = arr.length;
        for (int i = 0; i < n - 1 && k > 0; i++) {
            int pos = i;
            for (int j = i + 1; j < n && j - i <= k; j++) {
                if (arr[j] < arr[pos]) pos = j;          // smallest reachable element
            }
            for (int j = pos; j > i; j--) {              // bubble it to position i
                int temp = arr[j]; arr[j] = arr[j - 1]; arr[j - 1] = temp;
            }
            k -= (pos - i);                              // swaps used
        }
    }

    public static void main(String[] args) {
        int[] arr = {7, 6, 9, 2, 1};
        minimize(arr, 3);
        System.out.println(Arrays.toString(arr)); // [2, 7, 6, 9, 1]
    }
}
