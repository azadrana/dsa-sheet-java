/*
 * Q40. Count Palindromic Subsequences (top-down memo, mod 1e9+7)
 * Companies: Myntra
 *
 * Problem : Count all palindromic subsequences (positions matter, so "a","a" count twice).
 *           (Bottom-up version is in Strings/Q14.)
 * Example : "abcb" -> 6  ("a","b","c","b","bb","bcb"),   "aab" -> 4
 *
 * Approach: count(i, j) for s[i..j]:
 *   s[i] == s[j] : count(i+1, j) + count(i, j-1) + 1
 *   otherwise    : count(i+1, j) + count(i, j-1) - count(i+1, j-1)
 *   Memoize; keep results modulo 1e9+7 (add MOD before % to stay non-negative).
 * Time: O(n^2)   Space: O(n^2)
 */
public class Q40_CountPalindromicSubsequencesMod {

    static final long MOD = 1_000_000_007L;
    static long[][] memo;
    static String s;

    static long count(int i, int j) {
        if (i > j) return 0;
        if (i == j) return 1;
        if (memo[i][j] != -1) return memo[i][j];
        long result;
        if (s.charAt(i) == s.charAt(j)) {
            result = (count(i + 1, j) + count(i, j - 1) + 1) % MOD;
        } else {
            result = ((count(i + 1, j) + count(i, j - 1) - count(i + 1, j - 1)) % MOD + MOD) % MOD;
        }
        return memo[i][j] = result;
    }

    static long countPS(String str) {
        s = str;
        int n = s.length();
        memo = new long[n][n];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        return count(0, n - 1);
    }

    public static void main(String[] args) {
        System.out.println(countPS("abcb")); // 6
        System.out.println(countPS("aab"));  // 4
    }
}
