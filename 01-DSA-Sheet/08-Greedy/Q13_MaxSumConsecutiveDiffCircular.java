import java.util.Arrays;

/*
 * Q13. Maximize Sum of Consecutive Differences in a Circular Array
 * Companies: Maccafe
 *
 * Problem : Arrange elements in a circle to maximize |a1-a2| + |a2-a3| + ... + |an-a1|.
 * Example : [4, 2, 1, 8]  ->  18   (arrangement 1 8 2 4: 7 + 6 + 2 + 3)
 *
 * Approach: Sort and alternate small and large numbers (1, 8, 2, 4).
 *           Each large number in the bigger half is counted twice with + and each small
 *           number twice with -, so answer = 2 * (sum of bigger half - sum of smaller half).
 * Time: O(n log n)   Space: O(1)
 */
public class Q13_MaxSumConsecutiveDiffCircular {

    static long maxSum(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        long sum = 0;
        for (int i = 0; i < n / 2; i++) {
            sum -= 2L * arr[i];            // small numbers subtracted twice
            sum += 2L * arr[n - 1 - i];    // big numbers added twice
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{4, 2, 1, 8}));  // 18
        System.out.println(maxSum(new int[]{10, 12}));      // 4
    }
}
