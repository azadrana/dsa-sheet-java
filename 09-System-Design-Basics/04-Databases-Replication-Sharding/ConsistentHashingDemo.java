/*
 * Sharding keys across database/cache servers:
 *   - Modulo hashing (hash % N): adding one server moves almost every key.
 *   - Consistent hashing (ring + virtual nodes): adding one server moves only ~1/N of the keys.
 */
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

public class ConsistentHashingDemo {

    // Stable hash (MD5 → first 8 bytes as a long) so the result is the same on every JVM
    static long hash(String key) {
        try {
            byte[] d = MessageDigest.getInstance("MD5").digest(key.getBytes(StandardCharsets.UTF_8));
            long h = 0;
            for (int i = 0; i < 8; i++) h = (h << 8) | (d[i] & 0xff);
            return h;
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static class ConsistentHashRing {
        private final TreeMap<Long, String> ring = new TreeMap<>();   // position on ring → server
        private final int virtualNodes;
        ConsistentHashRing(int virtualNodes) { this.virtualNodes = virtualNodes; }

        void addServer(String server) {
            for (int i = 0; i < virtualNodes; i++) ring.put(hash(server + "#" + i), server);  // many points per server
        }
        void removeServer(String server) {
            for (int i = 0; i < virtualNodes; i++) ring.remove(hash(server + "#" + i));
        }
        String serverFor(String key) {
            Map.Entry<Long, String> e = ring.ceilingEntry(hash(key));   // first server clockwise
            return (e != null ? e : ring.firstEntry()).getValue();       // wrap around the ring
        }
    }

    static String modulo(String key, int servers) { return "S" + Math.floorMod(hash(key), servers); }

    public static void main(String[] args) {
        List<String> keys = new ArrayList<>();
        for (int i = 0; i < 10_000; i++) keys.add("user:" + i);

        // Modulo: 3 → 4 servers
        int movedModulo = 0;
        for (String k : keys) if (!modulo(k, 3).equals(modulo(k, 4))) movedModulo++;
        System.out.println("Modulo hashing, 3 -> 4 servers: " + (movedModulo * 100 / keys.size()) + "% of keys moved");

        // Consistent hashing: 3 → 4 servers
        ConsistentHashRing ring = new ConsistentHashRing(100);
        for (String s : List.of("S0", "S1", "S2")) ring.addServer(s);
        Map<String, String> before = new HashMap<>();
        Map<String, Integer> load = new TreeMap<>();
        for (String k : keys) { String s = ring.serverFor(k); before.put(k, s); load.merge(s, 1, Integer::sum); }
        System.out.println("Consistent hashing load (3 servers, 100 vnodes each): " + load);

        ring.addServer("S3");
        int moved = 0;
        Map<String, Integer> loadAfter = new TreeMap<>();
        for (String k : keys) {
            String s = ring.serverFor(k);
            loadAfter.merge(s, 1, Integer::sum);
            if (!s.equals(before.get(k))) {
                moved++;
                if (!s.equals("S3")) throw new AssertionError("keys should only move TO the new server");
            }
        }
        System.out.println("After adding S3: " + (moved * 100 / keys.size()) + "% of keys moved (all of them to S3)");
        System.out.println("New load: " + loadAfter);

        ring.removeServer("S1");
        System.out.println("S1 crashed: user:42 now served by " + ring.serverFor("user:42"));
    }
}
/* Expected output:
Modulo hashing, 3 -> 4 servers: 75% of keys moved
Consistent hashing load (3 servers, 100 vnodes each): {S0=3366, S1=3705, S2=2929}
After adding S3: 21% of keys moved (all of them to S3)
New load: {S0=2639, S1=2771, S2=2425, S3=2165}
S1 crashed: user:42 now served by S2
*/
