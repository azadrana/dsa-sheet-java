import java.util.Arrays;

/*
 * Q26. Mo's Algorithm (Range Sum Queries offline)
 * Companies: Microsoft
 *
 * Problem : Answer many queries "sum of arr[L..R]" efficiently (offline).
 * Example : arr = [1,1,2,1,3,4,5,2,8], queries (0,4),(1,3),(2,4)  ->  8, 4, 6
 *
 * Approach: Mo's Algorithm.
 *   1. Divide the array into blocks of size sqrt(n).
 *   2. Sort queries by (block of L, then R).
 *   3. Move two pointers currL/currR step by step, adding/removing elements.
 *   Pointers move little between consecutive queries, giving good total time.
 *   (For plain sums prefix sums are simpler; Mo's shines for things like
 *    "count distinct in range" — the add/remove logic is the only part that changes.)
 * Time: O((n + q) * sqrt(n))   Space: O(q)
 */
public class Q26_MosAlgorithm {

    static long[] answerQueries(int[] arr, int[][] queries) {
        int q = queries.length;
        int blockSize = (int) Math.max(1, Math.sqrt(arr.length));

        Integer[] order = new Integer[q];                    // query indexes to sort
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> {
            int blockA = queries[a][0] / blockSize, blockB = queries[b][0] / blockSize;
            if (blockA != blockB) return blockA - blockB;    // first by block of L
            return queries[a][1] - queries[b][1];            // then by R
        });

        long[] answers = new long[q];
        int currL = 0, currR = -1;                           // current window is empty
        long currSum = 0;

        for (int idx : order) {
            int L = queries[idx][0], R = queries[idx][1];
            while (currR < R) currSum += arr[++currR];       // expand right
            while (currR > R) currSum -= arr[currR--];       // shrink right
            while (currL < L) currSum -= arr[currL++];       // shrink left
            while (currL > L) currSum += arr[--currL];       // expand left
            answers[idx] = currSum;                          // store in original order
        }
        return answers;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 1, 3, 4, 5, 2, 8};
        int[][] queries = {{0, 4}, {1, 3}, {2, 4}};
        System.out.println(Arrays.toString(answerQueries(arr, queries))); // [8, 4, 6]
    }
}
