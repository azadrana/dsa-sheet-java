/*
 * Two Pointers pattern
 * Use two indices that move toward each other (opposite ends) or in the same direction
 * (slow/fast) to avoid a nested loop.  O(n^2) -> O(n)
 *
 * Opposite ends : sorted pair sum, reverse, palindrome check, container with most water
 * Same direction: remove duplicates in place, move zeros, partition
 */
import java.util.Arrays;

public class TwoPointers {

    // Sorted array: do two numbers sum to target? Return their indices.
    static int[] pairSumSorted(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left, right};
            if (sum < target) left++;     // need a bigger sum -> move left pointer right
            else right--;                 // need a smaller sum -> move right pointer left
        }
        return new int[]{-1, -1};
    }

    // Remove duplicates from a sorted array in place; return the new length.
    static int removeDuplicates(int[] numbers) {
        if (numbers.length == 0) return 0;
        int write = 1;                                  // next position for a unique value
        for (int read = 1; read < numbers.length; read++) {
            if (numbers[read] != numbers[read - 1]) {   // new value found
                numbers[write++] = numbers[read];
            }
        }
        return write;
    }

    // Move all zeros to the end keeping the order of other elements.
    static void moveZeros(int[] numbers) {
        int write = 0;
        for (int read = 0; read < numbers.length; read++) {
            if (numbers[read] != 0) {
                int temp = numbers[write];
                numbers[write++] = numbers[read];
                numbers[read] = temp;
            }
        }
    }

    // Container with most water: move the SHORTER wall inward (the only move that can help).
    static int maxWater(int[] heights) {
        int left = 0, right = heights.length - 1, best = 0;
        while (left < right) {
            int water = Math.min(heights[left], heights[right]) * (right - left);
            best = Math.max(best, water);
            if (heights[left] < heights[right]) left++;
            else right--;
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(pairSumSorted(new int[]{1, 3, 4, 6, 8, 11}, 10))); // [2, 3]
        int[] sorted = {1, 1, 2, 2, 2, 3};
        int length = removeDuplicates(sorted);
        System.out.println(length + " " + Arrays.toString(Arrays.copyOf(sorted, length)));   // 3 [1, 2, 3]
        int[] zeros = {0, 1, 0, 3, 12};
        moveZeros(zeros);
        System.out.println(Arrays.toString(zeros));                                          // [1, 3, 12, 0, 0]
        System.out.println(maxWater(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));                 // 49
    }
}
