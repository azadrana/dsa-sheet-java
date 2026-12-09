/*
 * Bit Manipulation Basics
 *   &  AND : 1 only if both bits are 1        5 & 3 = 101 & 011 = 001 = 1
 *   |  OR  : 1 if either bit is 1             5 | 3 = 111 = 7
 *   ^  XOR : 1 if bits are different          5 ^ 3 = 110 = 6     (x ^ x = 0, x ^ 0 = x)
 *   ~  NOT : flips all bits                   ~5 = -6 (two's complement)
 *   << left shift  : x << k = x * 2^k
 *   >> right shift : x >> k = x / 2^k (keeps the sign),  >>> fills with 0
 */
public class BitManipulationBasics {

    static boolean isBitSet(int n, int i) { return (n & (1 << i)) != 0; }
    static int setBit(int n, int i)       { return n | (1 << i); }
    static int clearBit(int n, int i)     { return n & ~(1 << i); }
    static int toggleBit(int n, int i)    { return n ^ (1 << i); }

    static boolean isEven(int n)          { return (n & 1) == 0; }          // last bit 0
    static boolean isPowerOfTwo(int n)    { return n > 0 && (n & (n - 1)) == 0; }  // exactly one 1-bit

    // Count 1-bits: n & (n-1) removes the lowest 1-bit (Brian Kernighan)
    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    // Every number appears twice except one: XOR everything (pairs cancel out)
    static int singleNumber(int[] numbers) {
        int result = 0;
        for (int value : numbers) result ^= value;
        return result;
    }

    // All subsets using bitmasks: mask bit i = 1 means "element i is included"
    static void printSubsets(char[] items) {
        int n = items.length;
        StringBuilder out = new StringBuilder();
        for (int mask = 0; mask < (1 << n); mask++) {
            out.append("{");
            for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) out.append(items[i]);
            out.append("} ");
        }
        System.out.println(out.toString().trim());
    }

    public static void main(String[] args) {
        System.out.println((5 & 3) + " " + (5 | 3) + " " + (5 ^ 3) + " " + (~5) + " " + (5 << 1) + " " + (5 >> 1)); // 1 7 6 -6 10 2
        System.out.println(isBitSet(5, 0) + " " + isBitSet(5, 1));     // true false
        System.out.println(setBit(5, 1) + " " + clearBit(5, 0) + " " + toggleBit(5, 2)); // 7 4 1
        System.out.println(isEven(10) + " " + isPowerOfTwo(16) + " " + isPowerOfTwo(18)); // true true false
        System.out.println(countSetBits(13));                          // 3 (1101)
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2}));    // 4
        System.out.println(Integer.toBinaryString(13) + " " + Integer.bitCount(13)); // 1101 3
        printSubsets(new char[]{'a', 'b', 'c'});   // {} {a} {b} {ab} {c} {ac} {bc} {abc}
    }
}
