import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q15. Count Distinct Elements in Every Window of Size k
 * Companies: Accolite, Amazon, Microsoft
 *
 * Problem : For every window of size k, count distinct numbers.
 * Example : [1, 2, 1, 3, 4, 2, 3], k = 4  ->  [3, 4, 4, 3]
 *
 * Approach: Sliding window + HashMap of counts. Add the new element, remove the element
 *           leaving the window (delete key when its count hits 0). map.size() = distinct.
 * Time: O(n)   Space: O(k)
 */
public class Q15_CountDistinctInWindow {

    static List<Integer> countDistinct(int[] arr, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            count.put(arr[i], count.getOrDefault(arr[i], 0) + 1);       // add new element
            if (i >= k) {                                               // remove old element
                int old = arr[i - k];
                count.put(old, count.get(old) - 1);
                if (count.get(old) == 0) count.remove(old);
            }
            if (i >= k - 1) result.add(count.size());                   // full window
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(countDistinct(new int[]{1, 2, 1, 3, 4, 2, 3}, 4)); // [3, 4, 4, 3]
    }
}
