/*
 * Q12. Find Smallest Number with Given Number of Digits and Digit Sum
 * Companies: MAQ Software, OYO Rooms
 *
 * Problem : Smallest d-digit number whose digits add up to s (or "-1").
 * Example : s = 9, d = 2  ->  18      s = 20, d = 3  ->  299
 *
 * Approach: Greedy from the LAST digit: put the biggest possible digit (9) at the end.
 *           Keep 1 reserved for the first digit (no leading zero).
 * Time: O(d)   Space: O(d)
 */
public class Q12_SmallestNumberWithDigitSum {

    static String smallestNumber(int s, int d) {
        if (s > 9 * d || s == 0) return "-1";     // impossible
        char[] digits = new char[d];
        s -= 1;                                   // reserve 1 for the first digit

        for (int i = d - 1; i > 0; i--) {         // fill from the right
            int digit = Math.min(9, s);
            digits[i] = (char) ('0' + digit);
            s -= digit;
        }
        digits[0] = (char) ('0' + s + 1);         // first digit gets the rest + reserved 1
        return new String(digits);
    }

    public static void main(String[] args) {
        System.out.println(smallestNumber(9, 2));   // 18
        System.out.println(smallestNumber(20, 3));  // 299
    }
}
