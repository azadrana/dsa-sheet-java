/*
 * Thread basics: creating threads, lifecycle methods (start, sleep, join), daemon threads,
 * and why start() is not the same as run()
 */
public class ThreadBasics {

    // Way 1: extend Thread (not preferred: uses up your one inheritance slot)
    static class PrinterThread extends Thread {
        PrinterThread(String name) { super(name); }
        @Override
        public void run() {
            System.out.println("running in " + getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Way 1
        PrinterThread first = new PrinterThread("worker-1");
        first.start();                     // start() creates a NEW thread which calls run()
        first.join();                      // main waits until worker-1 finishes

        // Way 2: implement Runnable (preferred) -> pass the task to a Thread
        Runnable task = () -> System.out.println("running in " + Thread.currentThread().getName());
        Thread second = new Thread(task, "worker-2");
        second.start();
        second.join();

        // start() vs run(): run() just executes on the CURRENT thread (no new thread!)
        Thread third = new Thread(task, "worker-3");
        third.run();                       // prints "running in main"

        // Lifecycle states
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(200);         // TIMED_WAITING for 200 ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        System.out.println(sleeper.getState());   // NEW
        sleeper.start();
        Thread.sleep(50);
        System.out.println(sleeper.getState());   // TIMED_WAITING
        sleeper.join();
        System.out.println(sleeper.getState());   // TERMINATED

        // Interrupting a sleeping thread (the polite way to ask a thread to stop)
        Thread longTask = new Thread(() -> {
            try {
                Thread.sleep(10_000);
                System.out.println("finished normally");
            } catch (InterruptedException e) {
                System.out.println("interrupted, cleaning up and stopping");
            }
        });
        longTask.start();
        longTask.interrupt();
        longTask.join();

        // Daemon thread: background helper, JVM does not wait for it to finish
        Thread daemon = new Thread(() -> {
            while (true) {                 // e.g. heartbeat / cleanup every second
                try { Thread.sleep(1000); } catch (InterruptedException e) { return; }
            }
        });
        daemon.setDaemon(true);            // must be set BEFORE start()
        daemon.start();
        System.out.println("daemon? " + daemon.isDaemon());   // daemon? true

        // Running two threads at once: order of output between them is NOT guaranteed
        Thread a = new Thread(() -> System.out.println("A done"));
        Thread b = new Thread(() -> System.out.println("B done"));
        a.start(); b.start();
        a.join(); b.join();
        System.out.println("main ends (daemon thread is killed automatically)");
    }
}
