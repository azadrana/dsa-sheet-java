/*
 * Q9. Divide Two Integers without using Multiplication, Division and Mod  (LeetCode 29)
 * Companies: Microsoft
 *
 * Problem : Return the integer quotient (truncated towards zero).
 * Example : 10 / 3 -> 3,   43 / -8 -> -5
 *
 * Approach: Work with positive longs. Subtract the LARGEST (divisor << k) that fits,
 *           add (1 << k) to the quotient, and repeat — like long division in binary.
 *           Handle overflow: Integer.MIN_VALUE / -1 -> Integer.MAX_VALUE.
 * Time: O(log^2 n)   Space: O(1)
 */
public class Q09_DivideWithoutOperators {

    static int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;   // overflow
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend), b = Math.abs((long) divisor);
        long quotient = 0;

        while (a >= b) {
            int shift = 0;
            while (a >= (b << (shift + 1))) shift++;   // biggest b * 2^shift <= a
            a -= b << shift;
            quotient += 1L << shift;
        }
        return (int) (negative ? -quotient : quotient);
    }

    public static void main(String[] args) {
        System.out.println(divide(10, 3));   // 3
        System.out.println(divide(43, -8));  // -5
    }
}
