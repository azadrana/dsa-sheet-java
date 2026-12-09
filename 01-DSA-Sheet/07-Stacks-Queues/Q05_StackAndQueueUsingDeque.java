import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q5. Implement Stack and Queue using Deque
 * Companies: Microsoft, Atlassian
 *
 * Problem : A Deque (double-ended queue) allows insert/delete at both ends.
 *           Use it to build both a Stack and a Queue.
 *
 * Approach:
 *   Stack -> insert at the FRONT, remove from the FRONT   (LIFO)
 *   Queue -> insert at the BACK,  remove from the FRONT   (FIFO)
 * Time: O(1) for every operation   Space: O(n)
 */
public class Q05_StackAndQueueUsingDeque {

    static class MyStack {
        Deque<Integer> deque = new ArrayDeque<>();
        void push(int x) { deque.addFirst(x); }         // add at front
        int pop() { return deque.removeFirst(); }       // remove from front
        int peek() { return deque.peekFirst(); }
    }

    static class MyQueue {
        Deque<Integer> deque = new ArrayDeque<>();
        void enqueue(int x) { deque.addLast(x); }       // add at back
        int dequeue() { return deque.removeFirst(); }   // remove from front
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println("Stack pop: " + stack.pop());       // 3

        MyQueue queue = new MyQueue();
        queue.enqueue(1); queue.enqueue(2); queue.enqueue(3);
        System.out.println("Queue dequeue: " + queue.dequeue()); // 1
    }
}
