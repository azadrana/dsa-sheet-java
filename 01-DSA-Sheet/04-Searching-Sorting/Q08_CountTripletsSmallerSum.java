import java.util.Arrays;

/*
 * Q8. Count Triplets with Sum Smaller than a Given Value
 * Companies: Amazon, SAP Labs
 *
 * Problem : Count triplets (i < j < k) with arr[i] + arr[j] + arr[k] < sum.
 * Example : [5, 1, 3, 4, 7], sum = 12  ->  4
 *
 * Approach: Sort. Fix i, then two pointers j (left) and k (right).
 *   If arr[i]+arr[j]+arr[k] < sum, then every k' between j+1..k also works
 *   -> add (k - j) and move j. Otherwise move k left.
 * Time: O(n^2)   Space: O(1)
 */
public class Q08_CountTripletsSmallerSum {

    static long countTriplets(int[] arr, int sum) {
        Arrays.sort(arr);
        long count = 0;

        for (int i = 0; i < arr.length - 2; i++) {
            int j = i + 1, k = arr.length - 1;
            while (j < k) {
                if (arr[i] + arr[j] + arr[k] < sum) {
                    count += (k - j);    // all pairs (j, j+1..k) are valid
                    j++;
                } else {
                    k--;                 // sum too big
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countTriplets(new int[]{5, 1, 3, 4, 7}, 12)); // 4
        System.out.println(countTriplets(new int[]{-2, 0, 1, 3}, 2));    // 2
    }
}
