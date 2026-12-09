import java.util.LinkedList;
import java.util.Queue;

/*
 * Q15. First Non-Repeating Character in a Stream (Queue based approach)
 * Companies: Microsoft, Flipkart
 *
 * Problem : Characters arrive one by one. After each one, print the first character that
 *           has appeared only once so far, or '#' if none.
 * Example : "aabc"  ->  "a#bb"
 *
 * Approach: Count array + Queue. Add each char to the queue. Remove chars from the front
 *           while their count is > 1. The front (if any) is the answer.
 * Time: O(n)   Space: O(26)
 */
public class Q15_FirstNonRepeatingInStream {

    static String firstNonRepeating(String stream) {
        int[] count = new int[26];
        Queue<Character> queue = new LinkedList<>();
        StringBuilder result = new StringBuilder();

        for (char ch : stream.toCharArray()) {
            count[ch - 'a']++;
            queue.add(ch);
            while (!queue.isEmpty() && count[queue.peek() - 'a'] > 1) {
                queue.poll();                         // repeated -> remove from front
            }
            result.append(queue.isEmpty() ? '#' : queue.peek());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeating("aabc"));   // a#bb
        System.out.println(firstNonRepeating("zz"));     // z#
    }
}
