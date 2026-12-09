/*
 * Q7. Copy Set Bits in a Range
 * Companies: Facebook
 *
 * Problem : Copy the set bits of y in positions l..r (1-based from the right) into x.
 * Example : x = 10 (1010), y = 13 (1101), l = 2, r = 3  ->  14 (1110)
 *
 * Approach: Build a mask with 1s in positions l..r:  ((1 << (r - l + 1)) - 1) << (l - 1).
 *           x | (y & mask) sets those bits of x that are set in y.
 * Time: O(1)   Space: O(1)
 */
public class Q07_CopySetBitsInRange {

    static int copySetBits(int x, int y, int l, int r) {
        int mask = ((1 << (r - l + 1)) - 1) << (l - 1);   // 1s from l to r
        return x | (y & mask);                            // copy only set bits of y in range
    }

    public static void main(String[] args) {
        System.out.println(copySetBits(10, 13, 2, 3)); // 14
        System.out.println(copySetBits(8, 7, 1, 2));   // 11
    }
}
