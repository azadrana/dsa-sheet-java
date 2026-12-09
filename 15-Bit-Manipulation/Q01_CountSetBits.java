/*
 * Q1. Count Set Bits in an Integer
 * Companies: Adobe, Apple
 *
 * Problem : Count the number of 1 bits in n.
 * Example : 6 (110) -> 2,   13 (1101) -> 3
 *
 * Approach: Brian Kernighan's trick: n & (n - 1) removes the LOWEST set bit.
 *           Repeat until n becomes 0; the number of steps = number of set bits.
 * Time: O(number of set bits)   Space: O(1)
 */
public class Q01_CountSetBits {

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);     // remove lowest 1 bit
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSetBits(6));  // 2
        System.out.println(countSetBits(13)); // 3
    }
}
