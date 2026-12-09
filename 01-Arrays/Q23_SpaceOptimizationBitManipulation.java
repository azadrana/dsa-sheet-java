/*
 * Q23. Space Optimization Using Bit Manipulations
 * Companies: Amazon
 *
 * Problem : For all numbers in range [a, b], mark numbers that are multiples of 2 or 5,
 *           using as little memory as possible. Print the marked numbers.
 * Example : a = 2, b = 10  ->  2 4 5 6 8 10
 *
 * Approach: Instead of a boolean array (1 byte each), use an int array where each
 *           int stores 32 flags (1 bit each). Bit for number x is at:
 *             index = (x - a) / 32,  bit = (x - a) % 32
 * Time: O(b - a)   Space: O((b - a) / 32)
 */
public class Q23_SpaceOptimizationBitManipulation {

    static void setBit(int[] bits, int pos) {
        bits[pos / 32] |= (1 << (pos % 32));     // turn ON the bit at pos
    }

    static boolean isSet(int[] bits, int pos) {
        return (bits[pos / 32] & (1 << (pos % 32))) != 0; // check if the bit is ON
    }

    static void markMultiples(int a, int b) {
        int size = b - a + 1;
        int[] bits = new int[size / 32 + 1];     // 32 flags in each int

        for (int x = a; x <= b; x++) {
            if (x % 2 == 0 || x % 5 == 0) setBit(bits, x - a); // mark multiples of 2 or 5
        }

        StringBuilder sb = new StringBuilder();
        for (int x = a; x <= b; x++) {
            if (isSet(bits, x - a)) sb.append(x).append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        markMultiples(2, 10); // 2 4 5 6 8 10
    }
}
