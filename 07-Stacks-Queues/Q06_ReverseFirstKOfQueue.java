import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q6. Reverse First K Elements of a Queue
 * Companies: Microsoft, Amdocs
 *
 * Problem : Reverse only the first k elements, keep the rest in the same order.
 * Example : [1, 2, 3, 4, 5], k = 3  ->  [3, 2, 1, 4, 5]
 *
 * Approach:
 *   1. Pop first k into a stack.
 *   2. Push them back to the queue (now reversed, but at the back).
 *   3. Move the remaining (n - k) elements from front to back.
 * Time: O(n)   Space: O(k)
 */
public class Q06_ReverseFirstKOfQueue {

    static void reverseFirstK(Queue<Integer> queue, int k) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < k; i++) stack.push(queue.poll());     // step 1
        while (!stack.isEmpty()) queue.add(stack.pop());          // step 2
        for (int i = 0; i < queue.size() - k; i++) queue.add(queue.poll()); // step 3
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>(java.util.List.of(1, 2, 3, 4, 5));
        reverseFirstK(queue, 3);
        System.out.println(queue); // [3, 2, 1, 4, 5]
    }
}
