import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q4. Queue Reversal
 * Companies: Amazon, Morgan Stanley
 *
 * Problem : Reverse the order of elements in a queue.
 * Example : [4, 3, 1, 10, 2, 6]  ->  [6, 2, 10, 1, 3, 4]
 *
 * Approach: Move all elements into a stack (reverses the order), then back into the queue.
 * Time: O(n)   Space: O(n)
 */
public class Q04_QueueReversal {

    static void reverse(Queue<Integer> queue) {
        Deque<Integer> stack = new ArrayDeque<>();
        while (!queue.isEmpty()) stack.push(queue.poll());   // queue -> stack
        while (!stack.isEmpty()) queue.add(stack.pop());     // stack -> queue (reversed)
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>(java.util.List.of(4, 3, 1, 10, 2, 6));
        reverse(queue);
        System.out.println(queue); // [6, 2, 10, 1, 3, 4]
    }
}
