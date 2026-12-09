import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/*
 * Q30. Word Ladder  (LeetCode 127)
 * Companies: Microsoft
 *
 * Problem : Change one letter at a time (each intermediate word must be in the list).
 *           Length of the shortest transformation sequence from begin to end (0 if impossible).
 * Example : hit -> cog with [hot,dot,dog,lot,log,cog]  ->  5  (hit hot dot dog cog)
 *
 * Approach: BFS where each word is a node and words differing by one letter are connected.
 *           For a word, try all 26 letters at every position; if the new word is in the set,
 *           it's a neighbour (remove it from the set = mark visited).
 * Time: O(N * L * 26)   Space: O(N)
 */
public class Q30_WordLadder {

    static int ladderLength(String begin, String end, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(end)) return 0;
        Queue<String> queue = new LinkedList<>();
        queue.add(begin);
        int steps = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                char[] word = queue.poll().toCharArray();
                for (int pos = 0; pos < word.length; pos++) {
                    char original = word[pos];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        word[pos] = ch;
                        String next = new String(word);
                        if (next.equals(end)) return steps + 1;      // reached target
                        if (words.remove(next)) queue.add(next);     // valid & unvisited
                    }
                    word[pos] = original;                            // restore letter
                }
            }
            steps++;                                                 // next BFS level
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"))); // 5
        System.out.println(ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")));        // 0
    }
}
