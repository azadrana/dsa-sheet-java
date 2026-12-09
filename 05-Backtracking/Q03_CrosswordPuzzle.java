import java.util.ArrayList;
import java.util.List;

/*
 * Q3. Crossword Puzzle (HackerRank)
 * Companies: Microsoft
 *
 * Problem : A 10x10 grid has '+' (blocked) and '-' (empty). Fill the empty slots with the
 *           given words (horizontally or vertically) so that all words fit.
 * Example : see main() — words "LONDON;DELHI;ICELAND;ANKARA"
 *
 * Approach: Backtracking. Take the next word, try to place it at every cell, both
 *           horizontally and vertically. If it fits, place it, recurse for the next word,
 *           and undo the placement if the recursion fails.
 * Time: exponential (small grid, few words)   Space: O(words)
 */
public class Q03_CrosswordPuzzle {

    static boolean solve(char[][] grid, List<String> words, int index) {
        if (index == words.size()) return true;              // all words placed
        String word = words.get(index);

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                for (int dir = 0; dir < 2; dir++) {          // 0 = horizontal, 1 = vertical
                    if (canPlace(grid, word, r, c, dir)) {
                        boolean[] changed = place(grid, word, r, c, dir);   // place word
                        if (solve(grid, words, index + 1)) return true;
                        remove(grid, word, r, c, dir, changed);             // undo
                    }
                }
            }
        }
        return false;
    }

    static boolean canPlace(char[][] grid, String word, int r, int c, int dir) {
        for (int i = 0; i < word.length(); i++) {
            int row = r + (dir == 1 ? i : 0), col = c + (dir == 0 ? i : 0);
            if (row >= 10 || col >= 10) return false;                       // out of grid
            if (grid[row][col] != '-' && grid[row][col] != word.charAt(i)) return false;
        }
        // the slot must end exactly at the word's end (no empty cell right after or before)
        int beforeRow = r - (dir == 1 ? 1 : 0), beforeCol = c - (dir == 0 ? 1 : 0);
        int afterRow = r + (dir == 1 ? word.length() : 0), afterCol = c + (dir == 0 ? word.length() : 0);
        if (beforeRow >= 0 && beforeCol >= 0 && grid[beforeRow][beforeCol] != '+') return false;
        if (afterRow < 10 && afterCol < 10 && grid[afterRow][afterCol] != '+') return false;
        return true;
    }

    static boolean[] place(char[][] grid, String word, int r, int c, int dir) {
        boolean[] changed = new boolean[word.length()];      // remember which cells were empty
        for (int i = 0; i < word.length(); i++) {
            int row = r + (dir == 1 ? i : 0), col = c + (dir == 0 ? i : 0);
            if (grid[row][col] == '-') {
                grid[row][col] = word.charAt(i);
                changed[i] = true;
            }
        }
        return changed;
    }

    static void remove(char[][] grid, String word, int r, int c, int dir, boolean[] changed) {
        for (int i = 0; i < word.length(); i++) {
            int row = r + (dir == 1 ? i : 0), col = c + (dir == 0 ? i : 0);
            if (changed[i]) grid[row][col] = '-';            // only clear what we filled
        }
    }

    public static void main(String[] args) {
        String[] rows = {
            "+-++++++++", "+-++++++++", "+-++++++++", "+-----++++", "+-+++-++++",
            "+-+++-++++", "+++++-++++", "++------++", "+++++-++++", "+++++-++++"
        };
        char[][] grid = new char[10][];
        for (int i = 0; i < 10; i++) grid[i] = rows[i].toCharArray();
        List<String> words = new ArrayList<>(List.of("LONDON", "DELHI", "ICELAND", "ANKARA"));

        if (solve(grid, words, 0)) {
            for (char[] row : grid) System.out.println(new String(row));
        }
    }
}
