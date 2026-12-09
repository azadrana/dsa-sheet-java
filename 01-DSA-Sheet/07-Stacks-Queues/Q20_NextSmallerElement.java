import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * Q20. Next Smaller Element
 * Companies: Codenation
 *
 * Problem : For every element, find the first smaller element on its right (-1 if none).
 * Example : [4, 8, 5, 2, 25]  ->  [2, 5, 2, -1, -1]
 *
 * Approach: Monotonic stack from right to left. Pop elements >= current; top is the answer.
 * Time: O(n)   Space: O(n)
 */
public class Q20_NextSmallerElement {

    static int[] nextSmaller(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() >= arr[i]) stack.pop();   // not smaller
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextSmaller(new int[]{4, 8, 5, 2, 25}))); // [2, 5, 2, -1, -1]
    }
}
