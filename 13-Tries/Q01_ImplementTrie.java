/*
 * Q1. Construct a Trie from Scratch (Insert, Search, StartsWith)  (LeetCode 208)
 * Companies: Accolite, Amazon, D-E-Shaw, FactSet, Microsoft
 *
 * Problem : Implement insert(word), search(word) and startsWith(prefix).
 * Example : insert "apple"; search "apple" -> true; search "app" -> false; startsWith "app" -> true
 *
 * Approach: Each TrieNode has 26 children (one per letter) and a flag isEnd.
 *           Walk/create nodes letter by letter.
 * Time: O(L) per operation   Space: O(total letters * 26)
 */
public class Q01_ImplementTrie {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;                              // a word ends here
    }

    static TrieNode root = new TrieNode();

    static void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.children[i] == null) node.children[i] = new TrieNode();   // create path
            node = node.children[i];
        }
        node.isEnd = true;                          // mark end of word
    }

    static TrieNode walk(String s) {               // follow s, null if path breaks
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            node = node.children[ch - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    static boolean search(String word) {
        TrieNode node = walk(word);
        return node != null && node.isEnd;          // must end exactly here
    }

    static boolean startsWith(String prefix) {
        return walk(prefix) != null;                // path exists
    }

    public static void main(String[] args) {
        insert("apple");
        System.out.println(search("apple"));    // true
        System.out.println(search("app"));      // false
        System.out.println(startsWith("app"));  // true
        insert("app");
        System.out.println(search("app"));      // true
    }
}
