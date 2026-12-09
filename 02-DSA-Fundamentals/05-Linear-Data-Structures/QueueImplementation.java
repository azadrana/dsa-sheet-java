/*
 * Queue = FIFO (First In, First Out), like a line at a ticket counter.
 *   enqueue/offer (add at rear), dequeue/poll (remove from front), peek -> O(1)
 * Circular array queue: when the rear reaches the end, it wraps around to index 0,
 * so the free space at the front gets reused.  next = (index + 1) % capacity
 *
 * Java:  Queue<Integer> q = new ArrayDeque<>();  q.offer(x); q.poll(); q.peek();
 *        Deque (double-ended): offerFirst/offerLast/pollFirst/pollLast
 *        PriorityQueue: always removes the SMALLEST (min-heap), not FIFO
 * Uses: BFS, task scheduling, printer queue, message queues (Kafka/RabbitMQ).
 */
import java.util.*;

public class QueueImplementation {

    static class CircularQueue {
        private int[] data;
        private int front = 0;    // index of the first element
        private int size = 0;

        CircularQueue(int capacity) { data = new int[capacity]; }

        boolean offer(int value) {
            if (size == data.length) return false;         // full
            int rear = (front + size) % data.length;       // wrap around
            data[rear] = value;
            size++;
            return true;
        }

        int poll() {
            if (size == 0) throw new RuntimeException("Queue is empty");
            int value = data[front];
            front = (front + 1) % data.length;             // move front forward (wrapping)
            size--;
            return value;
        }

        int peek() {
            if (size == 0) throw new RuntimeException("Queue is empty");
            return data[front];
        }

        boolean isEmpty() { return size == 0; }
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(3);
        queue.offer(1); queue.offer(2); queue.offer(3);
        System.out.println(queue.offer(4));                  // false (full)
        System.out.println(queue.poll() + " " + queue.poll()); // 1 2
        queue.offer(4); queue.offer(5);                      // reuses the freed slots (wrap around)
        System.out.println(queue.poll() + " " + queue.poll() + " " + queue.poll()); // 3 4 5

        // Java built-ins
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerLast(2); deque.offerFirst(1); deque.offerLast(3);
        System.out.println(deque);                            // [1, 2, 3]
        System.out.println(deque.pollFirst() + " " + deque.pollLast()); // 1 3

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(5, 1, 4));
        System.out.println(minHeap.poll());                   // 1 (smallest first)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(List.of(5, 1, 4));
        System.out.println(maxHeap.poll());                   // 5 (largest first)
    }
}
