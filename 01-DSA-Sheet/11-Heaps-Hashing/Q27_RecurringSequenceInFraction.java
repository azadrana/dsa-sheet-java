import java.util.HashMap;

/*
 * Q27. Find the Recurring Sequence in a Fraction
 * Companies: MAQ Software
 *
 * Problem : For numerator/denominator, print the repeating part of the decimal (or "" if none).
 * Example : 8/3 -> "6"  (2.666...),  50/22 -> "27"  (2.272727...),  11/2 -> ""
 *
 * Approach: Long division. Store each remainder with the position where it appeared
 *           (HashMap). When a remainder repeats, digits from its first position repeat forever.
 * Time: O(denominator)   Space: O(denominator)
 */
public class Q27_RecurringSequenceInFraction {

    static String recurring(int numerator, int denominator) {
        StringBuilder digits = new StringBuilder();
        HashMap<Integer, Integer> seenAt = new HashMap<>();
        int remainder = numerator % denominator;

        while (remainder != 0 && !seenAt.containsKey(remainder)) {
            seenAt.put(remainder, digits.length());   // where this remainder started
            remainder *= 10;
            digits.append(remainder / denominator);   // next decimal digit
            remainder %= denominator;
        }
        return remainder == 0 ? "" : digits.substring(seenAt.get(remainder));
    }

    public static void main(String[] args) {
        System.out.println(recurring(8, 3));    // 6
        System.out.println(recurring(50, 22));  // 27
        System.out.println("[" + recurring(11, 2) + "]"); // []
    }
}
