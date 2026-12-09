/*
 * Stack = LIFO (Last In, First Out), like a pile of plates.
 *   push (add on top), pop (remove top), peek (look at top) -> all O(1)
 * Two implementations: array-based and linked-list-based.
 * In real Java code use ArrayDeque (NOT the old synchronized Stack class):
 *     Deque<Integer> stack = new ArrayDeque<>();  stack.push(x); stack.pop(); stack.peek();
 * Uses: undo, browser back button, function calls, matching brackets, DFS, expression evaluation.
 */
import java.util.*;

public class StackImplementation {

    // Array-based stack with a fixed capacity
    static class ArrayStack {
        private int[] data;
        private int top = -1;              // index of the top element, -1 = empty

        ArrayStack(int capacity) { data = new int[capacity]; }

        void push(int value) {
            if (top == data.length - 1) throw new RuntimeException("Stack overflow");
            data[++top] = value;           // move top up, then store
        }

        int pop() {
            if (isEmpty()) throw new RuntimeException("Stack underflow");
            return data[top--];            // read, then move top down
        }

        int peek() {
            if (isEmpty()) throw new RuntimeException("Stack is empty");
            return data[top];
        }

        boolean isEmpty() { return top == -1; }
    }

    // Linked-list-based stack: push/pop at the head, no capacity limit
    static class LinkedStack {
        private static class Node { int value; Node next; Node(int v, Node n) { value = v; next = n; } }
        private Node top;

        void push(int value) { top = new Node(value, top); }

        int pop() {
            if (top == null) throw new RuntimeException("Stack underflow");
            int value = top.value;
            top = top.next;
            return value;
        }

        boolean isEmpty() { return top == null; }
    }

    // Classic use: are the brackets balanced?
    static boolean isBalanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : text.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);                                // opening -> remember it
            } else {
                if (stack.isEmpty()) return false;             // closing with nothing open
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[') || (ch == '}' && open != '{')) {
                    return false;                              // wrong type
                }
            }
        }
        return stack.isEmpty();                                // nothing left open
    }

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(3);
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println(stack.pop() + " " + stack.peek());  // 3 2
        try {
            stack.push(4); stack.push(5);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());                 // Stack overflow
        }

        LinkedStack linked = new LinkedStack();
        linked.push(10); linked.push(20);
        System.out.println(linked.pop() + " " + linked.pop() + " " + linked.isEmpty()); // 20 10 true

        System.out.println(isBalanced("{[()()]}"));   // true
        System.out.println(isBalanced("([)]"));       // false
    }
}
