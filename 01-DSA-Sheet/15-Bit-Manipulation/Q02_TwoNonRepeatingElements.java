import java.util.Arrays;

/*
 * Q2. Find the Two Non-Repeating Elements in an Array of Repeating Elements
 * Companies: Accolite, Amazon, FactSet, Google, MakeMyTrip, Microsoft, Qualcomm, Samsung
 *
 * Problem : Every number appears twice except two numbers. Find those two.
 * Example : [2, 4, 7, 9, 2, 4]  ->  [7, 9]
 *
 * Approach:
 *   1. XOR of all = a ^ b (pairs cancel out).
 *   2. Take any set bit of (a ^ b) — a and b differ at that bit. Use the rightmost:
 *      bit = xor & -xor.
 *   3. Split numbers into two groups by that bit and XOR each group -> a and b.
 * Time: O(n)   Space: O(1)
 */
public class Q02_TwoNonRepeatingElements {

    static int[] singleNumbers(int[] nums) {
        int xor = 0;
        for (int x : nums) xor ^= x;              // a ^ b
        int bit = xor & -xor;                     // rightmost set bit
        int a = 0, b = 0;
        for (int x : nums) {
            if ((x & bit) != 0) a ^= x;           // group with the bit set
            else b ^= x;                          // group without the bit
        }
        int[] result = {a, b};
        Arrays.sort(result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(singleNumbers(new int[]{2, 4, 7, 9, 2, 4}))); // [7, 9]
    }
}
