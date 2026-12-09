import java.util.ArrayList;
import java.util.List;

/*
 * Q17. Tug of War
 * Companies: Google
 *
 * Problem : Divide n numbers into two subsets of sizes n/2 and n - n/2 such that the
 *           difference between their sums is minimum.
 * Example : [3, 4, 5, -3, 100, 1, 89, 54, 23, 20]
 *           -> {4, 100, 1, 23, 20} and {3, 5, -3, 89, 54}  (sums 148 and 148)
 *
 * Approach: Backtracking. For each element decide: put it in subset A or not, while
 *           A's size stays <= n/2. When A has exactly n/2 elements, compare the difference.
 * Time: O(2^n)   Space: O(n)
 */
public class Q17_TugOfWar {

    static int minDiff = Integer.MAX_VALUE;
    static boolean[] bestChoice;

    static void tugOfWar(int[] arr) {
        int total = 0;
        for (int num : arr) total += num;
        bestChoice = new boolean[arr.length];
        solve(arr, 0, new boolean[arr.length], 0, 0, total);

        List<Integer> first = new ArrayList<>(), second = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (bestChoice[i]) first.add(arr[i]);
            else second.add(arr[i]);
        }
        System.out.println(first + " and " + second + " (difference " + minDiff + ")");
    }

    static void solve(int[] arr, int index, boolean[] inA, int countA, int sumA, int total) {
        int half = arr.length / 2;
        if (countA == half) {                                // subset A is complete
            int diff = Math.abs(total - 2 * sumA);           // |sumA - sumB|
            if (diff < minDiff) {
                minDiff = diff;
                bestChoice = inA.clone();
            }
            return;
        }
        if (index == arr.length) return;                     // ran out of elements
        if (arr.length - index < half - countA) return;      // not enough elements left

        inA[index] = true;                                   // put arr[index] in A
        solve(arr, index + 1, inA, countA + 1, sumA + arr[index], total);
        inA[index] = false;                                  // keep arr[index] in B
        solve(arr, index + 1, inA, countA, sumA, total);
    }

    public static void main(String[] args) {
        tugOfWar(new int[]{3, 4, 5, -3, 100, 1, 89, 54, 23, 20});
    }
}
