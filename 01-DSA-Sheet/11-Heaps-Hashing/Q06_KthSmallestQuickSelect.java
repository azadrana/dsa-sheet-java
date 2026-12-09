/*
 * Q6. K'th Smallest/Largest Element in Unsorted Array (QuickSelect)
 * Companies: ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe
 *
 * Problem : Find the kth smallest element. (kth largest = (n-k+1)th smallest.)
 * Example : [7, 10, 4, 3, 20, 15], k = 3  ->  7
 *
 * Approach: QuickSelect (partition from QuickSort).
 *           After partitioning, the pivot is at its final sorted index p.
 *           If p == k-1 -> answer; if p > k-1 search left part only; else right part only.
 *           (Heap approach is in Arrays/Q19; QuickSelect is faster on average.)
 * Time: O(n) average, O(n^2) worst   Space: O(1)
 */
public class Q06_KthSmallestQuickSelect {

    static int kthSmallest(int[] arr, int k) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int p = partition(arr, low, high);
            if (p == k - 1) return arr[p];          // pivot is the kth smallest
            if (p > k - 1) high = p - 1;            // answer is on the left
            else low = p + 1;                       // answer is on the right
        }
        return -1;
    }

    // Lomuto partition: places pivot (last element) at its correct position
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {                   // smaller elements go to the left
                int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
                i++;
            }
        }
        int t = arr[i]; arr[i] = arr[high]; arr[high] = t;
        return i;
    }

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        System.out.println(kthSmallest(arr, 3));                                 // 7
        int[] arr2 = {7, 10, 4, 3, 20, 15};
        System.out.println("2nd largest: " + kthSmallest(arr2, arr2.length - 2 + 1)); // 15
    }
}
