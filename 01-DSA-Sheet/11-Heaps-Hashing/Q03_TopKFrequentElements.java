import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q3. Top K Frequent Elements  (LeetCode 347)
 * Companies: Amazon, Microsoft
 *
 * Problem : Return the k most frequent elements.
 * Example : [1, 1, 1, 2, 2, 3], k = 2  ->  [1, 2]
 *
 * Approach: Bucket sort by frequency.
 *   1. Count frequencies with a HashMap.
 *   2. bucket[f] = list of numbers that appear f times.
 *   3. Walk buckets from the highest frequency down and collect k numbers.
 * Time: O(n)   Space: O(n)
 * (Heap alternative: min-heap of size k -> O(n log k).)
 */
public class Q03_TopKFrequentElements {

    static List<Integer> topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.put(num, freq.getOrDefault(num, 0) + 1);

        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) bucket.add(new ArrayList<>());
        for (int num : freq.keySet()) bucket.get(freq.get(num)).add(num);   // group by frequency

        List<Integer> result = new ArrayList<>();
        for (int f = nums.length; f >= 1 && result.size() < k; f--) {
            for (int num : bucket.get(f)) {
                if (result.size() < k) result.add(num);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)); // [1, 2]
    }
}
