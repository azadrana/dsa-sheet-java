import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q4. Given a Sequence of Words, Print all Anagrams Together (Trie)
 * Companies: Amazon, D-E-Shaw, Goldman Sachs, Morgan Stanley, Snapdeal, Microsoft
 *
 * Problem : Group anagrams together.
 * Example : [cat, dog, tac, god, act]  ->  [cat, tac, act] [dog, god]
 *
 * Approach: Sort each word's letters and insert the sorted form into a Trie.
 *           The end node of that path stores the list of original words (the group).
 *           (HashMap version is in Strings/Q10.)
 * Time: O(n * k log k)   Space: O(n * k)
 */
public class Q04_PrintAnagramsTogether {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        List<String> words;                         // group stored at the end node
    }

    static List<List<String>> groupAnagrams(String[] words) {
        TrieNode root = new TrieNode();
        List<List<String>> groups = new ArrayList<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);                   // anagrams share the sorted form
            TrieNode node = root;
            for (char ch : letters) {
                if (node.children[ch - 'a'] == null) node.children[ch - 'a'] = new TrieNode();
                node = node.children[ch - 'a'];
            }
            if (node.words == null) {               // new group
                node.words = new ArrayList<>();
                groups.add(node.words);
            }
            node.words.add(word);
        }
        return groups;
    }

    public static void main(String[] args) {
        System.out.println(groupAnagrams(new String[]{"cat", "dog", "tac", "god", "act"})); // [[cat, tac, act], [dog, god]]
    }
}
