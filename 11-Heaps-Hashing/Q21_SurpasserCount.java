import java.util.Arrays;

/*
 * Q21. Find Surpasser Count of Each Element in Array
 * Companies: Amazon, Morgan Stanley, Ola Cabs, SAP Labs
 *
 * Problem : Surpasser of arr[i] = a greater element to its RIGHT. Count them for every element.
 * Example : [2, 7, 5, 3, 0, 8, 1]  ->  [4, 1, 1, 1, 2, 0, 0]
 *
 * Approach: Merge sort on indexes (like counting inversions).
 *   While merging two sorted halves (ascending), when we take an element from the LEFT half,
 *   every element still remaining in the RIGHT half is greater -> add that count.
 * Time: O(n log n)   Space: O(n)
 */
public class Q21_SurpasserCount {

    static int[] arr, count, index;

    static int[] surpasserCount(int[] input) {
        arr = input;
        int n = arr.length;
        count = new int[n];
        index = new int[n];
        for (int i = 0; i < n; i++) index[i] = i;
        mergeSort(0, n - 1);
        return count;
    }

    static void mergeSort(int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(left, mid);
        mergeSort(mid + 1, right);

        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (arr[index[i]] < arr[index[j]]) {
                count[index[i]] += right - j + 1;    // all remaining right elements are bigger
                temp[k++] = index[i++];
            } else {
                temp[k++] = index[j++];
            }
        }
        while (i <= mid) temp[k++] = index[i++];
        while (j <= right) temp[k++] = index[j++];
        System.arraycopy(temp, 0, index, left, temp.length);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(surpasserCount(new int[]{2, 7, 5, 3, 0, 8, 1})));
        // [4, 1, 1, 1, 2, 0, 0]
    }
}
