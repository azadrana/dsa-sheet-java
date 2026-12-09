import java.util.Collections;
import java.util.PriorityQueue;

/*
 * Q19. Median of a Stream of Running Integers
 * Companies: Amazon, Google
 *
 * Problem : Numbers arrive one by one. After each number, print the current median.
 * Example : 5, 15, 1, 3  ->  5, 10, 5, 4
 *
 * Approach: Two heaps.
 *   maxHeap -> smaller half (top = largest of the small numbers)
 *   minHeap -> larger half  (top = smallest of the big numbers)
 *   Keep sizes balanced (maxHeap may have one extra). Median comes from the tops.
 * Time: O(log n) per number   Space: O(n)
 */
public class Q19_MedianOfStream {

    static PriorityQueue<Integer> smallHalf = new PriorityQueue<>(Collections.reverseOrder());
    static PriorityQueue<Integer> bigHalf = new PriorityQueue<>();

    static void addNumber(int num) {
        smallHalf.add(num);                      // put in small half first
        bigHalf.add(smallHalf.poll());           // move its largest to big half
        if (bigHalf.size() > smallHalf.size()) { // rebalance sizes
            smallHalf.add(bigHalf.poll());
        }
    }

    static double getMedian() {
        if (smallHalf.size() > bigHalf.size()) return smallHalf.peek();   // odd count
        return (smallHalf.peek() + bigHalf.peek()) / 2.0;                 // even count
    }

    public static void main(String[] args) {
        int[] stream = {5, 15, 1, 3};
        for (int num : stream) {
            addNumber(num);
            System.out.print(getMedian() + " ");   // 5.0 10.0 5.0 4.0
        }
        System.out.println();
    }
}
