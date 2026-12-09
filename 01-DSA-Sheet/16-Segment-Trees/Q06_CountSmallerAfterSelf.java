import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q6. Count of Smaller Numbers After Self  (LeetCode 315)
 * Companies: Codenation, Google
 *
 * Problem : counts[i] = how many numbers to the RIGHT of nums[i] are smaller.
 * Example : [5, 2, 6, 1]  ->  [2, 1, 1, 0]
 *
 * Approach: Fenwick Tree over value ranks. Traverse from right to left:
 *           answer for nums[i] = number of already-inserted values with smaller rank,
 *           then insert nums[i]. Coordinate compression maps values to ranks 1..k.
 * Time: O(n log n)   Space: O(n)
 */
public class Q06_CountSmallerAfterSelf {

    static int[] bit;

    static void add(int i) { for (; i < bit.length; i += i & -i) bit[i]++; }

    static int sum(int i) {
        int s = 0;
        for (; i > 0; i -= i & -i) s += bit[i];
        return s;
    }

    static List<Integer> countSmaller(int[] nums) {
        int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();   // compression
        bit = new int[sorted.length + 1];
        Integer[] result = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(sorted, nums[i]) + 1;          // 1-based rank
            result[i] = sum(rank - 1);                                     // smaller values seen
            add(rank);
        }
        return new ArrayList<>(Arrays.asList(result));
    }

    public static void main(String[] args) {
        System.out.println(countSmaller(new int[]{5, 2, 6, 1})); // [2, 1, 1, 0]
    }
}
