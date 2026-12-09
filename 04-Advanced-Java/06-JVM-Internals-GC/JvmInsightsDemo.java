/*
 * Peek inside the running JVM: class loaders, memory areas, garbage collectors, threads
 * Uses only standard JDK APIs (java.lang.management).
 */
import java.lang.management.*;
import java.util.*;

public class JvmInsightsDemo {

    public static void main(String[] args) {
        // ---------- Class loaders (delegation hierarchy) ----------
        System.out.println("String loaded by : " + String.class.getClassLoader());        // null = Bootstrap (written in native code)
        System.out.println("SQL Driver loaded by platform loader: "
                + (java.sql.Driver.class.getClassLoader() != null));                       // true
        ClassLoader appLoader = ClassLoader.getSystemClassLoader();
        System.out.println("System (application) loader exists: " + (appLoader != null));  // true
        System.out.println("parent of app loader is platform loader: "
                + (appLoader.getParent() == ClassLoader.getPlatformClassLoader()));        // true

        // ---------- Heap / non-heap memory ----------
        MemoryMXBean memory = ManagementFactory.getMemoryMXBean();
        MemoryUsage heap = memory.getHeapMemoryUsage();
        System.out.println("heap used <= committed: " + (heap.getUsed() <= heap.getCommitted()));   // true
        System.out.println("non-heap (metaspace, code cache) in use: " + (memory.getNonHeapMemoryUsage().getUsed() > 0)); // true

        // Memory pools = the regions the GC manages (names depend on the collector, e.g. G1 Eden Space)
        List<String> pools = new ArrayList<>();
        for (MemoryPoolMXBean pool : ManagementFactory.getMemoryPoolMXBeans()) pools.add(pool.getName());
        System.out.println("has Metaspace pool: " + pools.contains("Metaspace"));          // true

        // ---------- Garbage collectors in use ----------
        List<String> collectors = new ArrayList<>();
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) collectors.add(gc.getName());
        System.out.println("garbage collectors found: " + !collectors.isEmpty());          // true (e.g. G1 Young/Old Generation)

        // Create garbage and request a GC (only a hint)
        for (int i = 0; i < 100_000; i++) {
            byte[] temp = new byte[100];           // short-lived objects die young in Eden
        }
        System.gc();

        // ---------- Threads ----------
        ThreadMXBean threads = ManagementFactory.getThreadMXBean();
        System.out.println("live threads > 0: " + (threads.getThreadCount() > 0));         // true

        // ---------- Runtime info ----------
        RuntimeMXBean runtime = ManagementFactory.getRuntimeMXBean();
        System.out.println("java version starts with 17 or higher: "
                + (Runtime.version().feature() >= 17));                                    // true
        System.out.println("available processors > 0: " + (Runtime.getRuntime().availableProcessors() > 0)); // true
        System.out.println("JVM uptime recorded: " + (runtime.getUptime() >= 0));          // true
    }
}
