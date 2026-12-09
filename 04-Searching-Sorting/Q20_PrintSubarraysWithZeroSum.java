import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q20. Print all Subarrays with 0 Sum
 * Companies: Paytm, Adobe
 *
 * Problem : Print start and end indexes of every subarray whose sum is 0.
 * Example : [6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7]  ->  5 subarrays: (0,10) (2,4) (2,6) (5,6) (6,9)
 *
 * Approach: Prefix sum + HashMap (prefixSum -> list of indexes where it occurred).
 *           If the same prefix sum appears at index i and j, then (i+1 .. j) sums to 0.
 * Time: O(n + number of answers)   Space: O(n)
 */
public class Q20_PrintSubarraysWithZeroSum {

    static List<int[]> findSubarrays(int[] arr) {
        HashMap<Integer, List<Integer>> seen = new HashMap<>();
        List<int[]> result = new ArrayList<>();
        seen.computeIfAbsent(0, k -> new ArrayList<>()).add(-1);  // sum 0 before the array starts

        int prefixSum = 0;
        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            if (seen.containsKey(prefixSum)) {
                for (int start : seen.get(prefixSum)) {
                    result.add(new int[]{start + 1, i});          // subarray (start+1 .. i)
                }
            }
            seen.computeIfAbsent(prefixSum, k -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        for (int[] range : findSubarrays(arr)) {
            System.out.print("(" + range[0] + "," + range[1] + ") ");
        }
        System.out.println();
    }
}
