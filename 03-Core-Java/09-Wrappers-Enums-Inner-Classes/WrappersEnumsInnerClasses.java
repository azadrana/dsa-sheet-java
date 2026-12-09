/*
 * Wrapper classes & autoboxing, Integer cache, enums, and the 4 kinds of nested classes
 */
import java.util.*;

public class WrappersEnumsInnerClasses {

    // ---------- Enum: a fixed set of constants, can have fields + methods ----------
    enum OrderStatus {
        PLACED("Order placed"), SHIPPED("On the way"), DELIVERED("Delivered"), CANCELLED("Cancelled");

        private final String label;                     // each constant has its own label
        OrderStatus(String label) { this.label = label; }   // enum constructors are always private

        String label() { return label; }

        boolean canCancel() { return this == PLACED; }  // behaviour inside the enum
    }

    // Enum with abstract method: each constant gives its own implementation
    enum Operation {
        ADD { int apply(int a, int b) { return a + b; } },
        MULTIPLY { int apply(int a, int b) { return a * b; } };
        abstract int apply(int a, int b);
    }

    // ---------- Nested classes ----------
    private int outerValue = 10;

    // 1. Inner (non-static) class: tied to an OUTER OBJECT, can read its fields
    class Inner {
        int doubled() { return outerValue * 2; }
    }

    // 2. Static nested class: no outer object needed (like a normal class grouped inside)
    static class Builder {
        private String name = "default";
        Builder name(String name) { this.name = name; return this; }
        String build() { return "Built " + name; }
    }

    interface Greeter { String greet(String name); }

    public static void main(String[] args) {
        // ---------- Wrappers & autoboxing ----------
        int primitive = 5;
        Integer boxed = primitive;                      // autoboxing   (int -> Integer)
        int unboxed = boxed;                            // unboxing     (Integer -> int)
        List<Integer> list = new ArrayList<>();
        list.add(7);                                    // autoboxing inside collections
        System.out.println(boxed + unboxed + list.get(0));            // 17

        // Integer cache: values -128..127 are cached -> same object
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println((a == b) + " " + (c == d) + " " + c.equals(d));   // true false true

        // Unboxing null -> NullPointerException
        Map<String, Integer> marks = new HashMap<>();
        try {
            int m = marks.get("Asha");                  // get returns null, unboxing null fails
        } catch (NullPointerException e) {
            System.out.println("NPE when unboxing null");
        }

        // Useful wrapper methods
        System.out.println(Integer.parseInt("123") + Integer.valueOf("7") + " "
                + Integer.MAX_VALUE + " " + Integer.toBinaryString(10) + " "
                + Character.isDigit('5') + " " + Character.isLetter('x') + " " + Double.compare(1.5, 2.0));
        // 130 2147483647 1010 true true -1

        // ---------- Enums ----------
        OrderStatus status = OrderStatus.valueOf("SHIPPED");
        System.out.println(status + " | " + status.label() + " | ordinal " + status.ordinal()
                + " | can cancel? " + status.canCancel());
        // SHIPPED | On the way | ordinal 1 | can cancel? false
        for (OrderStatus s : OrderStatus.values()) System.out.print(s.name() + " ");
        System.out.println();                           // PLACED SHIPPED DELIVERED CANCELLED

        switch (status) {
            case PLACED -> System.out.println("prepare package");
            case SHIPPED -> System.out.println("track courier");
            default -> System.out.println("nothing to do");
        }                                               // track courier

        System.out.println(Operation.ADD.apply(3, 4) + " " + Operation.MULTIPLY.apply(3, 4));  // 7 12

        EnumMap<OrderStatus, Integer> counts = new EnumMap<>(OrderStatus.class);  // fast map for enum keys
        counts.put(OrderStatus.DELIVERED, 5);
        counts.put(OrderStatus.PLACED, 2);
        System.out.println(counts);                     // {PLACED=2, DELIVERED=5} (enum order)

        // ---------- Nested classes ----------
        WrappersEnumsInnerClasses outer = new WrappersEnumsInnerClasses();
        WrappersEnumsInnerClasses.Inner inner = outer.new Inner();   // needs an outer object
        System.out.println(inner.doubled());                          // 20

        System.out.println(new Builder().name("car").build());        // Built car

        // 3. Local class: declared inside a method
        class Counter {
            int count = 0;
            void increment() { count++; }
        }
        Counter counter = new Counter();
        counter.increment();
        System.out.println(counter.count);                            // 1

        // 4. Anonymous class: one-off implementation without a name
        Greeter formal = new Greeter() {
            @Override public String greet(String name) { return "Good morning, " + name; }
        };
        Greeter casual = name -> "Hey " + name;          // a lambda replaces it for functional interfaces
        System.out.println(formal.greet("Asha") + " / " + casual.greet("Ravi"));
        // Good morning, Asha / Hey Ravi
    }
}
