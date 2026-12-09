import java.util.Arrays;

/*
 * Q22. Arrange Numbers to Form the Biggest Number  (LeetCode 179)
 * Companies: Barclays
 *
 * Problem : Arrange non-negative integers so they form the largest number.
 * Example : [3, 30, 34, 5, 9]  ->  "9534330"
 *
 * Approach: Custom sort. For two numbers a and b, put a first if (a + b) > (b + a)
 *           as strings. Example: "9" + "34" = "934" > "349".
 * Time: O(n log n * k) where k = digits   Space: O(n)
 */
public class Q22_LargestNumber {

    static String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) strs[i] = String.valueOf(nums[i]); // convert to strings

        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b)); // bigger combination first

        if (strs[0].equals("0")) return "0";                  // all numbers were zero

        StringBuilder result = new StringBuilder();
        for (String s : strs) result.append(s);               // join everything
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(largestNumber(new int[]{3, 30, 34, 5, 9})); // 9534330
    }
}
