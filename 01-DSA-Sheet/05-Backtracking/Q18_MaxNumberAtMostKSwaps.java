/*
 * Q18. Maximum Possible Number by doing at most K swaps
 * Companies: Amazon, Adobe, Accolite, Traveloka
 *
 * Problem : Swap any two digits at most k times to get the largest number.
 * Example : "1234567", k = 4  ->  "7654321"
 *           "3435335", k = 3  ->  "5543333"
 *
 * Approach: Backtracking. At position i, find the largest digit to its right.
 *           Swap i with EVERY position holding that largest digit (there may be several),
 *           recurse with k - 1, then swap back. If position i already has the largest digit,
 *           move to i + 1 without using a swap.
 * Time: O(n^k) roughly   Space: O(n)
 */
public class Q18_MaxNumberAtMostKSwaps {

    static String best;

    static String findMaximum(String number, int k) {
        best = number;
        solve(number.toCharArray(), k, 0);
        return best;
    }

    static void solve(char[] digits, int k, int index) {
        if (k == 0 || index == digits.length) return;

        char maxDigit = digits[index];
        for (int j = index + 1; j < digits.length; j++) {
            if (digits[j] > maxDigit) maxDigit = digits[j];       // largest digit on the right
        }
        if (maxDigit == digits[index]) {                          // already best here
            solve(digits, k, index + 1);
            return;
        }
        for (int j = digits.length - 1; j > index; j--) {
            if (digits[j] == maxDigit) {
                swap(digits, index, j);                           // bring max digit forward
                String current = new String(digits);
                if (current.compareTo(best) > 0) best = current;  // record improvement
                solve(digits, k - 1, index + 1);
                swap(digits, index, j);                           // undo
            }
        }
    }

    static void swap(char[] a, int i, int j) {
        char t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void main(String[] args) {
        System.out.println(findMaximum("1234567", 4)); // 7654321
        System.out.println(findMaximum("3435335", 3)); // 5543333
    }
}
