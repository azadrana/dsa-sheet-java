/*
 * Q11. Count Inversions of an Array
 * Companies: Adobe, Amazon, BankBazaar, Flipkart, Microsoft, Myntra, MakeMyTrip
 *
 * Problem : Count pairs (i < j) with arr[i] > arr[j].
 * Example : [2, 4, 1, 3, 5]  ->  3   ((2,1), (4,1), (4,3))
 *
 * Approach: Modified Merge Sort. While merging two sorted halves, if left[i] > right[j],
 *           then ALL remaining elements in the left half are also > right[j]
 *           -> add (mid - i + 1) inversions.
 * Time: O(n log n)   Space: O(n)
 */
public class Q11_CountInversions {

    static long countInversions(int[] arr, int left, int right) {
        if (left >= right) return 0;
        int mid = (left + right) / 2;
        long count = countInversions(arr, left, mid);     // inversions in left half
        count += countInversions(arr, mid + 1, right);    // inversions in right half
        count += merge(arr, left, mid, right);            // cross inversions
        return count;
    }

    static long merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        long count = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                count += (mid - i + 1);      // arr[i..mid] are all bigger than arr[j]
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        System.arraycopy(temp, 0, arr, left, temp.length);   // copy back sorted part
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 3, 5};
        System.out.println(countInversions(arr, 0, arr.length - 1)); // 3
    }
}
