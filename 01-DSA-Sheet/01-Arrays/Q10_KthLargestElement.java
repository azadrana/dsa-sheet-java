import java.util.PriorityQueue;

/*
 * Q10. Kth Largest Element in an Array  (LeetCode 215)
 * Companies: Amazon, Microsoft, Walmart, Adobe
 *
 * Problem : Find the kth largest element (in sorted order, not kth distinct).
 * Example : [3,2,1,5,6,4], k = 2  ->  5
 *
 * Approach: Min-Heap of size k. Keep only the k largest numbers in the heap.
 *           The smallest of them (heap top) is the kth largest.
 * Time: O(n log k)   Space: O(k)
 */
public class Q10_KthLargestElement {

    static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // smallest on top

        for (int num : nums) {
            minHeap.add(num);                    // add current number
            if (minHeap.size() > k) minHeap.poll(); // remove smallest, keep k largest
        }
        return minHeap.peek();                   // top = kth largest
    }

    public static void main(String[] args) {
        System.out.println(findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2)); // 5
    }
}
