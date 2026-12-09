import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q9. Design and Implement Special Stack (getMin in O(1))  (LeetCode 155 - Min Stack)
 * Companies: Amazon, Google, Microsoft, Visa, Goldman Sachs
 *
 * Problem : Stack with push, pop, top and getMin, all in O(1).
 *
 * Approach: Two stacks. 'stack' stores all values; 'minStack' stores the minimum at each
 *           level (push min(x, current min)). Pop both together.
 * Time: O(1) per operation   Space: O(n)
 */
public class Q09_SpecialStackGetMin {

    static Deque<Integer> stack = new ArrayDeque<>();
    static Deque<Integer> minStack = new ArrayDeque<>();

    static void push(int x) {
        stack.push(x);
        int currentMin = minStack.isEmpty() ? x : Math.min(x, minStack.peek());
        minStack.push(currentMin);         // minimum when this element is on top
    }

    static int pop() {
        minStack.pop();                    // keep both stacks in sync
        return stack.pop();
    }

    static int top() { return stack.peek(); }

    static int getMin() { return minStack.peek(); }

    public static void main(String[] args) {
        push(18); push(19); push(29); push(15); push(16);
        System.out.println("Min: " + getMin()); // 15
        pop(); pop();
        System.out.println("Min: " + getMin()); // 18
    }
}
