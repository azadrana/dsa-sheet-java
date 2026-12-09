import java.util.Arrays;

/*
 * Q4. Rotate Image  (LeetCode 48)
 * Companies: Microsoft, Paytm, Samsung, Adobe
 *
 * Problem : Rotate an n x n matrix by 90 degrees clockwise, in place.
 * Example : [[1,2,3],[4,5,6],[7,8,9]]  ->  [[7,4,1],[8,5,2],[9,6,3]]
 *
 * Approach: Rotation clockwise = Transpose + Reverse every row.
 * Time: O(n^2)   Space: O(1)
 */
public class Q04_RotateImage {

    static void rotate(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {                 // step 1: transpose (swap across diagonal)
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int[] row : matrix) {                    // step 2: reverse each row
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotate(matrix);
        System.out.println(Arrays.deepToString(matrix)); // [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
    }
}
