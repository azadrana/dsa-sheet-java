import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/*
 * Q17. Merge K Sorted Lists / Arrays (heap)
 * Companies: Microsoft, Ola, eBay
 *
 * Problem : Merge k sorted arrays into one sorted list.
 *           (The linked-list version is in Linked-List/Q20.)
 * Example : [[1, 2, 3], [4, 5, 6], [7, 8, 9]]  ->  [1, 2, 3, 4, 5, 6, 7, 8, 9]
 *
 * Approach: Min-heap of {value, arrayIndex, elementIndex}. Pop the smallest, add it to the
 *           result, push the next element from the same array.
 * Time: O(N log k)   Space: O(k)
 */
public class Q17_MergeKSortedArrays {

    static List<Integer> mergeK(int[][] arrays) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) minHeap.add(new int[]{arrays[i][0], i, 0});  // first of each
        }
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            result.add(top[0]);
            int arr = top[1], next = top[2] + 1;
            if (next < arrays[arr].length) minHeap.add(new int[]{arrays[arr][next], arr, next});
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(mergeK(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }
}
