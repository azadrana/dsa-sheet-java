import java.util.ArrayList;
import java.util.List;

/*
 * Q6. Implement a Phone Directory (search suggestions while typing)
 * Companies: Amazon, Microsoft, Snapdeal
 *
 * Problem : Given contact names and a query string, for every prefix of the query print all
 *           contacts starting with that prefix (in sorted order), or "0" if none.
 * Example : contacts [geeikistest, geeksforgeeks, geeksfortest], query "geeips"
 *           g    -> geeikistest geeksforgeeks geeksfortest
 *           ge   -> (same)    gee -> (same)
 *           geei -> geeikistest   geeip -> 0   geeips -> 0
 *
 * Approach: Insert all contacts into a Trie. For each prefix, walk to its node and DFS
 *           (children in a..z order) to collect all words below it.
 * Time: O(total letters + output)   Space: O(total letters * 26)
 */
public class Q06_PhoneDirectory {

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

    static void collect(TrieNode node, StringBuilder current, List<String> out) {
        if (node.isEnd) out.add(current.toString());
        for (int i = 0; i < 26; i++) {               // alphabetical order
            if (node.children[i] != null) {
                current.append((char) ('a' + i));
                collect(node.children[i], current, out);
                current.deleteCharAt(current.length() - 1);
            }
        }
    }

    static void displayContacts(String query) {
        TrieNode node = root;
        StringBuilder prefix = new StringBuilder();
        for (char ch : query.toCharArray()) {
            prefix.append(ch);
            node = (node == null) ? null : node.children[ch - 'a'];
            List<String> matches = new ArrayList<>();
            if (node != null) collect(node, new StringBuilder(prefix), matches);
            System.out.println(prefix + " -> " + (matches.isEmpty() ? "0" : String.join(" ", matches)));
        }
    }

    public static void main(String[] args) {
        for (String c : new String[]{"geeikistest", "geeksforgeeks", "geeksfortest"}) insert(c);
        displayContacts("geeips");
    }
}
