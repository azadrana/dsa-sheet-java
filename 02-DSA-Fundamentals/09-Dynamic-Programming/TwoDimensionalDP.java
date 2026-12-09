/*
 * 2D DP classics: the state needs two indices (dp[i][j])
 *
 *  Unique paths in a grid : dp[r][c] = dp[r-1][c] + dp[r][c-1]
 *  LCS (two strings)      : equal chars -> dp[i-1][j-1] + 1, else max(dp[i-1][j], dp[i][j-1])
 *  Edit distance          : equal chars -> dp[i-1][j-1], else 1 + min(insert, delete, replace)
 *
 * For two strings, dp[i][j] usually means "answer for the first i chars of A and the
 * first j chars of B". Row 0 / column 0 = empty string (base cases).
 */
public class TwoDimensionalDP {

    // Robot moves only right or down in an m x n grid. How many paths? O(m*n)
    static int uniquePaths(int rows, int cols) {
        int[][] dp = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || c == 0) dp[r][c] = 1;          // first row/column: only one way
                else dp[r][c] = dp[r - 1][c] + dp[r][c - 1]; // came from above or from left
            }
        }
        return dp[rows - 1][cols - 1];
    }

    // Longest Common Subsequence. "abcde", "ace" -> 3 ("ace"). O(n*m)
    static int lcs(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];   // extra row/col for empty prefix
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;              // match: extend diagonal
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // drop a char from one string
                }
            }
        }
        return dp[a.length()][b.length()];
    }

    // Edit distance: minimum insert/delete/replace to turn `from` into `to`. O(n*m)
    static int editDistance(String from, String to) {
        int n = from.length(), m = to.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;   // delete all i chars
        for (int j = 0; j <= m; j++) dp[0][j] = j;   // insert all j chars
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (from.charAt(i - 1) == to.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];      // same char, no cost
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],              // replace
                                   Math.min(dp[i - 1][j],                  // delete
                                            dp[i][j - 1]));                // insert
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7));                 // 28
        System.out.println(lcs("abcde", "ace"));               // 3
        System.out.println(lcs("abc", "def"));                 // 0
        System.out.println(editDistance("horse", "ros"));      // 3
        System.out.println(editDistance("intention", "execution")); // 5
    }
}
