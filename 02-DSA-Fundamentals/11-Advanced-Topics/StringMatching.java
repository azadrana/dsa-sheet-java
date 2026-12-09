/*
 * String Matching: find a pattern inside a text
 *
 * 1. Naive      : try every start position, compare char by char. O(n * m)
 * 2. KMP        : precompute LPS (longest proper prefix that is also a suffix) for the pattern.
 *                 On a mismatch, jump using LPS instead of restarting. O(n + m)
 * 3. Rabin-Karp : compare HASHES of the window and the pattern; rolling hash updates in O(1).
 *                 O(n + m) average, check characters on hash match to avoid false positives.
 *
 * LPS example: pattern "ABABCABAB"
 *   index : 0 1 2 3 4 5 6 7 8
 *   char  : A B A B C A B A B
 *   lps   : 0 0 1 2 0 1 2 3 4
 */
import java.util.*;

public class StringMatching {

    static List<Integer> naive(String text, String pattern) {
        List<Integer> found = new ArrayList<>();
        for (int start = 0; start + pattern.length() <= text.length(); start++) {
            int j = 0;
            while (j < pattern.length() && text.charAt(start + j) == pattern.charAt(j)) j++;
            if (j == pattern.length()) found.add(start);
        }
        return found;
    }

    static int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        int length = 0;                           // length of the current matching prefix
        int i = 1;
        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                lps[i++] = ++length;              // extend the prefix
            } else if (length > 0) {
                length = lps[length - 1];         // fall back to a shorter prefix
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    static List<Integer> kmp(String text, String pattern) {
        List<Integer> found = new ArrayList<>();
        int[] lps = buildLps(pattern);
        int j = 0;                                // index in pattern
        for (int i = 0; i < text.length(); i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) {
                j = lps[j - 1];                   // mismatch: reuse what already matched
            }
            if (text.charAt(i) == pattern.charAt(j)) j++;
            if (j == pattern.length()) {          // full match ending at i
                found.add(i - j + 1);
                j = lps[j - 1];                   // keep searching for overlapping matches
            }
        }
        return found;
    }

    static List<Integer> rabinKarp(String text, String pattern) {
        List<Integer> found = new ArrayList<>();
        int n = text.length(), m = pattern.length();
        if (m > n) return found;
        final long BASE = 256, MOD = 1_000_000_007L;

        long highPower = 1;                       // BASE^(m-1) % MOD, to remove the leading char
        for (int i = 0; i < m - 1; i++) highPower = highPower * BASE % MOD;

        long patternHash = 0, windowHash = 0;
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + pattern.charAt(i)) % MOD;
            windowHash = (windowHash * BASE + text.charAt(i)) % MOD;
        }
        for (int start = 0; ; start++) {
            if (windowHash == patternHash && text.regionMatches(start, pattern, 0, m)) {
                found.add(start);                 // hash match confirmed by real comparison
            }
            if (start + m >= n) break;
            // roll: remove text[start], add text[start + m]
            windowHash = (windowHash - text.charAt(start) * highPower % MOD + MOD) % MOD;
            windowHash = (windowHash * BASE + text.charAt(start + m)) % MOD;
        }
        return found;
    }

    public static void main(String[] args) {
        String text = "ABABDABACDABABCABAB";
        String pattern = "ABABCABAB";
        System.out.println(Arrays.toString(buildLps(pattern)));   // [0, 0, 1, 2, 0, 1, 2, 3, 4]
        System.out.println(naive(text, pattern));                 // [10]
        System.out.println(kmp(text, pattern));                   // [10]
        System.out.println(rabinKarp(text, pattern));             // [10]
        System.out.println(kmp("aaaaa", "aa"));                   // [0, 1, 2, 3] (overlapping)
    }
}
