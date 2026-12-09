/*
 * Q9. Greedy Algorithm for Egyptian Fraction
 *
 * Problem : Write a fraction nr/dr as a sum of distinct unit fractions (1/x).
 * Example : 6/14  ->  1/3 + 1/11 + 1/231
 *
 * Approach: Greedy: take the largest unit fraction <= nr/dr, which is 1/ceil(dr/nr).
 *           Subtract it and repeat with the remainder.
 *           nr/dr - 1/x = (nr*x - dr) / (dr*x)
 * Time: depends on the fraction   Space: O(1)
 */
public class Q09_EgyptianFraction {

    static String egyptian(long nr, long dr) {
        StringBuilder result = new StringBuilder();
        while (nr != 0) {
            long x = (dr + nr - 1) / nr;          // ceil(dr / nr)
            result.append("1/").append(x);
            nr = nr * x - dr;                     // remaining numerator
            dr = dr * x;                          // remaining denominator
            if (nr != 0) result.append(" + ");
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(egyptian(6, 14));  // 1/3 + 1/11 + 1/231
        System.out.println(egyptian(2, 3));   // 1/2 + 1/6
    }
}
