import java.util.Arrays;

/*
 * Q23. Minimum Swaps to Sort
 * Companies: Amazon, Google
 *
 * Problem : Minimum swaps needed to sort an array of distinct elements.
 * Example : [4, 3, 2, 1]  ->  2
 *
 * Approach: Graph cycles. Pair each value with its original index and sort.
 *           Element at position i should go to position sortedIndex[i].
 *           A cycle of length L needs (L - 1) swaps.
 * Time: O(n log n)   Space: O(n)
 */
public class Q23_MinimumSwapsToSort {

    static int minSwaps(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];                     // {value, original index}
        for (int i = 0; i < n; i++) pairs[i] = new int[]{arr[i], i};
        Arrays.sort(pairs, (a, b) -> a[0] - b[0]);         // sorted order

        boolean[] visited = new boolean[n];
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] || pairs[i][1] == i) continue;  // already placed or counted

            int cycleLength = 0, j = i;
            while (!visited[j]) {                          // walk around the cycle
                visited[j] = true;
                j = pairs[j][1];
                cycleLength++;
            }
            swaps += cycleLength - 1;
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println(minSwaps(new int[]{4, 3, 2, 1}));         // 2
        System.out.println(minSwaps(new int[]{10, 19, 6, 3, 5}));    // 2
    }
}
