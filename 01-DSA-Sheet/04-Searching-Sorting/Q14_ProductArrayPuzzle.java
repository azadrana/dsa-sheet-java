import java.util.Arrays;

/*
 * Q14. Product of Array Except Itself (Product Array Puzzle)
 * Companies: Accolite, Amazon, D-E-Shaw, Intuit, Morgan Stanley, Opera, Microsoft, Flipkart
 *
 * Problem : result[i] = product of all elements except arr[i], without division.
 * Example : [10, 3, 5, 6, 2]  ->  [180, 600, 360, 300, 900]
 *
 * Approach: Prefix product from the left and suffix product from the right.
 *           (Same idea as Arrays/Q12 — revise both together.)
 * Time: O(n)   Space: O(1) extra
 */
public class Q14_ProductArrayPuzzle {

    static long[] productExceptSelf(int[] arr) {
        int n = arr.length;
        long[] result = new long[n];

        long left = 1;
        for (int i = 0; i < n; i++) {
            result[i] = left;          // product of everything before i
            left *= arr[i];
        }
        long right = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= right;        // multiply product of everything after i
            right *= arr[i];
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{10, 3, 5, 6, 2})));
        // [180, 600, 360, 300, 900]
    }
}
