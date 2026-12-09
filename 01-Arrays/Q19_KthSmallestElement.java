import java.util.Collections;
import java.util.PriorityQueue;

/*
 * Q19. Kth Smallest Element
 * Companies: ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe
 *
 * Problem : Find the kth smallest element in an unsorted array.
 * Example : [7, 10, 4, 3, 20, 15], k = 3  ->  7
 *
 * Approach: Max-Heap of size k. Keep the k smallest numbers. The biggest among them
 *           (heap top) is the kth smallest.
 * Time: O(n log k)   Space: O(k)
 */
public class Q19_KthSmallestElement {

    static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // biggest on top

        for (int num : arr) {
            maxHeap.add(num);
            if (maxHeap.size() > k) maxHeap.poll();   // remove biggest, keep k smallest
        }
        return maxHeap.peek();
    }

    public static void main(String[] args) {
        System.out.println(kthSmallest(new int[]{7, 10, 4, 3, 20, 15}, 3)); // 7
    }
}
