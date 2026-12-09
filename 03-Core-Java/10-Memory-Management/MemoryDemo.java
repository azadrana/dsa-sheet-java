/*
 * Memory: stack vs heap, pass-by-value, references, garbage collection eligibility
 */
import java.util.*;

public class MemoryDemo {

    static class Box { int value; Box(int value) { this.value = value; } }

    // Primitive parameter: the method gets a COPY of the value
    static void changePrimitive(int number) {
        number = 100;
    }

    // Object parameter: the method gets a COPY of the REFERENCE (both point to the same object)
    static void changeObjectField(Box box) {
        box.value = 100;            // modifies the shared object -> caller sees it
    }

    static void reassignReference(Box box) {
        box = new Box(999);         // only the local copy now points elsewhere -> caller unaffected
    }

    static void swap(Box first, Box second) {   // a classic trick question: this doesn't swap
        Box temp = first;
        first = second;
        second = temp;
    }

    static int depth = 0;
    static void recurseForever() {
        depth++;
        recurseForever();           // each call adds a stack frame
    }

    public static void main(String[] args) {
        int number = 5;
        changePrimitive(number);
        System.out.println(number);                       // 5

        Box box = new Box(5);
        changeObjectField(box);
        System.out.println(box.value);                    // 100

        reassignReference(box);
        System.out.println(box.value);                    // 100 (not 999)

        Box x = new Box(1), y = new Box(2);
        swap(x, y);
        System.out.println(x.value + " " + y.value);      // 1 2 (Java is always pass-by-value)

        // Garbage collection eligibility: an object with no references left can be collected
        Box temp = new Box(7);
        temp = null;                                      // the Box(7) object is now unreachable
        Box a = new Box(1);
        a = new Box(2);                                   // Box(1) is unreachable now

        // StackOverflowError: too many stack frames (deep / infinite recursion)
        try {
            recurseForever();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError after thousands of frames: " + (depth > 1000));
        }

        // OutOfMemoryError: heap is full (we only describe it; don't run it here)
        // List<byte[]> hog = new ArrayList<>(); while (true) hog.add(new byte[10_000_000]);

        Runtime runtime = Runtime.getRuntime();
        long usedMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        System.out.println("heap used (MB) >= 0: " + (usedMb >= 0) + ", max heap set: " + (runtime.maxMemory() > 0));
    }
}
