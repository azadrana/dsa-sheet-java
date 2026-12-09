/*
 * Q21. nCr (Binomial Coefficient) mod 1e9+7
 * Companies: Google
 *
 * Problem : Number of ways to choose r items from n.
 * Example : nCr(5, 2) = 10,   nCr(10, 3) = 120
 *
 * Approach: Pascal's triangle: C(n, r) = C(n-1, r-1) + C(n-1, r).
 *           1D array, update r from high to low so we use the previous row's values.
 * Time: O(n * r)   Space: O(r)
 */
public class Q21_NCr {

    static final int MOD = 1_000_000_007;

    static int nCr(int n, int r) {
        if (r > n) return 0;
        int[] c = new int[r + 1];
        c[0] = 1;                                         // C(i, 0) = 1
        for (int i = 1; i <= n; i++) {
            for (int j = Math.min(i, r); j > 0; j--) {
                c[j] = (c[j] + c[j - 1]) % MOD;           // Pascal's rule
            }
        }
        return c[r];
    }

    public static void main(String[] args) {
        System.out.println(nCr(5, 2));  // 10
        System.out.println(nCr(10, 3)); // 120
    }
}
