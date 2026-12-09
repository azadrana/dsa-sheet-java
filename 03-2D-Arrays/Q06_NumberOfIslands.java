/*
 * Q6. Find the Number of Islands (Using DFS)  (LeetCode 200)
 * Companies: Microsoft, Uber, Apple, Amazon
 *
 * Problem : Count groups of connected '1's (land). Connection is up/down/left/right.
 * Example : 11000
 *           11000
 *           00100   ->  3
 *           00011
 *
 * Approach: DFS. When we find a '1', it's a new island -> count++ and "sink" the whole
 *           island (turn all its cells to '0') using DFS so it is not counted again.
 * Time: O(m * n)   Space: O(m * n) recursion in worst case
 */
public class Q06_NumberOfIslands {

    static int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;              // new island found
                    sink(grid, i, j);     // remove the whole island
                }
            }
        }
        return count;
    }

    static void sink(char[][] grid, int row, int col) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) return;
        if (grid[row][col] != '1') return;   // water or already visited
        grid[row][col] = '0';                // mark visited
        sink(grid, row + 1, col);
        sink(grid, row - 1, col);
        sink(grid, row, col + 1);
        sink(grid, row, col - 1);
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(numIslands(grid)); // 3
    }
}
