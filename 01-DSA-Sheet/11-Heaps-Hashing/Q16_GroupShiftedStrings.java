import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q16. Group Shifted Strings  (LeetCode 249)
 * Companies: Oracle
 *
 * Problem : "abc" can shift to "bcd", ..., "xyz" (each letter moves by the same amount,
 *           z wraps to a). Group strings that belong to the same shifting sequence.
 * Example : [acd, dfg, wyz, yab, mop, bdfh, a, x, moqs]
 *        -> [[acd, dfg, wyz, yab, mop], [bdfh, moqs], [a, x]]
 *
 * Approach: Key = differences between consecutive letters (mod 26).
 *           "acd" -> (2,1), "dfg" -> (2,1). Same key -> same group (HashMap).
 * Time: O(total characters)   Space: O(total characters)
 */
public class Q16_GroupShiftedStrings {

    static List<List<String>> groupStrings(String[] words) {
        HashMap<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            StringBuilder key = new StringBuilder();
            for (int i = 1; i < word.length(); i++) {
                int diff = (word.charAt(i) - word.charAt(i - 1) + 26) % 26;   // wrap around
                key.append(diff).append(",");
            }
            groups.computeIfAbsent(key.toString(), x -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] words = {"acd", "dfg", "wyz", "yab", "mop", "bdfh", "a", "x", "moqs"};
        System.out.println(groupStrings(words));
    }
}
