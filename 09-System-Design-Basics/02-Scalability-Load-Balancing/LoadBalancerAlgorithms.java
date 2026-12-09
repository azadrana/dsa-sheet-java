/*
 * Load balancing algorithms: which server should get the next request?
 *   1. Round robin           - take turns
 *   2. Weighted round robin  - bigger servers get more turns
 *   3. Least connections     - the server with the fewest active requests
 *   4. IP hash               - same client always goes to the same server (sticky sessions)
 */
import java.util.*;

public class LoadBalancerAlgorithms {

    static List<String> servers = List.of("S1", "S2", "S3");

    // 1. Round robin: counter % number of servers
    static class RoundRobin {
        private int next = 0;
        String pick() { return servers.get(next++ % servers.size()); }
    }

    // 2. Weighted round robin: repeat each server "weight" times in the rotation
    static class WeightedRoundRobin {
        private final List<String> rotation = new ArrayList<>();
        private int next = 0;
        WeightedRoundRobin(Map<String, Integer> weights) {
            weights.forEach((server, w) -> { for (int i = 0; i < w; i++) rotation.add(server); });
        }
        String pick() { return rotation.get(next++ % rotation.size()); }
    }

    // 3. Least connections: choose the minimum active count (ties → first server)
    static class LeastConnections {
        final Map<String, Integer> active = new LinkedHashMap<>();
        LeastConnections() { servers.forEach(s -> active.put(s, 0)); }
        String pick() {
            String best = Collections.min(active.entrySet(), Map.Entry.comparingByValue()).getKey();
            active.merge(best, 1, Integer::sum);         // request starts
            return best;
        }
        void finish(String server) { active.merge(server, -1, Integer::sum); }   // request ends
    }

    // 4. IP hash: hash(client ip) % servers
    static String ipHash(String clientIp) {
        return servers.get(Math.floorMod(clientIp.hashCode(), servers.size()));
    }

    public static void main(String[] args) {
        RoundRobin rr = new RoundRobin();
        StringJoiner a = new StringJoiner(" ");
        for (int i = 0; i < 6; i++) a.add(rr.pick());
        System.out.println("Round robin          : " + a);

        Map<String, Integer> weights = new LinkedHashMap<>();
        weights.put("S1", 3); weights.put("S2", 1); weights.put("S3", 1);       // S1 has 3x the CPU
        WeightedRoundRobin wrr = new WeightedRoundRobin(weights);
        StringJoiner b = new StringJoiner(" ");
        for (int i = 0; i < 10; i++) b.add(wrr.pick());
        System.out.println("Weighted (3:1:1)     : " + b);

        LeastConnections lc = new LeastConnections();
        String r1 = lc.pick(), r2 = lc.pick(), r3 = lc.pick();       // S1, S2, S3 each get one
        lc.finish(r2);                                               // S2's request completes quickly
        String r4 = lc.pick();
        System.out.println("Least connections    : " + r1 + " " + r2 + " " + r3 + " (S2 finished) -> " + r4 + "  active=" + lc.active);

        System.out.println("IP hash              : 10.1.1.7 -> " + ipHash("10.1.1.7") + ", 10.1.1.7 again -> " + ipHash("10.1.1.7")
                + ", 10.1.1.8 -> " + ipHash("10.1.1.8"));
    }
}
/* Expected output:
Round robin          : S1 S2 S3 S1 S2 S3
Weighted (3:1:1)     : S1 S1 S1 S2 S3 S1 S1 S1 S2 S3
Least connections    : S1 S2 S3 (S2 finished) -> S2  active={S1=1, S2=1, S3=1}
IP hash              : 10.1.1.7 -> S2, 10.1.1.7 again -> S2, 10.1.1.8 -> S3
*/
