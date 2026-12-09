import java.util.ArrayList;
import java.util.List;

/*
 * Q47. Word Wrap (DP with printing the actual lines)
 * Companies: Microsoft
 *
 * Problem : Same as Strings/Q22 (minimize sum of squares of extra spaces, last line free),
 *           but also print which words go on each line.
 * Example : words = [3, 2, 2, 5], k = 6  ->  cost 10, lines: [1] [2 3] [4]  (word numbers)
 *
 * Approach: dp[i] = min cost for words i..n-1, and breakAt[i] = last word index of the
 *           first line in that best arrangement. Follow breakAt from 0 to print lines.
 * Time: O(n^2)   Space: O(n)
 */
public class Q47_WordWrapPrintLines {

    static void wordWrap(int[] words, int k) {
        int n = words.length;
        int[] dp = new int[n + 1], breakAt = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Integer.MAX_VALUE;
            int length = -1;
            for (int j = i; j < n; j++) {
                length += words[j] + 1;
                if (length > k) break;
                int extra = k - length;
                int cost = (j == n - 1) ? 0 : extra * extra + dp[j + 1];
                if (cost < dp[i]) {
                    dp[i] = cost;
                    breakAt[i] = j;              // line i..j is the best first line
                }
            }
        }
        System.out.println("cost = " + dp[0]);
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < n; i = breakAt[i] + 1) {
            StringBuilder line = new StringBuilder("[");
            for (int w = i; w <= breakAt[i]; w++) line.append(w + 1).append(w < breakAt[i] ? " " : "");
            lines.add(line.append("]").toString());
        }
        System.out.println(String.join(" ", lines));
    }

    public static void main(String[] args) {
        wordWrap(new int[]{3, 2, 2, 5}, 6); // cost = 10, [1] [2 3] [4]
    }
}
