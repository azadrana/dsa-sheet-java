import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q14. Sort a Stack using Recursion
 * Companies: Amazon, Goldman Sachs, IBM, Intuit, Kuliza, Yahoo, Microsoft
 *
 * Problem : Sort a stack (largest on top) using only recursion — no loops/extra structures.
 * Example : [bottom] 11 2 32 3 41 [top]  ->  [bottom] 2 3 11 32 41 [top]
 *
 * Approach:
 *   sortStack: pop top, sort the remaining stack, then insert the top back in order.
 *   insertSorted: if stack empty or top <= x, push x. Otherwise pop top, insert x, push top back.
 * Time: O(n^2)   Space: O(n) recursion
 */
public class Q14_SortStackUsingRecursion {

    static void sortStack(Deque<Integer> stack) {
        if (stack.isEmpty()) return;
        int top = stack.pop();         // hold the top element
        sortStack(stack);              // sort the rest
        insertSorted(stack, top);      // put it back in the right place
    }

    static void insertSorted(Deque<Integer> stack, int x) {
        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);             // correct position found
            return;
        }
        int top = stack.pop();         // bigger element, move it aside
        insertSorted(stack, x);
        stack.push(top);               // put it back on top
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int x : new int[]{11, 2, 32, 3, 41}) stack.push(x);
        sortStack(stack);
        System.out.println("Top to bottom: " + stack); // [41, 32, 11, 3, 2]
    }
}
