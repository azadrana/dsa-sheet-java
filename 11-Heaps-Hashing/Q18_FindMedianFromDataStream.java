import java.util.Collections;
import java.util.PriorityQueue;

/*
 * Q18. Find Median from Data Stream  (LeetCode 295)
 * Companies: Adobe, Amazon, Apple, D-E-Shaw, Facebook, Flipkart, Google, Intuit, Microsoft, Oracle ...
 *
 * Problem : Design a class with addNum(num) and findMedian().
 * Example : add 1, add 2 -> 1.5; add 3 -> 2.0
 *
 * Approach: Two heaps (class-based design, the version interviewers expect).
 *   low  = max-heap holding the smaller half
 *   high = min-heap holding the larger half
 *   Keep low.size() == high.size() or low.size() == high.size() + 1.
 * Time: addNum O(log n), findMedian O(1)   Space: O(n)
 */
public class Q18_FindMedianFromDataStream {

    private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> high = new PriorityQueue<>();

    void addNum(int num) {
        low.add(num);                 // add to smaller half
        high.add(low.poll());         // its largest moves to the larger half
        if (high.size() > low.size()) low.add(high.poll());   // balance sizes
    }

    double findMedian() {
        if (low.size() > high.size()) return low.peek();
        return (low.peek() + high.peek()) / 2.0;
    }

    public static void main(String[] args) {
        Q18_FindMedianFromDataStream finder = new Q18_FindMedianFromDataStream();
        finder.addNum(1);
        finder.addNum(2);
        System.out.println(finder.findMedian()); // 1.5
        finder.addNum(3);
        System.out.println(finder.findMedian()); // 2.0
    }
}
