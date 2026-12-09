/*
 * Q3. Program to Find Whether a Number is a Power of Two
 * Companies: Adobe
 *
 * Problem : Is n = 2^k for some k >= 0?
 * Example : 1 -> true, 16 -> true, 18 -> false
 *
 * Approach: A power of two has exactly ONE set bit, so n & (n - 1) == 0 (and n > 0).
 * Time: O(1)   Space: O(1)
 */
public class Q03_PowerOfTwo {

    static boolean isPowerOfTwo(long n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(1));  // true
        System.out.println(isPowerOfTwo(16)); // true
        System.out.println(isPowerOfTwo(18)); // false
    }
}
