import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Q11. Longest Increasing Subsequence (LIS)  (LeetCode 300)
 * Companies: Amazon, Google, Facebook, Fidelity International
 *
 * Problem : Length of the longest strictly increasing subsequence.
 * Example : [10, 9, 2, 5, 3, 7, 101, 18]  ->  4   (2, 3, 7, 18)
 *
 * Approach: Patience sorting / binary search.
 *   tails[k] = smallest possible tail of an increasing subsequence of length k+1.
 *   For each x: replace the first tail >= x (binary search), or append if x is bigger than all.
 *   Length of tails = answer. (Simple O(n^2) DP: dp[i] = 1 + max dp[j] for arr[j] < arr[i].)
 * Time: O(n log n)   Space: O(n)
 */
public class Q11_LongestIncreasingSubsequence {

    static int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int x : nums) {
            int pos = Collections.binarySearch(tails, x);
            if (pos < 0) pos = -(pos + 1);             // insertion point = first tail >= x
            if (pos == tails.size()) tails.add(x);     // extends the longest subsequence
            else tails.set(pos, x);                    // better (smaller) tail
        }
        return tails.size();
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18})); // 4
    }
}
