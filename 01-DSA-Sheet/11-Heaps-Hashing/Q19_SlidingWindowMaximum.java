import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * Q19. Sliding Window Maximum  (LeetCode 239)
 * Companies: Amazon, Directi, Flipkart, Microsoft, Google
 *
 * Problem : Maximum of every window of size k.
 * Example : [1, 3, -1, -3, 5, 3, 6, 7], k = 3  ->  [3, 3, 5, 5, 6, 7]
 *
 * Approach: Monotonic Deque of INDEXES with decreasing values.
 *   - Remove index from the front if it is out of the window.
 *   - Remove smaller values from the back (they can never be a maximum again).
 *   - Front of the deque = maximum of the current window.
 * Time: O(n)   Space: O(k)
 */
public class Q19_SlidingWindowMaximum {

    static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) deque.pollFirst();   // out of window
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) deque.pollLast(); // useless
            deque.addLast(i);
            if (i >= k - 1) result[i - k + 1] = nums[deque.peekFirst()];            // window max
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        // [3, 3, 5, 5, 6, 7]
    }
}
