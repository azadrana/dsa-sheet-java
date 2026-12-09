/*
 * Q9. Create a Matrix with Alternating Rectangles of O and X
 * Companies: MAQ, VMWare
 *
 * Problem : Fill an m x n matrix with rings (rectangles) alternating 'X' and 'O',
 *           outermost ring is 'X'.
 * Example : m = 5, n = 6 ->
 *           X X X X X X
 *           X O O O O X
 *           X O X X O X
 *           X O O O O X
 *           X X X X X X
 *
 * Approach: Same as spiral traversal. Fill one full ring with the current character,
 *           shrink the boundaries, then switch character.
 * Time: O(m * n)   Space: O(1) extra
 */
public class Q09_AlternatingRectanglesOX {

    static char[][] fill(int m, int n) {
        char[][] grid = new char[m][n];
        int top = 0, bottom = m - 1, left = 0, right = n - 1;
        char ch = 'X';                                         // outer ring

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) grid[top][j] = ch;       // top row
            for (int i = top; i <= bottom; i++) grid[i][right] = ch;     // right col
            for (int j = left; j <= right; j++) grid[bottom][j] = ch;    // bottom row
            for (int i = top; i <= bottom; i++) grid[i][left] = ch;      // left col
            top++; bottom--; left++; right--;                            // go inside
            ch = (ch == 'X') ? 'O' : 'X';                                // alternate
        }
        return grid;
    }

    public static void main(String[] args) {
        for (char[] row : fill(5, 6)) {
            StringBuilder sb = new StringBuilder();
            for (char c : row) sb.append(c).append(' ');
            System.out.println(sb.toString().trim());
        }
    }
}
