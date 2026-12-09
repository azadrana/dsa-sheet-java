/*
 * Min-Heap from scratch (what PriorityQueue does inside)
 * A heap is a COMPLETE binary tree stored in an ARRAY where every parent <= its children.
 * So the minimum is always at index 0.
 *   parent(i) = (i - 1) / 2,  left(i) = 2i + 1,  right(i) = 2i + 2
 *
 *   insert  : add at the end, then "sift up" (swap with parent while smaller)   O(log n)
 *   poll    : take index 0, move the last element to the root, "sift down"      O(log n)
 *   peek    : index 0                                                           O(1)
 *   build from n elements: O(n) (heapify from the last parent down to 0)
 */
import java.util.*;

public class MinHeap {

    private final List<Integer> heap = new ArrayList<>();

    void insert(int value) {
        heap.add(value);                         // put at the end
        int index = heap.size() - 1;
        while (index > 0) {                      // sift up
            int parent = (index - 1) / 2;
            if (heap.get(index) >= heap.get(parent)) break;   // heap property ok
            Collections.swap(heap, index, parent);
            index = parent;
        }
    }

    int poll() {
        if (heap.isEmpty()) throw new NoSuchElementException("heap is empty");
        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);  // remove last element
        if (!heap.isEmpty()) {
            heap.set(0, last);                    // move it to the root
            siftDown(0);
        }
        return min;
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int smallest = index;
            int left = 2 * index + 1, right = 2 * index + 2;
            if (left < size && heap.get(left) < heap.get(smallest)) smallest = left;
            if (right < size && heap.get(right) < heap.get(smallest)) smallest = right;
            if (smallest == index) break;         // both children are bigger -> done
            Collections.swap(heap, index, smallest);
            index = smallest;
        }
    }

    int peek() { return heap.get(0); }
    int size() { return heap.size(); }

    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();
        for (int value : new int[]{5, 3, 8, 1, 9, 2}) minHeap.insert(value);
        System.out.println(minHeap.heap);       // [1, 3, 2, 5, 9, 8]  (array form of the heap)
        System.out.println(minHeap.peek());     // 1

        StringBuilder order = new StringBuilder();
        while (minHeap.size() > 0) order.append(minHeap.poll()).append(' ');
        System.out.println(order.toString().trim());   // 1 2 3 5 8 9

        // Top-K pattern: k largest elements using a min-heap of size k -> O(n log k)
        PriorityQueue<Integer> topK = new PriorityQueue<>();
        for (int value : new int[]{3, 2, 1, 5, 6, 4}) {
            topK.offer(value);
            if (topK.size() > 2) topK.poll();   // drop the smallest, keep the 2 largest
        }
        System.out.println(topK.peek());        // 5  (2nd largest)
    }
}
