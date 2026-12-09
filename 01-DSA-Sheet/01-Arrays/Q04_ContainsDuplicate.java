import java.util.HashSet;

/*
 * Q4. Contains Duplicate  (LeetCode 217)
 * Companies: Amazon
 *
 * Problem : Return true if any value appears at least twice in the array.
 * Example : [1, 2, 3, 1]  ->  true
 *
 * Approach: Use a HashSet. If a number is already in the set, it is a duplicate.
 * Time: O(n)   Space: O(n)
 */
public class Q04_ContainsDuplicate {

    static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();  // numbers we have already seen

        for (int num : nums) {
            if (seen.contains(num)) return true;  // seen before -> duplicate found
            seen.add(num);                        // remember this number
        }
        return false;                             // no duplicates at all
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1})); // true
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4})); // false
    }
}
