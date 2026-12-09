/*
 * Q4. Find Position of the Only Set Bit
 * Companies: Microsoft
 *
 * Problem : If n has exactly one set bit, return its position (1-based from the right),
 *           otherwise return -1.
 * Example : 2 (10) -> 2,   8 (1000) -> 4,   5 (101) -> -1
 *
 * Approach: Check n is a power of two. Then shift right until n becomes 1, counting shifts.
 * Time: O(log n)   Space: O(1)
 */
public class Q04_PositionOfOnlySetBit {

    static int findPosition(int n) {
        if (n <= 0 || (n & (n - 1)) != 0) return -1;   // not exactly one set bit
        int position = 1;
        while ((n & 1) == 0) {                          // move right until the bit is at position 1
            n >>= 1;
            position++;
        }
        return position;
    }

    public static void main(String[] args) {
        System.out.println(findPosition(2)); // 2
        System.out.println(findPosition(8)); // 4
        System.out.println(findPosition(5)); // -1
    }
}
