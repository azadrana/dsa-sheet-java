/*
 * Q7. Majority Element  (LeetCode 169)
 * Companies: Amazon, Google
 *
 * Problem : Find the element that appears more than n/2 times (or -1 if none).
 * Example : [2, 2, 1, 1, 1, 2, 2]  ->  2
 *
 * Approach: Boyer-Moore Voting.
 *   Keep a candidate and a counter. Same value -> count++, different -> count--.
 *   When count hits 0, pick the current element as the new candidate.
 *   Finally verify the candidate really appears > n/2 times.
 * Time: O(n)   Space: O(1)
 */
public class Q07_MajorityElement {

    static int majorityElement(int[] nums) {
        int candidate = 0, count = 0;
        for (int num : nums) {
            if (count == 0) candidate = num;          // choose new candidate
            count += (num == candidate) ? 1 : -1;     // vote for or against
        }

        int freq = 0;                                 // verification pass
        for (int num : nums) if (num == candidate) freq++;
        return freq > nums.length / 2 ? candidate : -1;
    }

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2})); // 2
        System.out.println(majorityElement(new int[]{1, 2, 3}));             // -1
    }
}
