/*
 * Service discovery + client-side load balancing (what Eureka + Spring Cloud LoadBalancer do).
 *   - Instances REGISTER themselves and send HEARTBEATS.
 *   - The registry EVICTS instances whose heartbeat is older than the TTL.
 *   - Clients ask the registry for healthy instances and pick one (round robin).
 * A fake clock keeps the output deterministic.
 */
import java.util.*;

public class ServiceDiscoveryDemo {

    static class Registry {
        private final long ttlMs;
        private final Map<String, Map<String, Long>> services = new TreeMap<>();  // service -> (address -> last heartbeat)
        long now = 0;

        Registry(long ttlMs) { this.ttlMs = ttlMs; }

        void register(String service, String address) {
            services.computeIfAbsent(service, k -> new LinkedHashMap<>()).put(address, now);
            System.out.println("  registered " + service + " @ " + address);
        }

        void heartbeat(String service, String address) {
            services.get(service).put(address, now);
        }

        void deregister(String service, String address) {                // graceful shutdown
            services.get(service).remove(address);
            System.out.println("  deregistered " + address);
        }

        List<String> healthyInstances(String service) {
            Map<String, Long> instances = services.getOrDefault(service, Map.of());
            instances.entrySet().removeIf(e -> {                            // evict dead instances
                boolean expired = now - e.getValue() > ttlMs;
                if (expired) System.out.println("  evicted " + e.getKey() + " (no heartbeat for " + (now - e.getValue()) + " ms)");
                return expired;
            });
            return new ArrayList<>(instances.keySet());
        }
    }

    // Client-side load balancer: round robin over whatever the registry returns
    static class RoundRobinClient {
        private final Registry registry;
        private int counter = 0;
        RoundRobinClient(Registry registry) { this.registry = registry; }

        String call(String service, String path) {
            List<String> instances = registry.healthyInstances(service);
            if (instances.isEmpty()) return "503 no instance of " + service;
            String target = instances.get(counter++ % instances.size());
            return "GET http://" + target + path;
        }
    }

    public static void main(String[] args) {
        Registry registry = new Registry(30_000);                          // TTL 30 s (Eureka default lease is 90 s)
        RoundRobinClient client = new RoundRobinClient(registry);

        System.out.println("Startup:");
        registry.register("order-service", "10.0.0.1:8080");
        registry.register("order-service", "10.0.0.2:8080");
        registry.register("order-service", "10.0.0.3:8080");

        System.out.println("Round robin calls:");
        for (int i = 0; i < 4; i++) System.out.println("  " + client.call("order-service", "/orders/42"));

        System.out.println("40 s later, only .1 and .3 kept sending heartbeats:");
        registry.now = 40_000;
        registry.heartbeat("order-service", "10.0.0.1:8080");
        registry.heartbeat("order-service", "10.0.0.3:8080");
        for (int i = 0; i < 3; i++) System.out.println("  " + client.call("order-service", "/orders/42"));

        System.out.println("Scale down .3 gracefully:");
        registry.deregister("order-service", "10.0.0.3:8080");
        System.out.println("  " + client.call("order-service", "/orders/42"));
        System.out.println("  " + client.call("payment-service", "/pay"));
    }
}
/* Expected output:
Startup:
  registered order-service @ 10.0.0.1:8080
  registered order-service @ 10.0.0.2:8080
  registered order-service @ 10.0.0.3:8080
Round robin calls:
  GET http://10.0.0.1:8080/orders/42
  GET http://10.0.0.2:8080/orders/42
  GET http://10.0.0.3:8080/orders/42
  GET http://10.0.0.1:8080/orders/42
40 s later, only .1 and .3 kept sending heartbeats:
  evicted 10.0.0.2:8080 (no heartbeat for 40000 ms)
  GET http://10.0.0.1:8080/orders/42
  GET http://10.0.0.3:8080/orders/42
  GET http://10.0.0.1:8080/orders/42
Scale down .3 gracefully:
  deregistered 10.0.0.3:8080
  GET http://10.0.0.1:8080/orders/42
  503 no instance of payment-service
*/
