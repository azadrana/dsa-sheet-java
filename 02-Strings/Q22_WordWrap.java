/*
 * Q22. Word Wrap
 * Companies: Microsoft
 *
 * Problem : Given word lengths and max line width k, arrange words in order so that
 *           the sum of squares of extra spaces at the end of every line (except the last)
 *           is minimum.
 * Example : words = [3, 2, 2, 5], k = 6  ->  10
 *           (line1: word1 -> 3 extra spaces, line2: word2 word3 -> 1 extra, line3: word4 last)
 *           cost = 3^2 + 1^2 = 10
 *
 * Approach: Dynamic Programming. dp[i] = min cost to arrange words i..n-1.
 *   Try putting words i..j on one line (if they fit), cost = extra^2 + dp[j+1]
 *   (cost is 0 if this is the last line).
 * Time: O(n^2)   Space: O(n)
 */
public class Q22_WordWrap {

    static int solveWordWrap(int[] words, int k) {
        int n = words.length;
        int[] dp = new int[n + 1];          // dp[n] = 0 (no words left)

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Integer.MAX_VALUE;
            int lineLength = -1;            // -1 so the first word adds no space
            for (int j = i; j < n; j++) {
                lineLength += words[j] + 1; // add word j (plus one space)
                if (lineLength > k) break;  // doesn't fit anymore

                int extra = k - lineLength;
                int cost = (j == n - 1) ? 0 : extra * extra + dp[j + 1]; // last line is free
                dp[i] = Math.min(dp[i], cost);
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        System.out.println(solveWordWrap(new int[]{3, 2, 2, 5}, 6)); // 10
    }
}
