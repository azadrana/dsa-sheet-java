/*
 * Small building blocks used in many system designs:
 *   1. Snowflake ID   - unique, roughly time-sorted 64-bit ids without a central database
 *   2. Bloom filter   - "definitely not present" or "probably present", using very little memory
 *   3. Quorum (R + W > N) - read your latest write from replicated data
 */
import java.util.*;

public class BuildingBlocksDemo {

    // ---------- 1. Snowflake: 41 bits time | 10 bits machine | 12 bits sequence ----------
    static class Snowflake {
        static final long EPOCH = 1_704_067_200_000L;       // 2024-01-01 UTC, custom epoch
        final long machineId; long lastMs = -1; long sequence = 0;
        Snowflake(long machineId) { this.machineId = machineId; }

        long nextId(long nowMs) {                           // time passed in for a deterministic demo
            if (nowMs == lastMs) sequence = (sequence + 1) & 0xFFF;   // up to 4096 ids per ms per machine
            else sequence = 0;
            lastMs = nowMs;
            return ((nowMs - EPOCH) << 22) | (machineId << 12) | sequence;
        }
        static String decode(long id) {
            return "time=+" + (id >> 22) + "ms machine=" + ((id >> 12) & 0x3FF) + " seq=" + (id & 0xFFF);
        }
    }

    // ---------- 2. Bloom filter: k hash functions set k bits ----------
    static class BloomFilter {
        final BitSet bits; final int size; final int hashes;
        BloomFilter(int size, int hashes) { this.bits = new BitSet(size); this.size = size; this.hashes = hashes; }

        private int position(String item, int i) {          // double hashing: h1 + i*h2
            int h1 = item.hashCode();
            int h2 = (h1 >>> 16) | 1;
            return Math.floorMod(h1 + i * h2 * 31, size);
        }
        void add(String item) { for (int i = 0; i < hashes; i++) bits.set(position(item, i)); }
        boolean mightContain(String item) {
            for (int i = 0; i < hashes; i++) if (!bits.get(position(item, i))) return false;   // definitely absent
            return true;                                                                    // maybe present
        }
    }

    // ---------- 3. Quorum on N replicas ----------
    record Versioned(String value, int version) { }

    public static void main(String[] args) {
        System.out.println("1) Snowflake IDs");
        Snowflake gen = new Snowflake(7);
        long t = Snowflake.EPOCH + 1000;                    // 1 second after the epoch
        long a = gen.nextId(t), b = gen.nextId(t), c = gen.nextId(t + 1);
        System.out.println("  " + a + "  " + Snowflake.decode(a));
        System.out.println("  " + b + "  " + Snowflake.decode(b));
        System.out.println("  " + c + "  " + Snowflake.decode(c));
        System.out.println("  sorted by time: " + (a < b && b < c));

        System.out.println("\n2) Bloom filter (1000 bits, 3 hashes): are these usernames taken?");
        BloomFilter taken = new BloomFilter(1000, 3);
        for (String u : List.of("asha", "rahul", "priya", "vikram")) taken.add(u);
        for (String u : List.of("asha", "priya", "zoya", "kabir"))
            System.out.println("  " + u + " -> " + (taken.mightContain(u) ? "probably taken (check DB)" : "definitely free (no DB call)"));

        System.out.println("\n3) Quorum: N=3 replicas, W=2, R=2  (R + W > N)");
        List<Versioned> replicas = new ArrayList<>(List.of(new Versioned("v1", 1), new Versioned("v1", 1), new Versioned("v1", 1)));
        replicas.set(0, new Versioned("v2", 2));            // write reaches replicas 0 and 1 (W = 2)...
        replicas.set(1, new Versioned("v2", 2));            // ...replica 2 is still stale
        List<Versioned> read = List.of(replicas.get(1), replicas.get(2));   // read any 2 (R = 2): always overlaps the write set
        Versioned latest = Collections.max(read, Comparator.comparingInt(Versioned::version));
        System.out.println("  read from replicas 1 and 2 -> " + read + " -> newest = " + latest.value());
    }
}
/* Expected output:
1) Snowflake IDs
  4194332672  time=+1000ms machine=7 seq=0
  4194332673  time=+1000ms machine=7 seq=1
  4198526976  time=+1001ms machine=7 seq=0
  sorted by time: true

2) Bloom filter (1000 bits, 3 hashes): are these usernames taken?
  asha -> probably taken (check DB)
  priya -> probably taken (check DB)
  zoya -> definitely free (no DB call)
  kabir -> definitely free (no DB call)

3) Quorum: N=3 replicas, W=2, R=2  (R + W > N)
  read from replicas 1 and 2 -> [Versioned[value=v2, version=2], Versioned[value=v1, version=1]] -> newest = v2
*/
