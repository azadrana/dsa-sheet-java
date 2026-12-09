import java.util.Arrays;

/*
 * Q6. Pair with Given Difference
 * Companies: Amazon, Visa
 *
 * Problem : Is there a pair (a, b) such that b - a = n ?
 * Example : [5, 20, 3, 2, 50, 80], n = 78  ->  true  (80 - 2)
 *
 * Approach: Sort, then two pointers i and j (both from start).
 *   diff < n -> j++   (need a bigger gap)
 *   diff > n -> i++   (need a smaller gap)
 * Time: O(n log n)   Space: O(1)
 */
public class Q06_PairWithGivenDifference {

    static boolean findPair(int[] arr, int n) {
        Arrays.sort(arr);
        int i = 0, j = 1;

        while (j < arr.length) {
            int diff = arr[j] - arr[i];
            if (i != j && diff == n) return true;   // found the pair
            if (diff < n) j++;                      // widen the gap
            else i++;                               // shrink the gap
            if (i == j) j++;                        // keep j ahead of i
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(findPair(new int[]{5, 20, 3, 2, 50, 80}, 78)); // true
        System.out.println(findPair(new int[]{90, 70, 20, 80, 50}, 45));  // false
    }
}
