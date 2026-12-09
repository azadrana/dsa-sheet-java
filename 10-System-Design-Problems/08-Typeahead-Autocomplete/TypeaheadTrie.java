/*
 * Typeahead / autocomplete with a TRIE that stores the TOP-K suggestions at every node.
 *   - Query time: walk the prefix (O(length)) and return the cached top-k → very fast.
 *   - Update time: when a term's count changes, refresh top-k along its path.
 * In production the trie is rebuilt offline from search logs (e.g. hourly) and served from memory/cache.
 */
import java.util.*;

public class TypeaheadTrie {

    static final int K = 3;

    static class Node {
        final Map<Character, Node> children = new TreeMap<>();
        final List<String> topK = new ArrayList<>();           // best suggestions for this prefix
    }

    final Node root = new Node();
    final Map<String, Integer> counts = new HashMap<>();

    void record(String term, int times) {
        counts.merge(term, times, Integer::sum);
        Node node = root;
        updateTopK(node, term);
        for (char c : term.toCharArray()) {
            node = node.children.computeIfAbsent(c, x -> new Node());
            updateTopK(node, term);
        }
    }

    private void updateTopK(Node node, String term) {
        if (!node.topK.contains(term)) node.topK.add(term);
        node.topK.sort(Comparator.comparingInt((String t) -> -counts.get(t)).thenComparing(t -> t));   // by count desc, then a-z
        if (node.topK.size() > K) node.topK.remove(node.topK.size() - 1);
    }

    List<String> suggest(String prefix) {
        Node node = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            node = node.children.get(c);
            if (node == null) return List.of();
        }
        return node.topK;
    }

    public static void main(String[] args) {
        TypeaheadTrie trie = new TypeaheadTrie();
        trie.record("java", 900);
        trie.record("javascript", 1200);
        trie.record("java interview questions", 400);
        trie.record("jaipur weather", 700);
        trie.record("jam recipe", 100);
        trie.record("python", 1500);

        for (String p : List.of("j", "ja", "jav", "java ", "py", "xyz"))
            System.out.println("'" + p + "' -> " + trie.suggest(p));

        trie.record("java interview questions", 1000);        // it is trending now
        System.out.println("after trending update, 'jav' -> " + trie.suggest("jav"));
    }
}
/* Expected output:
'j' -> [javascript, java, jaipur weather]
'ja' -> [javascript, java, jaipur weather]
'jav' -> [javascript, java, java interview questions]
'java ' -> [java interview questions]
'py' -> [python]
'xyz' -> []
after trending update, 'jav' -> [java interview questions, javascript, java]
*/
