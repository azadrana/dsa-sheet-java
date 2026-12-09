/*
 * Hashing Patterns (HashMap / HashSet turn O(n^2) searches into O(n))
 *
 * 1. Frequency count       -> map.merge(x, 1, Integer::sum)
 * 2. "Have I seen it?"     -> HashSet (duplicates, two sum)
 * 3. Grouping by a key     -> map.computeIfAbsent(key, k -> new ArrayList<>()).add(x)
 * 4. Prefix sum + map      -> count subarrays with sum k
 * 5. Set for O(1) lookups  -> longest consecutive sequence
 */
import java.util.*;

public class HashingPatterns {

    // 1. Character frequency, in order of first appearance
    static Map<Character, Integer> frequency(String text) {
        Map<Character, Integer> count = new LinkedHashMap<>();   // keeps insertion order
        for (char ch : text.toCharArray()) {
            count.merge(ch, 1, Integer::sum);                   // add 1 (or start at 1)
        }
        return count;
    }

    // 2. Two Sum: indices of two numbers adding to target. O(n)
    static int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> indexOf = new HashMap<>();         // value -> index
        for (int i = 0; i < numbers.length; i++) {
            int needed = target - numbers[i];
            if (indexOf.containsKey(needed)) {                   // partner seen earlier
                return new int[]{indexOf.get(needed), i};
            }
            indexOf.put(numbers[i], i);
        }
        return new int[]{-1, -1};
    }

    // 3. Group anagrams: words with the same sorted letters go together
    static Collection<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);                    // "eat" -> "aet"
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return groups.values();
    }

    // 4. Number of subarrays with sum == k (works with negatives). O(n)
    //    If prefix[j] - prefix[i] == k, the subarray (i, j] sums to k.
    static int subarraySumEqualsK(int[] numbers, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);                    // empty prefix
        int prefixSum = 0, count = 0;
        for (int value : numbers) {
            prefixSum += value;
            count += prefixCount.getOrDefault(prefixSum - k, 0);   // earlier prefixes that fit
            prefixCount.merge(prefixSum, 1, Integer::sum);
        }
        return count;
    }

    // 5. Longest consecutive sequence in O(n): only start counting at sequence starts
    static int longestConsecutive(int[] numbers) {
        Set<Integer> set = new HashSet<>();
        for (int value : numbers) set.add(value);
        int best = 0;
        for (int value : set) {
            if (set.contains(value - 1)) continue;      // not the start of a sequence
            int length = 1;
            while (set.contains(value + length)) length++;
            best = Math.max(best, length);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(frequency("banana"));                              // {b=1, a=3, n=2}
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        // [[eat, tea, ate], [tan, nat], [bat]]
        System.out.println(subarraySumEqualsK(new int[]{1, 2, 3, -2, 2}, 3)); // 4
        System.out.println(longestConsecutive(new int[]{100, 4, 200, 1, 3, 2})); // 4
    }
}
