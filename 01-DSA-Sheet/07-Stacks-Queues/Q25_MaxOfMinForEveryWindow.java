import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * Q25. Find the Maximum of Minimums for Every Window Size
 * Companies: Amazon, Microsoft, Flipkart
 *
 * Problem : For each window size k = 1..n, find the maximum among the minimums of all
 *           windows of size k.
 * Example : [10, 20, 30, 50, 10, 70, 30]  ->  [70, 30, 20, 10, 10, 10, 10]
 *
 * Approach:
 *   1. For each element find previous smaller (left) and next smaller (right) with stacks.
 *      arr[i] is the minimum of a window of length len = right - left - 1.
 *   2. answer[len] = max(answer[len], arr[i]).
 *   3. A value that is the min for length len is also valid for smaller lengths,
 *      so answer[k] = max(answer[k], answer[k + 1]) from right to left.
 * Time: O(n)   Space: O(n)
 */
public class Q25_MaxOfMinForEveryWindow {

    static int[] maxOfMin(int[] arr) {
        int n = arr.length;
        int[] left = new int[n], right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {                        // previous smaller index
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) stack.pop();
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {                   // next smaller index
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) stack.pop();
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        int[] answer = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int len = right[i] - left[i] - 1;                // arr[i] is min of this length
            answer[len] = Math.max(answer[len], arr[i]);
        }
        for (int len = n - 1; len >= 1; len--) {
            answer[len] = Math.max(answer[len], answer[len + 1]);   // fill gaps
        }
        return Arrays.copyOfRange(answer, 1, n + 1);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxOfMin(new int[]{10, 20, 30, 50, 10, 70, 30})));
        // [70, 30, 20, 10, 10, 10, 10]
    }
}
