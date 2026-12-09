/*
 * Q8. Calculate Square of a Number without using *, / and pow()
 * Companies: Amazon
 *
 * Problem : Compute n^2 using only addition and bit operations.
 * Example : 5 -> 25,   -7 -> 49
 *
 * Approach: n * n = sum of (n << i) for every bit i set in n (binary multiplication).
 *           Example: 5 = 101 -> 5*5 = (5 << 0) + (5 << 2) = 5 + 20 = 25.
 * Time: O(log n)   Space: O(1)
 */
public class Q08_SquareWithoutMultiply {

    static long square(long n) {
        n = Math.abs(n);                     // square is the same for -n
        long result = 0, temp = n;
        int shift = 0;
        while (temp > 0) {
            if ((temp & 1) == 1) result += n << shift;   // add n * 2^shift
            temp >>= 1;
            shift++;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(square(5));  // 25
        System.out.println(square(-7)); // 49
    }
}
