/*
 * Monotonic Stack pattern
 * Keep a stack whose values are always increasing (or decreasing). When a new element breaks
 * the order, pop. Every popped element has just found its "next greater/smaller" element.
 * Each element is pushed and popped once -> O(n) instead of O(n^2).
 *
 * Uses: next greater element, daily temperatures, stock span, largest rectangle in histogram,
 *       trapping rain water.
 */
import java.util.*;

public class MonotonicStack {

    // For each element, the next element to its right that is bigger (-1 if none)
    static int[] nextGreater(int[] numbers) {
        int[] answer = new int[numbers.length];
        Arrays.fill(answer, -1);
        Deque<Integer> stack = new ArrayDeque<>();   // indices; values decreasing from bottom to top
        for (int i = 0; i < numbers.length; i++) {
            while (!stack.isEmpty() && numbers[stack.peek()] < numbers[i]) {
                answer[stack.pop()] = numbers[i];     // numbers[i] is the next greater for it
            }
            stack.push(i);
        }
        return answer;
    }

    // Daily temperatures: how many days until a warmer day?
    static int[] dailyTemperatures(int[] temps) {
        int[] wait = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int day = 0; day < temps.length; day++) {
            while (!stack.isEmpty() && temps[stack.peek()] < temps[day]) {
                int colderDay = stack.pop();
                wait[colderDay] = day - colderDay;
            }
            stack.push(day);
        }
        return wait;
    }

    // Largest rectangle in a histogram
    static int largestRectangle(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();   // indices with increasing heights
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = (i == heights.length) ? 0 : heights[i];   // 0 at the end flushes the stack
            while (!stack.isEmpty() && heights[stack.peek()] > current) {
                int height = heights[stack.pop()];
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                best = Math.max(best, height * (i - leftBoundary - 1));   // width between boundaries
            }
            stack.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreater(new int[]{4, 5, 2, 25})));     // [5, 25, 25, -1]
        System.out.println(Arrays.toString(dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
        // [1, 1, 4, 2, 1, 1, 0, 0]
        System.out.println(largestRectangle(new int[]{2, 1, 5, 6, 2, 3}));             // 10
    }
}
