import java.util.ArrayList;
import java.util.List;

/*
 * Q2. Print Unique Rows in a Given Boolean Matrix
 * Companies: Amazon, Zoho
 *
 * Problem : Print each distinct row once, in the order of first appearance.
 * Example : [[1,1,0,1],[1,0,0,1],[1,1,0,1]]  ->  1 1 0 1 / 1 0 0 1
 *
 * Approach: Binary Trie (2 children: 0 and 1). Insert each row; if the row's path did not
 *           already end at a marked node, it is new -> print it.
 * Time: O(rows * cols)   Space: O(rows * cols)
 */
public class Q02_UniqueRowsBooleanMatrix {

    static class TrieNode {
        TrieNode[] child = new TrieNode[2];
        boolean isEnd;
    }

    static List<String> uniqueRows(int[][] matrix) {
        TrieNode root = new TrieNode();
        List<String> result = new ArrayList<>();
        for (int[] row : matrix) {
            TrieNode node = root;
            for (int bit : row) {
                if (node.child[bit] == null) node.child[bit] = new TrieNode();
                node = node.child[bit];
            }
            if (!node.isEnd) {                   // first time this row appears
                node.isEnd = true;
                StringBuilder sb = new StringBuilder();
                for (int bit : row) sb.append(bit).append(' ');
                result.add(sb.toString().trim());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 1, 0, 1}, {1, 0, 0, 1}, {1, 1, 0, 1}};
        for (String row : uniqueRows(matrix)) System.out.println(row);
    }
}
