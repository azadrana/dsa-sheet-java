import java.util.ArrayList;
import java.util.List;

/*
 * Q18. Rabin-Karp Algorithm for Pattern Searching
 * Companies: Microsoft
 *
 * Problem : Find all starting indexes where pattern occurs in text.
 * Example : text = "GEEKS FOR GEEKS", pattern = "GEEK"  ->  [0, 10]
 *
 * Approach: Rolling hash. Compute hash of the pattern and of each window of text.
 *           Slide the window: remove the leftmost char's contribution, add the new char.
 *           Only when hashes match, compare characters to confirm.
 * Time: O(n + m) average, O(n*m) worst   Space: O(1)
 */
public class Q18_RabinKarp {

    static final int BASE = 256;          // number of characters in alphabet
    static final int MOD = 101;           // a prime to keep hash small

    static List<Integer> search(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int n = text.length(), m = pattern.length();
        if (m > n) return result;

        int h = 1;                                         // BASE^(m-1) % MOD
        for (int i = 0; i < m - 1; i++) h = (h * BASE) % MOD;

        int patternHash = 0, windowHash = 0;
        for (int i = 0; i < m; i++) {                      // hash of first window & pattern
            patternHash = (BASE * patternHash + pattern.charAt(i)) % MOD;
            windowHash = (BASE * windowHash + text.charAt(i)) % MOD;
        }

        for (int i = 0; i <= n - m; i++) {
            if (patternHash == windowHash && text.startsWith(pattern, i)) {
                result.add(i);                             // hash match + real match
            }
            if (i < n - m) {                               // roll the hash to next window
                windowHash = (BASE * (windowHash - text.charAt(i) * h) + text.charAt(i + m)) % MOD;
                if (windowHash < 0) windowHash += MOD;     // keep it positive
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(search("GEEKS FOR GEEKS", "GEEK")); // [0, 10]
    }
}
