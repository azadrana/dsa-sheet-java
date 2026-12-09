/*
 * Q4. Maximum Difference of Zeros and Ones in a Binary String
 * Companies: Ola
 *
 * Problem : Find a substring where (number of 0s - number of 1s) is maximum.
 *           Return -1 if the string is all 1s.
 * Example : "11000010001"  ->  6
 *
 * Approach: Convert '0' -> +1, '1' -> -1 and run Kadane's algorithm (max subarray sum).
 * Time: O(n)   Space: O(1)
 */
public class Q04_MaxDiffZerosOnes {

    static int maxSubstring(String s) {
        int current = 0, best = Integer.MIN_VALUE;
        for (char ch : s.toCharArray()) {
            current += (ch == '0') ? 1 : -1;      // 0 helps, 1 hurts
            best = Math.max(best, current);
            if (current < 0) current = 0;         // restart
        }
        return best <= 0 ? -1 : best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubstring("11000010001")); // 6
        System.out.println(maxSubstring("111111"));      // -1
    }
}
