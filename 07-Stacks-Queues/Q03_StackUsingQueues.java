import java.util.LinkedList;
import java.util.Queue;

/*
 * Q3. Implement Stack using Queues  (LeetCode 225)
 * Companies: Facebook
 *
 * Problem : Implement push, pop, top using only queue operations.
 *
 * Approach: One queue. After adding a new element, rotate the queue (move all older
 *           elements behind it) so the newest element is always at the front.
 *           push: O(n), pop/top: O(1)
 * Time: push O(n), pop O(1)   Space: O(n)
 */
public class Q03_StackUsingQueues {

    static Queue<Integer> queue = new LinkedList<>();

    static void push(int x) {
        queue.add(x);                                  // add at the back
        for (int i = 0; i < queue.size() - 1; i++) {
            queue.add(queue.poll());                   // move older elements behind x
        }
    }

    static int pop() {
        return queue.isEmpty() ? -1 : queue.poll();    // front = most recent
    }

    static int top() {
        return queue.isEmpty() ? -1 : queue.peek();
    }

    public static void main(String[] args) {
        push(1); push(2); push(3);
        System.out.println(top());  // 3
        System.out.println(pop());  // 3
        System.out.println(pop());  // 2
    }
}
