import java.util.PriorityQueue;

/*
 * Q10. K'th Largest Element in a Stream  (LeetCode 703)
 * Companies: Amazon, Cisco, Hike, OYO Rooms, Walmart, Microsoft, Flipkart
 *
 * Problem : Numbers come one by one. After each, report the kth largest so far (-1 if fewer than k).
 * Example : k = 4, stream 1 2 3 4 5 6  ->  -1 -1 -1 1 2 3
 *
 * Approach: Min-heap of size k. Its top is the kth largest.
 * Time: O(log k) per number   Space: O(k)
 */
public class Q10_KthLargestInStream {

    public static void main(String[] args) {
        int k = 4;
        int[] stream = {1, 2, 3, 4, 5, 6};
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        StringBuilder sb = new StringBuilder();

        for (int num : stream) {
            minHeap.add(num);
            if (minHeap.size() > k) minHeap.poll();                  // keep only k largest
            sb.append(minHeap.size() < k ? -1 : minHeap.peek()).append(" ");
        }
        System.out.println(sb.toString().trim()); // -1 -1 -1 1 2 3
    }
}
