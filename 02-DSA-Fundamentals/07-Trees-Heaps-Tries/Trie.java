/*
 * Trie (Prefix Tree)
 * Each node has up to 26 children (one per letter) and a flag "a word ends here".
 *
 *   insert "car", "cat", "cart":
 *        (root)
 *          c
 *          a
 *        /   \
 *       r*    t*        (* = end of word)
 *       |
 *       t*
 *
 *   insert / search / startsWith : O(L) where L = word length (independent of how many words!)
 *   Space: O(total characters * 26) in the worst case
 * Uses: autocomplete, spell check, prefix counting, word search, IP routing.
 */
import java.util.*;

public class Trie {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;
        int prefixCount;          // how many words pass through this node
    }

    private final TrieNode root = new TrieNode();

    void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (node.children[index] == null) node.children[index] = new TrieNode();  // create path
            node = node.children[index];
            node.prefixCount++;
        }
        node.isEndOfWord = true;
    }

    boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;       // path exists AND a word ends here
    }

    boolean startsWith(String prefix) {
        return findNode(prefix) != null;               // path exists is enough
    }

    int countWordsWithPrefix(String prefix) {
        TrieNode node = findNode(prefix);
        return node == null ? 0 : node.prefixCount;
    }

    // Autocomplete: all words starting with prefix (DFS below the prefix node)
    List<String> wordsWithPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        TrieNode node = findNode(prefix);
        if (node != null) collect(node, new StringBuilder(prefix), result);
        return result;
    }

    private void collect(TrieNode node, StringBuilder path, List<String> result) {
        if (node.isEndOfWord) result.add(path.toString());
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                path.append((char) ('a' + i));
                collect(node.children[i], path, result);
                path.deleteCharAt(path.length() - 1);   // backtrack
            }
        }
    }

    private TrieNode findNode(String text) {
        TrieNode node = root;
        for (char ch : text.toCharArray()) {
            node = node.children[ch - 'a'];
            if (node == null) return null;             // path breaks
        }
        return node;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        for (String word : new String[]{"car", "cat", "cart", "dog"}) trie.insert(word);

        System.out.println(trie.search("car"));              // true
        System.out.println(trie.search("ca"));               // false (prefix only)
        System.out.println(trie.startsWith("ca"));           // true
        System.out.println(trie.countWordsWithPrefix("car")); // 2 (car, cart)
        System.out.println(trie.wordsWithPrefix("ca"));      // [car, cart, cat]
    }
}
