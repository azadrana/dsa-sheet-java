/*
 * Q21. Minimum Number of Merge Operations to Make an Array Palindrome
 * Companies: Amazon
 *
 * Problem : In one merge, replace two adjacent elements by their sum.
 *           Find the minimum merges to make the array a palindrome.
 * Example : [11, 14, 15, 99]  ->  3   (merge everything into 139)
 *           [1, 4, 5, 1]      ->  1   (merge 4 and 5 -> [1, 9, 1])
 *
 * Approach: Two pointers from both ends.
 *   - equal      -> move both inward
 *   - left small -> merge left with its next element (count++)
 *   - right small-> merge right with its previous element (count++)
 * Time: O(n)   Space: O(1)
 */
public class Q21_MinMergeOperationsPalindrome {

    static int minMerges(int[] arr) {
        int left = 0, right = arr.length - 1;
        int merges = 0;

        while (left < right) {
            if (arr[left] == arr[right]) {          // already matching
                left++;
                right--;
            } else if (arr[left] < arr[right]) {    // grow the left side
                left++;
                arr[left] += arr[left - 1];
                merges++;
            } else {                                // grow the right side
                right--;
                arr[right] += arr[right + 1];
                merges++;
            }
        }
        return merges;
    }

    public static void main(String[] args) {
        System.out.println(minMerges(new int[]{11, 14, 15, 99})); // 3
        System.out.println(minMerges(new int[]{1, 4, 5, 1}));     // 1
    }
}
