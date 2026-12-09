import java.util.HashSet;

/*
 * Q26. Subarrays with Distinct Elements (sum of lengths)
 * Companies: Microsoft, Ola, eBay
 *
 * Problem : Find the sum of lengths of all subarrays whose elements are all distinct.
 * Example : [1, 2, 3]  ->  10   ([1],[2],[3] = 3, [1,2],[2,3] = 4, [1,2,3] = 3)
 *
 * Approach: Two pointers + HashSet. For each start i, extend j as far as elements stay
 *           distinct. If the window [i, j) has length L, it contributes 1 + 2 + ... + L
 *           (all subarrays starting at i). Then remove arr[i] and move i.
 * Time: O(n)   Space: O(n)
 */
public class Q26_SubarraysWithDistinctElements {

    static long sumOfLengths(int[] arr) {
        HashSet<Integer> window = new HashSet<>();
        long total = 0;
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            while (j < arr.length && !window.contains(arr[j])) {
                window.add(arr[j]);          // extend while distinct
                j++;
            }
            long len = j - i;
            total += len * (len + 1) / 2;    // subarrays starting at i: lengths 1..len
            window.remove(arr[i]);           // move start forward
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(sumOfLengths(new int[]{1, 2, 3}));    // 10
        System.out.println(sumOfLengths(new int[]{1, 2, 1}));    // 7
    }
}
