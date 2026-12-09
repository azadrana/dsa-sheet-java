import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * Q12. Word Break Problem using Backtracking (print all sentences)  (LeetCode 140)
 * Companies: (common in Amazon, Google)
 *
 * Problem : Break the string into dictionary words. Print all possible sentences.
 * Example : s = "catsanddog", dict = {cat, cats, and, sand, dog}
 *           -> ["cat sand dog", "cats and dog"]
 *
 * Approach: Backtracking. Try every prefix; if it is a dictionary word, add it to the
 *           current sentence and solve the remaining suffix.
 * Time: O(2^n) worst   Space: O(n)
 */
public class Q12_WordBreakBacktracking {

    static void wordBreak(String s, Set<String> dict, String sentence, List<String> result) {
        if (s.isEmpty()) {                                    // whole string used
            result.add(sentence.trim());
            return;
        }
        for (int len = 1; len <= s.length(); len++) {
            String prefix = s.substring(0, len);
            if (dict.contains(prefix)) {                      // valid word -> go deeper
                wordBreak(s.substring(len), dict, sentence + prefix + " ", result);
            }
        }
    }

    public static void main(String[] args) {
        Set<String> dict = Set.of("cat", "cats", "and", "sand", "dog");
        List<String> result = new ArrayList<>();
        wordBreak("catsanddog", dict, "", result);
        System.out.println(result); // [cat sand dog, cats and dog]
    }
}
