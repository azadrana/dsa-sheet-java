import java.util.ArrayList;
import java.util.List;

/*
 * Q5. Find Shortest Unique Prefix for Every Word in a Given List
 * Companies: Microsoft, Google
 *
 * Problem : For each word, find the shortest prefix that no other word shares.
 *           (Assume no word is a prefix of another.)
 * Example : [zebra, dog, duck, dove]  ->  [z, dog, du, dov]
 *
 * Approach: Trie where every node stores 'count' = how many words pass through it.
 *           For a word, walk down until a node with count == 1 — that prefix is unique.
 * Time: O(total letters)   Space: O(total letters * 26)
 */
public class Q05_ShortestUniquePrefix {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int count;                                  // words passing through
    }

    static List<String> uniquePrefixes(String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char ch : word.toCharArray()) {
                if (node.children[ch - 'a'] == null) node.children[ch - 'a'] = new TrieNode();
                node = node.children[ch - 'a'];
                node.count++;
            }
        }
        List<String> result = new ArrayList<>();
        for (String word : words) {
            TrieNode node = root;
            StringBuilder prefix = new StringBuilder();
            for (char ch : word.toCharArray()) {
                node = node.children[ch - 'a'];
                prefix.append(ch);
                if (node.count == 1) break;         // only this word goes here
            }
            result.add(prefix.toString());
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(uniquePrefixes(new String[]{"zebra", "dog", "duck", "dove"})); // [z, dog, du, dov]
    }
}
