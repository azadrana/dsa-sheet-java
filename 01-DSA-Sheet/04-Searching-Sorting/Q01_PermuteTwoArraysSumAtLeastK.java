import java.util.Arrays;

/*
 * Q1. Permute Two Arrays such that Sum of Every Pair is Greater or Equal to K
 * Companies: Samsung
 *
 * Problem : Can we rearrange A and B so that A[i] + B[i] >= k for every i?
 * Example : A = [2, 1, 3], B = [7, 8, 9], k = 10  ->  Yes  (1+9, 2+8, 3+7)
 *
 * Approach: Greedy. Pair the smallest of A with the largest of B.
 *           Sort A ascending and B descending, then check every pair.
 * Time: O(n log n)   Space: O(1)
 */
public class Q01_PermuteTwoArraysSumAtLeastK {

    static boolean isPossible(int[] a, int[] b, int k) {
        Arrays.sort(a);                       // smallest first
        Arrays.sort(b);                       // we will read b from the end (largest first)
        int n = a.length;

        for (int i = 0; i < n; i++) {
            if (a[i] + b[n - 1 - i] < k) return false;  // this pair fails
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPossible(new int[]{2, 1, 3}, new int[]{7, 8, 9}, 10) ? "Yes" : "No");       // Yes
        System.out.println(isPossible(new int[]{1, 2, 2, 1}, new int[]{3, 3, 3, 4}, 5) ? "Yes" : "No"); // No
    }
}
