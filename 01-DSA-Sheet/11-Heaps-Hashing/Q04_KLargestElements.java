import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/*
 * Q4. k Largest Elements in an Array
 * Companies: Amazon, Microsoft, Walmart, Adobe
 *
 * Problem : Return the k largest elements in decreasing order.
 * Example : [12, 5, 787, 1, 23], k = 2  ->  [787, 23]
 *
 * Approach: Min-heap of size k keeps the k largest seen so far.
 *           At the end, take them out and reverse (heap gives smallest first).
 * Time: O(n log k)   Space: O(k)
 */
public class Q04_KLargestElements {

    static List<Integer> kLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.add(num);
            if (minHeap.size() > k) minHeap.poll();   // drop the smallest
        }
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) result.add(minHeap.poll());
        Collections.reverse(result);                  // largest first
        return result;
    }

    public static void main(String[] args) {
        System.out.println(kLargest(new int[]{12, 5, 787, 1, 23}, 2)); // [787, 23]
    }
}
