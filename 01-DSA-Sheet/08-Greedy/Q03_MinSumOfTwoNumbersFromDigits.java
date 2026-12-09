import java.util.Arrays;

/*
 * Q3. Minimum Sum of Two Numbers Formed from Digits of an Array
 * Companies: Google
 *
 * Problem : Use all digits to form two numbers whose sum is minimum.
 * Example : [6, 8, 4, 5, 2, 3]  ->  604   (246 + 358)
 *
 * Approach: Sort the digits. Give digits alternately to the two numbers
 *           (smallest digits get the highest place values).
 * Time: O(n log n)   Space: O(1)
 */
public class Q03_MinSumOfTwoNumbersFromDigits {

    static long minSum(int[] digits) {
        Arrays.sort(digits);
        long first = 0, second = 0;
        for (int i = 0; i < digits.length; i++) {
            if (i % 2 == 0) first = first * 10 + digits[i];   // even index -> number 1
            else second = second * 10 + digits[i];            // odd index -> number 2
        }
        return first + second;
    }

    public static void main(String[] args) {
        System.out.println(minSum(new int[]{6, 8, 4, 5, 2, 3})); // 604
        System.out.println(minSum(new int[]{5, 3, 0, 7, 4}));    // 82
    }
}
