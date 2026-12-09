import java.util.LinkedHashMap;
import java.util.Map;

/*
 * Q7. Print all the Duplicates in the Input String
 * Companies: Ola, Amdocs
 *
 * Problem : Print every character that occurs more than once, with its count.
 * Example : "geeksforgeeks"  ->  g=2 e=4 k=2 s=2
 *
 * Approach: Count each character using a LinkedHashMap (keeps first-seen order),
 *           then print those with count > 1.
 * Time: O(n)   Space: O(k) distinct characters
 */
public class Q07_PrintDuplicatesInString {

    static void printDuplicates(String s) {
        Map<Character, Integer> count = new LinkedHashMap<>();
        for (char ch : s.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);  // increase frequency
        }

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : count.entrySet()) {
            if (entry.getValue() > 1) {                    // appears more than once
                sb.append(entry.getKey()).append("=").append(entry.getValue()).append(" ");
            }
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        printDuplicates("geeksforgeeks"); // g=2 e=4 k=2 s=2
    }
}
