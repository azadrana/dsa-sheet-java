import java.util.HashMap;

/*
 * Q24. Subarray Sums Divisible by K  (LeetCode 974)
 * Companies: Snapdeal, Microsoft
 *
 * Problem : Count subarrays whose sum is divisible by k.
 * Example : [4, 5, 0, -2, -3, 1], k = 5  ->  7
 *
 * Approach: Prefix sum + remainder counting.
 *           If two prefix sums have the same remainder (mod k), the subarray between
 *           them is divisible by k. Count how many times each remainder appeared.
 * Time: O(n)   Space: O(k)
 */
public class Q24_SubarraySumDivisibleByK {

    static int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> remainderCount = new HashMap<>();
        remainderCount.put(0, 1);           // empty prefix has remainder 0
        int prefixSum = 0, count = 0;

        for (int num : nums) {
            prefixSum += num;
            int rem = ((prefixSum % k) + k) % k;          // keep remainder positive
            count += remainderCount.getOrDefault(rem, 0); // pairs with same remainder
            remainderCount.put(rem, remainderCount.getOrDefault(rem, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5)); // 7
    }
}
