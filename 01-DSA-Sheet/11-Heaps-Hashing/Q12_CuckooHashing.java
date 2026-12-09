import java.util.Arrays;

/*
 * Q12. Cuckoo Hashing
 * Companies: Amazon
 *
 * Problem : Implement a hash table with O(1) WORST-case lookup.
 *
 * Approach: Two tables, two hash functions.
 *   A key can only live at table1[h1(key)] or table2[h2(key)], so lookup checks 2 places.
 *   Insert: put the key in its table1 slot; if occupied, kick out the old key ("cuckoo")
 *   and move it to its slot in the OTHER table, and so on. If this loops too long,
 *   rehash (here we just report failure to keep it simple).
 * Time: O(1) lookup/delete, amortized O(1) insert   Space: O(n)
 */
public class Q12_CuckooHashing {

    static final int SIZE = 11;
    static final int EMPTY = Integer.MIN_VALUE;
    static int[][] table = new int[2][SIZE];

    static int hash(int which, int key) {
        return which == 0 ? key % SIZE : (key / SIZE) % SIZE;   // two different hash functions
    }

    static boolean insert(int key) {
        int which = 0;
        for (int attempt = 0; attempt < 2 * SIZE; attempt++) {
            int pos = hash(which, key);
            if (table[which][pos] == EMPTY) {         // free slot -> done
                table[which][pos] = key;
                return true;
            }
            int evicted = table[which][pos];          // kick out the old key
            table[which][pos] = key;
            key = evicted;
            which = 1 - which;                        // evicted key goes to the other table
        }
        System.out.println("Cycle detected for key " + key + " -> rehash needed");
        return false;
    }

    static boolean contains(int key) {
        return table[0][hash(0, key)] == key || table[1][hash(1, key)] == key;   // only 2 checks
    }

    public static void main(String[] args) {
        for (int[] t : table) Arrays.fill(t, EMPTY);
        int[] keys = {20, 50, 53, 75, 100, 67, 105, 3, 36, 39};
        for (int key : keys) insert(key);

        System.out.println("contains 67? " + contains(67));   // true
        System.out.println("contains 40? " + contains(40));   // false
    }
}
