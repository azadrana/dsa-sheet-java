/*
 * Generics: type-safe classes and methods, bounded types, wildcards (PECS), type erasure
 */
import java.util.*;

public class GenericsDemo {

    // ---------- Generic class ----------
    static class Box<T> {                     // T = type parameter, decided by the user of Box
        private T value;
        void put(T value) { this.value = value; }
        T get() { return value; }
    }

    // Two type parameters
    static class Pair<K, V> {
        final K key;
        final V value;
        Pair(K key, V value) { this.key = key; this.value = value; }
        @Override public String toString() { return key + "=" + value; }
    }

    // ---------- Generic method ----------
    static <T> void printAll(T[] items) {     // <T> before the return type
        for (T item : items) System.out.print(item + " ");
        System.out.println();
    }

    // ---------- Bounded type: T must be a Number (or subclass) ----------
    static <T extends Number> double sum(List<T> numbers) {
        double total = 0;
        for (T n : numbers) total += n.doubleValue();   // allowed because T is a Number
        return total;
    }

    // T must be comparable to itself -> we can call compareTo
    static <T extends Comparable<T>> T max(List<T> items) {
        T best = items.get(0);
        for (T item : items) if (item.compareTo(best) > 0) best = item;
        return best;
    }

    // ---------- Wildcards ----------
    // ? extends Number : read as Number (PRODUCER). Can't add (except null).
    static double total(List<? extends Number> numbers) {
        double t = 0;
        for (Number n : numbers) t += n.doubleValue();
        return t;
    }

    // ? super Integer : we can ADD Integers (CONSUMER). Reading gives only Object.
    static void addNumbers(List<? super Integer> target) {
        for (int i = 1; i <= 3; i++) target.add(i);
    }

    // ? : unknown type, read-only as Object
    static int countItems(Collection<?> anything) {
        return anything.size();
    }

    public static void main(String[] args) {
        Box<String> nameBox = new Box<>();
        nameBox.put("Asha");
        String name = nameBox.get();              // no cast needed
        // nameBox.put(42);                       // compile error: type safety
        System.out.println(name);                                         // Asha

        // Without generics (raw type) -> casts and runtime errors
        List raw = new ArrayList();
        raw.add("text");
        raw.add(5);
        try {
            String s = (String) raw.get(1);       // ClassCastException at RUNTIME
        } catch (ClassCastException e) {
            System.out.println("raw types fail at runtime: ClassCastException");
        }

        System.out.println(new Pair<>("age", 21));                         // age=21
        printAll(new Integer[]{1, 2, 3});                                  // 1 2 3
        printAll(new String[]{"a", "b"});                                  // a b
        System.out.println(sum(List.of(1, 2, 3)) + " " + sum(List.of(1.5, 2.5)));   // 6.0 4.0
        System.out.println(max(List.of(3, 9, 4)) + " " + max(List.of("pear", "apple", "zebra"))); // 9 zebra

        List<Integer> ints = List.of(1, 2);
        List<Double> doubles = List.of(0.5);
        System.out.println(total(ints) + total(doubles));                  // 3.5
        // List<Number> numbers = ints;           // compile error: List<Integer> is NOT a List<Number>

        List<Number> sink = new ArrayList<>();
        addNumbers(sink);                         // List<Number> is a "super" of Integer -> OK
        List<Object> objects = new ArrayList<>();
        addNumbers(objects);                      // also OK
        System.out.println(sink + " " + objects + " " + countItems(Set.of("x")));   // [1, 2, 3] [1, 2, 3] 1

        // Type erasure: at runtime both are just ArrayList
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        System.out.println(strings.getClass() == integers.getClass());   // true
    }
}
