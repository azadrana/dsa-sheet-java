/*
 * Sliding Window pattern (contiguous subarrays / substrings)
 *
 * Fixed size k : add the new element on the right, remove the one leaving on the left.
 * Variable size: expand `right` every step; while the window is INVALID, shrink `left`.
 *
 *    [ a  b  c ] d  e      ->     a [ b  c  d ] e
 *      ^left  ^right                ^left   ^right
 * Each element enters and leaves the window once -> O(n)
 */
import java.util.*;

public class SlidingWindow {

    // Fixed window: max sum of any k consecutive elements
    static int maxSumOfK(int[] numbers, int k) {
        int windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += numbers[i];     // first window
        int best = windowSum;
        for (int right = k; right < numbers.length; right++) {
            windowSum += numbers[right] - numbers[right - k];    // add new, drop old
            best = Math.max(best, windowSum);
        }
        return best;
    }

    // Variable window: longest substring without repeating characters
    static int longestUniqueSubstring(String text) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < text.length(); right++) {
            char ch = text.charAt(right);
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= left) {
                left = lastSeen.get(ch) + 1;          // jump past the earlier copy
            }
            lastSeen.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // Variable window: smallest subarray length with sum >= target (positive numbers)
    static int minSubarrayLength(int[] numbers, int target) {
        int left = 0, sum = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < numbers.length; right++) {
            sum += numbers[right];                    // expand
            while (sum >= target) {                   // valid -> try to shrink
                best = Math.min(best, right - left + 1);
                sum -= numbers[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        System.out.println(maxSumOfK(new int[]{2, 1, 5, 1, 3, 2}, 3));       // 9 (5+1+3)
        System.out.println(longestUniqueSubstring("abcabcbb"));              // 3 ("abc")
        System.out.println(longestUniqueSubstring("pwwkew"));                // 3 ("wke")
        System.out.println(minSubarrayLength(new int[]{2, 3, 1, 2, 4, 3}, 7)); // 2 ([4,3])
    }
}
