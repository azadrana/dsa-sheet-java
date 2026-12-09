import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q31. Alien Dictionary
 * Companies: Samsung
 *
 * Problem : Words are sorted in an alien language that uses the first k letters of the
 *           English alphabet. Find an order of the letters.
 * Example : ["baa", "abcd", "abca", "cab", "cad"], k = 4  ->  "bdac"
 *
 * Approach: Compare each pair of ADJACENT words; the first different letter gives an edge
 *           (letter from word1 comes before letter from word2). Then topological sort.
 * Time: O(total characters + k)   Space: O(k^2)
 */
public class Q31_AlienDictionary {

    static String findOrder(String[] words, int k) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < k; i++) adj.add(new ArrayList<>());
        int[] inDegree = new int[k];

        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i], b = words[i + 1];
            for (int j = 0; j < Math.min(a.length(), b.length()); j++) {
                if (a.charAt(j) != b.charAt(j)) {                // first difference
                    adj.get(a.charAt(j) - 'a').add(b.charAt(j) - 'a');
                    inDegree[b.charAt(j) - 'a']++;
                    break;
                }
            }
        }

        Queue<Integer> queue = new LinkedList<>();               // Kahn's topological sort
        for (int i = 0; i < k; i++) if (inDegree[i] == 0) queue.add(i);
        StringBuilder order = new StringBuilder();
        while (!queue.isEmpty()) {
            int letter = queue.poll();
            order.append((char) ('a' + letter));
            for (int next : adj.get(letter)) if (--inDegree[next] == 0) queue.add(next);
        }
        return order.toString();
    }

    public static void main(String[] args) {
        System.out.println(findOrder(new String[]{"baa", "abcd", "abca", "cab", "cad"}, 4)); // bdac
    }
}
