/*
 * Q48. Mobile Numeric Keypad
 * Companies: Amazon, Microsoft
 *
 * Problem : Keypad  1 2 3 / 4 5 6 / 7 8 9 / * 0 #.  From a key you may press the same key or
 *           a key directly up/down/left/right (not * or #). Count numbers of length n.
 * Example : n = 1 -> 10,   n = 2 -> 36
 *
 * Approach: count[d] = numbers of the current length ending at digit d.
 *           next[d] = sum of count[x] for every x that can move to d (itself + neighbours).
 * Time: O(n * 10)   Space: O(10)
 */
public class Q48_MobileNumericKeypad {

    // allowed moves from each digit (including itself)
    static final int[][] MOVES = {
        {0, 8},          // 0
        {1, 2, 4},       // 1
        {2, 1, 3, 5},    // 2
        {3, 2, 6},       // 3
        {4, 1, 5, 7},    // 4
        {5, 2, 4, 6, 8}, // 5
        {6, 3, 5, 9},    // 6
        {7, 4, 8},       // 7
        {8, 5, 7, 9, 0}, // 8
        {9, 6, 8}        // 9
    };

    static long getCount(int n) {
        long[] count = new long[10];
        java.util.Arrays.fill(count, 1);                 // length 1: each digit once
        for (int len = 2; len <= n; len++) {
            long[] next = new long[10];
            for (int d = 0; d <= 9; d++) {
                for (int from : MOVES[d]) next[d] += count[from];   // moves are symmetric
            }
            count = next;
        }
        long total = 0;
        for (long c : count) total += c;
        return total;
    }

    public static void main(String[] args) {
        System.out.println(getCount(1)); // 10
        System.out.println(getCount(2)); // 36
    }
}
