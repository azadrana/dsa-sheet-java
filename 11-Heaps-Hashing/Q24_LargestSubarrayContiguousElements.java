import java.util.HashSet;

/*
 * Q24. Length of the Largest Subarray with Contiguous Elements
 * Companies: Amazon, Intuit, Microsoft
 *
 * Problem : Longest subarray whose elements (distinct) can be rearranged into a run of
 *           consecutive numbers.
 * Example : [10, 12, 11]  ->  3;   [1, 56, 58, 57, 90, 92, 94, 93, 91, 45]  ->  5
 *
 * Approach: For each start i, extend j. Keep max and min and a HashSet for duplicates.
 *           If no duplicate and (max - min == j - i), the subarray is contiguous.
 * Time: O(n^2)   Space: O(n)
 */
public class Q24_LargestSubarrayContiguousElements {

    static int findLength(int[] arr) {
        int best = 1;
        for (int i = 0; i < arr.length; i++) {
            HashSet<Integer> seen = new HashSet<>();
            int min = arr[i], max = arr[i];
            for (int j = i; j < arr.length; j++) {
                if (!seen.add(arr[j])) break;                 // duplicate -> stop
                min = Math.min(min, arr[j]);
                max = Math.max(max, arr[j]);
                if (max - min == j - i) best = Math.max(best, j - i + 1);   // contiguous run
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(findLength(new int[]{10, 12, 11}));                          // 3
        System.out.println(findLength(new int[]{1, 56, 58, 57, 90, 92, 94, 93, 91, 45})); // 5
    }
}
