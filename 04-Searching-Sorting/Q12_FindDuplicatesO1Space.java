import java.util.ArrayList;
import java.util.List;

/*
 * Q12. Find Duplicates in O(n) Time and O(1) Extra Space  (LeetCode 442)
 * Companies: Amazon, D-E-Shaw, Flipkart, Paytm, Qualcomm, Zoho
 *
 * Problem : Elements are in range 1..n. Find all elements that appear twice.
 * Example : [4, 3, 2, 7, 8, 2, 3, 1]  ->  [2, 3]
 *
 * Approach: Use the array itself as a "visited" marker.
 *           For value v, look at index v-1. If it is already negative, v is a duplicate;
 *           otherwise make it negative.
 * Time: O(n)   Space: O(1) extra
 */
public class Q12_FindDuplicatesO1Space {

    static List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1;              // where this value points
            if (nums[index] < 0) result.add(index + 1);     // visited before -> duplicate
            else nums[index] = -nums[index];                // mark visited
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicates(new int[]{4, 3, 2, 7, 8, 2, 3, 1})); // [2, 3]
    }
}
