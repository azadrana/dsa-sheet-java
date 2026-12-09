/*
 * Q25. Palindrome Substring Queries
 * Companies: Amazon, Morgan Stanley, Ola Cabs, SAP Labs
 *
 * Problem : Answer many queries "is s[L..R] a palindrome?" quickly.
 * Example : s = "abaaabaaaba"; (0,10) -> yes, (5,8) -> no, (2,5) -> no, (5,9) -> yes
 *
 * Approach: Rolling hash. Precompute prefix hashes of s and of reverse(s).
 *           s[L..R] is a palindrome iff hash(s[L..R]) == hash of the same part in reverse(s),
 *           which is reverse[n-1-R .. n-1-L]. Each query is O(1).
 * Time: O(n) preprocessing, O(1) per query   Space: O(n)
 */
public class Q25_PalindromeSubstringQueries {

    static final long MOD = 1_000_000_007L, BASE = 131;
    static long[] forward, backward, power;
    static int n;

    static void preprocess(String s) {
        n = s.length();
        forward = new long[n + 1];
        backward = new long[n + 1];
        power = new long[n + 1];
        power[0] = 1;
        for (int i = 0; i < n; i++) {
            power[i + 1] = power[i] * BASE % MOD;
            forward[i + 1] = (forward[i] * BASE + s.charAt(i)) % MOD;             // prefix hash
            backward[i + 1] = (backward[i] * BASE + s.charAt(n - 1 - i)) % MOD;   // prefix hash of reverse
        }
    }

    static long getHash(long[] h, int l, int r) {          // hash of [l, r] inclusive
        return ((h[r + 1] - h[l] * power[r - l + 1]) % MOD + MOD) % MOD;
    }

    static boolean isPalindrome(int l, int r) {
        return getHash(forward, l, r) == getHash(backward, n - 1 - r, n - 1 - l);
    }

    public static void main(String[] args) {
        preprocess("abaaabaaaba");
        int[][] queries = {{0, 10}, {5, 8}, {2, 5}, {5, 9}};
        for (int[] q : queries) {
            System.out.print((isPalindrome(q[0], q[1]) ? "Yes" : "No") + " ");   // Yes No No Yes
        }
        System.out.println();
    }
}
