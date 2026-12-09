import java.util.Arrays;

/*
 * Q21. Aggressive Cows
 * Companies: Adobe
 *
 * Problem : Place c cows in n stalls (positions given) so that the MINIMUM distance
 *           between any two cows is as LARGE as possible.
 * Example : stalls = [1, 2, 4, 8, 9], cows = 3  ->  3   (cows at 1, 4, 8 or 1, 4, 9)
 *
 * Approach: Binary Search on the answer.
 *   For a distance d, greedily place cows from left; if we can place all c cows,
 *   d is possible -> try bigger. Otherwise try smaller.
 * Time: O(n log n + n log(maxDistance))   Space: O(1)
 */
public class Q21_AggressiveCows {

    static int largestMinDistance(int[] stalls, int cows) {
        Arrays.sort(stalls);
        int low = 1, high = stalls[stalls.length - 1] - stalls[0], answer = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (canPlace(stalls, cows, mid)) {
                answer = mid;        // mid works, try a bigger distance
                low = mid + 1;
            } else {
                high = mid - 1;      // too big, try smaller
            }
        }
        return answer;
    }

    // greedy: put a cow in the first stall, then in the next stall at least 'distance' away
    static boolean canPlace(int[] stalls, int cows, int distance) {
        int placed = 1, lastPosition = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - lastPosition >= distance) {
                placed++;
                lastPosition = stalls[i];
                if (placed == cows) return true;
            }
        }
        return placed >= cows;
    }

    public static void main(String[] args) {
        System.out.println(largestMinDistance(new int[]{1, 2, 4, 8, 9}, 3)); // 3
    }
}
