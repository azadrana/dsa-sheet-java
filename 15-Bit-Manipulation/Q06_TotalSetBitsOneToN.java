/*
 * Q6. Count Total Set Bits in all Numbers from 1 to n
 * Companies: Microsoft
 *
 * Problem : Sum of set bits of every number from 1 to n.
 * Example : n = 4 -> 5   (1:1, 2:1, 3:2, 4:1),   n = 17 -> 35
 *
 * Approach: Count bit by bit. For bit i, the pattern of 0s and 1s repeats every 2^(i+1)
 *           numbers, with 2^i ones in each full cycle. Count over 0..n:
 *             fullCycles = (n + 1) / 2^(i+1)  -> fullCycles * 2^i ones
 *             remainder  = (n + 1) % 2^(i+1)  -> max(0, remainder - 2^i) extra ones
 * Time: O(log n)   Space: O(1)
 */
public class Q06_TotalSetBitsOneToN {

    static long countSetBits(long n) {
        long total = 0;
        for (long bit = 1; bit <= n; bit <<= 1) {             // bit = 2^i
            long cycle = bit << 1;                            // 2^(i+1)
            total += ((n + 1) / cycle) * bit;                 // full cycles
            total += Math.max(0, (n + 1) % cycle - bit);      // partial cycle
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(countSetBits(4));  // 5
        System.out.println(countSetBits(17)); // 35
    }
}
