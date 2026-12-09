/*
 * Q35. Minimum Number of Jumps to Reach End  (LeetCode 45)
 * Companies: Adobe, Amazon, Housing.com, Moonfrog Labs, Walmart, Microsoft, Google, Flipkart
 *
 * Problem : arr[i] = max jump from i. Minimum jumps to reach the last index (-1 if impossible).
 * Example : [1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9]  ->  3   (1 -> 3 -> 8 -> 9)
 *
 * Approach: Greedy BFS-by-levels. 'currentEnd' = farthest index reachable with 'jumps' jumps.
 *           While scanning, track 'farthest' reachable with one more jump. When i reaches
 *           currentEnd, we must jump: jumps++, currentEnd = farthest.
 * Time: O(n)   Space: O(1)
 */
public class Q35_MinimumNumberOfJumps {

    static int minJumps(int[] arr) {
        int n = arr.length;
        if (n <= 1) return 0;
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < n - 1; i++) {
            farthest = Math.max(farthest, i + arr[i]);    // best reach from this level
            if (i == currentEnd) {                        // level finished -> jump
                if (farthest <= i) return -1;             // stuck
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= n - 1) break;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(minJumps(new int[]{1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9})); // 3
        System.out.println(minJumps(new int[]{1, 0, 3}));                         // -1
    }
}
