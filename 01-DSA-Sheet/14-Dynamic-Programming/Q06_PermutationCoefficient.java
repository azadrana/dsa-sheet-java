/*
 * Q6. Permutation Coefficient P(n, k)
 * Companies: Amazon
 *
 * Problem : P(n, k) = n! / (n-k)!  (number of ordered arrangements of k out of n), mod 1e9+7.
 * Example : P(10, 2) = 90,   P(10, 3) = 720
 *
 * Approach: P(n, k) = n * (n-1) * ... * (n-k+1). Multiply k terms with modulo.
 *           (DP form: P(n, k) = P(n-1, k) + k * P(n-1, k-1).)
 * Time: O(k)   Space: O(1)
 */
public class Q06_PermutationCoefficient {

    static final long MOD = 1_000_000_007L;

    static long permutationCoeff(int n, int k) {
        long result = 1;
        for (int i = 0; i < k; i++) result = result * (n - i) % MOD;   // n * (n-1) * ...
        return result;
    }

    public static void main(String[] args) {
        System.out.println(permutationCoeff(10, 2)); // 90
        System.out.println(permutationCoeff(10, 3)); // 720
    }
}
