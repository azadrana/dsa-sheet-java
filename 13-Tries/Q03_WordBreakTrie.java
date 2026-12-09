/*
 * Q3. Word Break Problem (Trie solution)
 * Companies: Amazon, Google, Hike, IBM, MAQ Software, Microsoft, Walmart, Zoho
 *
 * Problem : Can the string be split into dictionary words?
 * Example : "ilikesamsung", dict {i, like, sam, sung, samsung, mobile, ice, cream, icecream, man, go, mango}
 *           -> true
 *
 * Approach: Put the dictionary in a Trie. dp[i] = can s[i..] be broken?
 *           From position i, walk the Trie along s; every time a word ends at position j
 *           and dp[j+1] is true, then dp[i] is true. (Trie avoids building substrings.)
 * Time: O(n^2)   Space: O(dictionary letters + n)
 */
public class Q03_WordBreakTrie {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    static TrieNode root = new TrieNode();

    static void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            if (node.children[ch - 'a'] == null) node.children[ch - 'a'] = new TrieNode();
            node = node.children[ch - 'a'];
        }
        node.isEnd = true;
    }

    static boolean wordBreak(String s) {
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[n] = true;                                    // empty suffix is fine
        for (int i = n - 1; i >= 0; i--) {
            TrieNode node = root;
            for (int j = i; j < n; j++) {
                node = node.children[s.charAt(j) - 'a'];
                if (node == null) break;                 // no dictionary word continues
                if (node.isEnd && dp[j + 1]) { dp[i] = true; break; }
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        String[] dict = {"i", "like", "sam", "sung", "samsung", "mobile", "ice", "cream", "icecream", "man", "go", "mango"};
        for (String w : dict) insert(w);
        System.out.println(wordBreak("ilikesamsung")); // true
        System.out.println(wordBreak("ilikesamsang")); // false
    }
}
