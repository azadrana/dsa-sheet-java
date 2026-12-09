import java.util.Arrays;

/*
 * Q3. Flood Fill Algorithm  (LeetCode 733)
 * Companies: Google, Adobe, Apple
 *
 * Problem : Starting from (sr, sc), recolor the connected region (same original color,
 *           4 directions) with newColor.
 * Example : [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, newColor = 2  ->  [[2,2,2],[2,2,0],[2,0,1]]
 *
 * Approach: DFS from the start cell, recoloring cells that have the original color.
 *           If newColor equals the original, nothing changes (avoid infinite recursion).
 * Time: O(rows * cols)   Space: O(rows * cols) recursion
 */
public class Q03_FloodFill {

    static int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int original = image[sr][sc];
        if (original != newColor) fill(image, sr, sc, original, newColor);
        return image;
    }

    static void fill(int[][] image, int r, int c, int original, int newColor) {
        if (r < 0 || c < 0 || r >= image.length || c >= image[0].length) return;
        if (image[r][c] != original) return;       // different color -> stop
        image[r][c] = newColor;
        fill(image, r + 1, c, original, newColor);
        fill(image, r - 1, c, original, newColor);
        fill(image, r, c + 1, original, newColor);
        fill(image, r, c - 1, original, newColor);
    }

    public static void main(String[] args) {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        System.out.println(Arrays.deepToString(floodFill(image, 1, 1, 2))); // [[2, 2, 2], [2, 2, 0], [2, 0, 1]]
    }
}
