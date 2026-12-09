import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * Q17. Next Larger Element (Next Greater Element)
 * Companies: Visa
 *
 * Problem : For every element, find the first greater element on its right (-1 if none).
 * Example : [1, 3, 2, 4]  ->  [3, 4, 4, -1]
 *
 * Approach: Monotonic Stack. Traverse from right to left, keep a stack of candidates.
 *           Pop all elements <= current (they can never be the answer for anyone on the left).
 *           The stack top (if any) is the next greater element.
 * Time: O(n)   Space: O(n)
 */
public class Q17_NextLargerElement {

    static long[] nextLargerElement(long[] arr) {
        int n = arr.length;
        long[] result = new long[n];
        Deque<Long> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) stack.pop();  // remove smaller
            result[i] = stack.isEmpty() ? -1 : stack.peek();                 // answer
            stack.push(arr[i]);                                              // candidate for left side
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextLargerElement(new long[]{1, 3, 2, 4}))); // [3, 4, 4, -1]
        System.out.println(Arrays.toString(nextLargerElement(new long[]{6, 8, 0, 1, 3}))); // [8, -1, 1, 3, -1]
    }
}
