/*
 * Q19. Transform One String to Another using Minimum Number of Given Operation
 * Companies: Directi
 *
 * Problem : Only allowed operation: pick any character of A and insert it at the front.
 *           Find minimum operations to convert A into B (or -1 if impossible).
 * Example : A = "EACBD", B = "EABCD"  ->  3
 *
 * Approach:
 *   1. If both strings don't have the same characters (counts), answer is -1.
 *   2. Scan both from the end. Characters of A that already match B's suffix in order
 *      can stay; every other character must be moved to the front (1 operation each).
 * Time: O(n)   Space: O(1)
 */
public class Q19_TransformStringMinOperations {

    static int minOps(String a, String b) {
        if (a.length() != b.length()) return -1;
        int[] count = new int[256];
        for (char ch : a.toCharArray()) count[ch]++;
        for (char ch : b.toCharArray()) count[ch]--;
        for (int c : count) if (c != 0) return -1;      // different characters -> impossible

        int operations = 0;
        int i = a.length() - 1, j = b.length() - 1;
        while (i >= 0) {
            if (a.charAt(i) != b.charAt(j)) {
                operations++;               // this char of A must be moved to front
            } else {
                j--;                        // matched, move in B too
            }
            i--;
        }
        return operations;
    }

    public static void main(String[] args) {
        System.out.println(minOps("EACBD", "EABCD")); // 3
        System.out.println(minOps("ABD", "BAD"));     // 1
    }
}
