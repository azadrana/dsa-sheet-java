import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;

/*
 * Q28. K Maximum Sum Combinations from Two Arrays
 * Companies: Amazon
 *
 * Problem : Pick one element from A and one from B. Return the k largest sums.
 * Example : A = [4, 2, 5, 1], B = [8, 0, 3, 5], k = 3  ->  [13, 12, 10]
 *
 * Approach: Sort both arrays (ascending, so the largest are at the end). Largest sum = A[n-1] + B[n-1].
 *           Max-heap of {sum, i, j}; after popping (i, j) push (i-1, j) and (i, j-1).
 *           A HashSet avoids pushing the same pair twice.
 * Time: O(n log n + k log k)   Space: O(k)
 */
public class Q28_KMaxSumCombinations {

    static List<Integer> maxCombinations(int[] a, int[] b, int k) {
        Arrays.sort(a);
        Arrays.sort(b);
        int n = a.length;
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        HashSet<String> used = new HashSet<>();

        maxHeap.add(new int[]{a[n - 1] + b[n - 1], n - 1, n - 1});   // biggest pair
        used.add((n - 1) + "," + (n - 1));
        List<Integer> result = new ArrayList<>();

        while (result.size() < k && !maxHeap.isEmpty()) {
            int[] top = maxHeap.poll();
            result.add(top[0]);
            int i = top[1], j = top[2];
            if (i > 0 && used.add((i - 1) + "," + j)) maxHeap.add(new int[]{a[i - 1] + b[j], i - 1, j});
            if (j > 0 && used.add(i + "," + (j - 1))) maxHeap.add(new int[]{a[i] + b[j - 1], i, j - 1});
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(maxCombinations(new int[]{4, 2, 5, 1}, new int[]{8, 0, 3, 5}, 3)); // [13, 12, 10]
    }
}
