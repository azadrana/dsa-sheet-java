/*
 * Binary Search on the Answer
 * Idea : Sometimes the ARRAY is not sorted, but the ANSWER lies in a range [low, high]
 *        and has a "monotonic" property:
 *            if answer X works, then every bigger X also works (or every smaller one).
 *        Then binary search over the possible answers, and use a helper
 *        "isPossible(X)" to decide which half to keep.
 *
 *        possible?  no  no  no  YES YES YES YES
 *                              ^ we want the first YES
 *
 * Classic uses: square root, Koko eating bananas, ship packages in D days,
 *               book allocation, aggressive cows, painter's partition.
 */
public class BinarySearchOnAnswer {

    // Example 1: integer square root -> largest x with x*x <= n.
    // Time: O(log n)
    static int squareRoot(int n) {
        int low = 0, high = n;
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if ((long) mid * mid <= n) {   // long avoids overflow of mid*mid
                answer = mid;              // mid works, try a bigger one
                low = mid + 1;
            } else {
                high = mid - 1;            // too big
            }
        }
        return answer;
    }

    // Example 2: Koko eating bananas (LeetCode 875).
    // piles[i] bananas in each pile, h hours. Each hour Koko eats up to `speed` bananas
    // from ONE pile. Find the minimum speed to finish within h hours.
    // If speed s works, any faster speed also works -> monotonic -> binary search.
    // Time: O(n log maxPile)
    static int minEatingSpeed(int[] piles, int hours) {
        int low = 1;
        int high = 0;
        for (int pile : piles) high = Math.max(high, pile);  // speed never needs to exceed biggest pile

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canFinish(piles, hours, mid)) {
                high = mid;          // mid works, maybe something smaller works too
            } else {
                low = mid + 1;       // mid too slow
            }
        }
        return low;
    }

    // Helper: can Koko finish all piles at this speed within the hours?
    static boolean canFinish(int[] piles, int hours, int speed) {
        long hoursNeeded = 0;
        for (int pile : piles) {
            hoursNeeded += (pile + speed - 1) / speed;   // ceil(pile / speed)
        }
        return hoursNeeded <= hours;
    }

    public static void main(String[] args) {
        System.out.println(squareRoot(16));   // 4
        System.out.println(squareRoot(27));   // 5
        System.out.println(minEatingSpeed(new int[]{3, 6, 7, 11}, 8));        // 4
        System.out.println(minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));  // 30
    }
}
