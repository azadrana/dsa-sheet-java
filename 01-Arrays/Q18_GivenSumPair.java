import java.util.Arrays;
import java.util.HashMap;

/*
 * Q18. Given Sum Pair (Two Sum)
 * Companies: Infosys, Amazon, Flipkart
 *
 * Problem : Find indices of two numbers that add up to target.
 * Example : [2, 7, 11, 15], target = 9  ->  [0, 1]
 *
 * Approach: HashMap of (number -> index). For each number, check if (target - number)
 *           was already seen.
 * Time: O(n)   Space: O(n)
 */
public class Q18_GivenSumPair {

    static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> indexOf = new HashMap<>();   // number -> its index

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];                     // partner we need
            if (indexOf.containsKey(needed)) {
                return new int[]{indexOf.get(needed), i};      // pair found
            }
            indexOf.put(nums[i], i);                           // store current number
        }
        return new int[]{-1, -1};                              // no pair
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
    }
}
