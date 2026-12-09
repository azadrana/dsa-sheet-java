/*
 * Q19. Jump Game  (LeetCode 55)
 * Companies: Facebook, Amazon, Microsoft, Google
 *
 * Problem : nums[i] = max jump length from index i. Can you reach the last index?
 * Example : [2, 3, 1, 1, 4] -> true,   [3, 2, 1, 0, 4] -> false
 *
 * Approach: Greedy "farthest reach". Walk left to right tracking the farthest index
 *           reachable so far. If the current index is beyond it, we're stuck.
 * Time: O(n)   Space: O(1)
 */
public class Q19_JumpGame {

    static boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false;                 // can't even reach i
            farthest = Math.max(farthest, i + nums[i]);     // extend reach
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4})); // true
        System.out.println(canJump(new int[]{3, 2, 1, 0, 4})); // false
    }
}
