/*
 * Q7. Find the Maximum Repeating Number in O(n) Time and O(1) Extra Space
 * Companies: Accolite, Amazon
 *
 * Problem : Array of size n with values in range [0, k-1] (k <= n). Find the most frequent value.
 * Example : [2, 3, 3, 5, 3, 4, 1, 7], k = 8  ->  3
 *
 * Approach: For each value v, add k to arr[v % k]. After this, arr[i] / k = count of i.
 *           (arr[i] % k still gives the original value, so nothing is lost.)
 * Time: O(n)   Space: O(1)
 */
public class Q07_MaxRepeatingNumberO1Space {

    static int maxRepeating(int[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            arr[arr[i] % k] += k;                 // count value arr[i] % k
        }
        int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) maxIndex = i;   // biggest count
        }
        for (int i = 0; i < arr.length; i++) arr[i] %= k;   // restore original array
        return maxIndex;
    }

    public static void main(String[] args) {
        System.out.println(maxRepeating(new int[]{2, 3, 3, 5, 3, 4, 1, 7}, 8)); // 3
    }
}
