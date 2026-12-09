import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/*
 * Q10. Group Anagrams  (LeetCode 49)
 * Companies: Samsung, Adobe, Amazon
 *
 * Problem : Group words that are anagrams of each other.
 * Example : ["eat","tea","tan","ate","nat","bat"] -> [[eat,tea,ate],[tan,nat],[bat]]
 *
 * Approach: Anagrams become the same word when sorted ("eat" -> "aet").
 *           Use the sorted word as the HashMap key.
 * Time: O(n * k log k)   Space: O(n * k)
 */
public class Q10_GroupAnagrams {

    static List<List<String>> groupAnagrams(String[] words) {
        HashMap<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);                     // sorted form = group id
            groups.computeIfAbsent(key, x -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(words)); // groups (order may vary)
    }
}
