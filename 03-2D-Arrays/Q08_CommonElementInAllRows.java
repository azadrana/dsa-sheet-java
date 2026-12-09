/*
 * Q8. Find a Common Element in all Rows of a Given Row-Wise Sorted Matrix
 * Companies: MAQ Software, Microsoft, VMWare
 *
 * Problem : Every row is sorted. Find any element present in all rows (else -1).
 * Example : [[1,2,3,4,5],[2,4,5,8,10],[3,5,7,9,11],[1,3,5,7,9]]  ->  5
 *
 * Approach: Keep a pointer at the END of each row (largest values).
 *           Find the minimum among the current pointed values. Every row whose value is
 *           bigger moves its pointer left. If all pointed values are equal -> answer.
 * Time: O(rows * cols)   Space: O(rows)
 */
public class Q08_CommonElementInAllRows {

    static int findCommon(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        int[] pointer = new int[rows];
        for (int i = 0; i < rows; i++) pointer[i] = cols - 1;   // start at last column

        while (true) {
            int minValue = Integer.MAX_VALUE;
            for (int i = 0; i < rows; i++) {
                minValue = Math.min(minValue, mat[i][pointer[i]]); // smallest current value
            }

            int equalCount = 0;
            for (int i = 0; i < rows; i++) {
                if (mat[i][pointer[i]] > minValue) {
                    pointer[i]--;                     // move bigger values left
                    if (pointer[i] < 0) return -1;    // a row ran out -> no common element
                } else {
                    equalCount++;
                }
            }
            if (equalCount == rows) return minValue;  // all rows point to same value
        }
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3, 4, 5}, {2, 4, 5, 8, 10}, {3, 5, 7, 9, 11}, {1, 3, 5, 7, 9}};
        System.out.println(findCommon(mat)); // 5
    }
}
