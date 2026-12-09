import java.util.PriorityQueue;

/*
 * Q11. Connect n Ropes with Minimum Cost
 * Companies: Amazon, OYO Rooms, Goldman Sachs
 *
 * Problem : Connecting two ropes costs the sum of their lengths. Connect all ropes into one
 *           with minimum total cost.
 * Example : [4, 3, 2, 6]  ->  29   (2+3=5, 4+5=9, 6+9=15 -> 5+9+15 = 29)
 *
 * Approach: Greedy with a min-heap: always join the two shortest ropes
 *           (long ropes should be added as few times as possible).
 * Time: O(n log n)   Space: O(n)
 */
public class Q11_ConnectRopes {

    static long minCost(int[] ropes) {
        PriorityQueue<Long> minHeap = new PriorityQueue<>();
        for (int r : ropes) minHeap.add((long) r);
        long cost = 0;
        while (minHeap.size() > 1) {
            long joined = minHeap.poll() + minHeap.poll();   // two shortest
            cost += joined;
            minHeap.add(joined);                             // new rope goes back
        }
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new int[]{4, 3, 2, 6})); // 29
    }
}
