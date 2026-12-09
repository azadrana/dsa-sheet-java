/*
 * Q22. Catalan Number
 * Companies: Amazon, Google
 *
 * Problem : nth Catalan number. Counts: unique BSTs with n keys, valid parentheses with n pairs,
 *           ways to triangulate a polygon, etc.
 * Example : C(0..5) = 1 1 2 5 14 42
 *
 * Approach: C(n) = sum over i = 0..n-1 of C(i) * C(n-1-i)
 *           (pick root i: i nodes on the left, n-1-i on the right).
 * Time: O(n^2)   Space: O(n)
 */
public class Q22_CatalanNumber {

    static long catalan(int n) {
        long[] c = new long[n + 1];
        c[0] = 1;
        for (int k = 1; k <= n; k++) {
            for (int i = 0; i < k; i++) c[k] += c[i] * c[k - 1 - i];   // left * right
        }
        return c[n];
    }

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int n = 0; n <= 5; n++) sb.append(catalan(n)).append(" ");
        System.out.println(sb.toString().trim()); // 1 1 2 5 14 42
    }
}
