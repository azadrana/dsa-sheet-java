import java.util.PriorityQueue;

/*
 * Q19. Rearrange Characters in a String such that No Two Adjacent are Same  (LeetCode 767)
 * Companies: Amazon, Microsoft
 *
 * Problem : Rearrange so no two neighbours are equal. Return "" if impossible.
 * Example : "aaabc"  ->  "abaca"  (any valid answer)
 *           "aaab"   ->  ""
 *
 * Approach: Greedy with a Max-Heap by frequency. Each step place the most frequent char
 *           that is different from the previous one; push the previous char back after
 *           one step (so it isn't used twice in a row).
 * Time: O(n log 26)   Space: O(26)
 */
public class Q19_RearrangeNoAdjacentSame {

    static String rearrange(String s) {
        int[] count = new int[26];
        for (char ch : s.toCharArray()) count[ch - 'a']++;

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]); // {char, count}
        for (int i = 0; i < 26; i++) if (count[i] > 0) maxHeap.add(new int[]{i, count[i]});

        StringBuilder result = new StringBuilder();
        int[] previous = null;                         // char used in the last step
        while (!maxHeap.isEmpty()) {
            int[] current = maxHeap.poll();            // most frequent available char
            result.append((char) ('a' + current[0]));
            current[1]--;
            if (previous != null && previous[1] > 0) maxHeap.add(previous);   // allowed again
            previous = current;
        }
        return result.length() == s.length() ? result.toString() : "";   // stuck -> impossible
    }

    public static void main(String[] args) {
        System.out.println(rearrange("aaabc"));          // acaba
        System.out.println("[" + rearrange("aaab") + "]"); // []
    }
}
