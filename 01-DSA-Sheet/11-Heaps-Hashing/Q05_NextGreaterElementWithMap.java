import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;

/*
 * Q5. Next Greater Element I  (LeetCode 496) - stack + HashMap
 * Companies: Amazon, Microsoft, Flipkart, Adobe
 *
 * Problem : nums1 is a subset of nums2. For each x in nums1, find the first greater
 *           element to the right of x in nums2 (-1 if none).
 * Example : nums1 = [4, 1, 2], nums2 = [1, 3, 4, 2]  ->  [-1, 3, -1]
 *
 * Approach: Compute next greater for every element of nums2 with a monotonic stack and
 *           store it in a HashMap (value -> next greater). Then answer nums1 by lookup.
 * Time: O(n + m)   Space: O(m)
 */
public class Q05_NextGreaterElementWithMap {

    static int[] nextGreater(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> nextOf = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int num : nums2) {
            while (!stack.isEmpty() && stack.peek() < num) {
                nextOf.put(stack.pop(), num);       // num is the next greater of popped
            }
            stack.push(num);
        }
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) result[i] = nextOf.getOrDefault(nums1[i], -1);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreater(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}))); // [-1, 3, -1]
    }
}
