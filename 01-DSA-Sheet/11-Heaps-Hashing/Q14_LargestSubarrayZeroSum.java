import java.util.HashMap;

/*
 * Q14. Largest Subarray with 0 Sum
 * Companies: Amazon, MakeMyTrip, Microsoft
 *
 * Problem : Length of the longest subarray whose sum is 0.
 * Example : [15, -2, 2, -8, 1, 7, 10, 23]  ->  5   ([-2, 2, -8, 1, 7])
 *
 * Approach: Prefix sum + HashMap of FIRST index where each prefix sum appeared.
 *           Same prefix sum at i and j -> subarray (i+1 .. j) sums to 0, length j - i.
 * Time: O(n)   Space: O(n)
 */
public class Q14_LargestSubarrayZeroSum {

    static int maxLen(int[] arr) {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);                     // prefix sum 0 before the array
        int sum = 0, best = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (firstIndex.containsKey(sum)) {
                best = Math.max(best, i - firstIndex.get(sum));  // zero-sum subarray
            } else {
                firstIndex.put(sum, i);            // keep only the first occurrence
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxLen(new int[]{15, -2, 2, -8, 1, 7, 10, 23})); // 5
    }
}
