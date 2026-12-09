import java.util.List;
import java.util.Set;
import java.util.HashSet;

/*
 * Q13. Word Break  (LeetCode 139)
 * Companies: Amazon, Google, Microsoft, Walmart, Apple, IBM
 *
 * Problem : Can s be segmented into dictionary words?
 * Example : s = "leetcode", dict = [leet, code]  ->  true
 *
 * Approach: dp[i] = true if s[0..i-1] can be segmented.
 *           dp[i] = true if some j < i has dp[j] true AND s[j..i-1] is a word.
 * Time: O(n^2) substring checks   Space: O(n)
 */
public class Q13_WordBreakDP {

    static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;                                   // empty prefix
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {   // prefix ok + last word ok
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public static void main(String[] args) {
        System.out.println(wordBreak("leetcode", List.of("leet", "code")));                    // true
        System.out.println(wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat"))); // false
    }
}
