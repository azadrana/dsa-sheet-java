/*
 * static, final, initialization order
 *
 * static  -> belongs to the CLASS, not to objects. One copy shared by all objects.
 *            static method: no `this`, can't use instance fields directly.
 *            static block : runs ONCE when the class is loaded.
 * final   -> variable: assign once (constant)
 *            method  : cannot be overridden
 *            class   : cannot be extended (String, Integer are final)
 */
import java.util.*;

public class StaticFinalDemo {

    static class Counter {
        static int objectsCreated = 0;      // one shared copy
        int myNumber;                       // each object has its own copy

        Counter() {
            objectsCreated++;
            myNumber = objectsCreated;
        }
    }

    // Order of initialization
    static class Parent {
        static { System.out.println("1. Parent static block"); }
        { System.out.println("3. Parent instance block"); }
        Parent() { System.out.println("4. Parent constructor"); }
    }

    static class Child extends Parent {
        static { System.out.println("2. Child static block"); }
        { System.out.println("5. Child instance block"); }
        Child() { System.out.println("6. Child constructor"); }
    }

    // final
    static final double GST_RATE = 0.18;    // constant: UPPER_SNAKE_CASE by convention

    static final class Config {             // final class: no subclasses allowed
        private final String url;           // final field: must be set once (here, in constructor)
        Config(String url) { this.url = url; }
        String getUrl() { return url; }
    }

    static class Base {
        final String id() { return "BASE"; }   // final method: children can't override
    }

    // Utility class pattern: final + private constructor + static methods (like Math)
    static final class MathUtils {
        private MathUtils() {}              // nobody can create an object
        static int square(int x) { return x * x; }
    }

    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        System.out.println(a.myNumber + " " + b.myNumber + " " + Counter.objectsCreated); // 1 2 2

        System.out.println("-- creating first Child --");
        new Child();
        System.out.println("-- creating second Child (static blocks don't run again) --");
        new Child();

        System.out.println(100 * GST_RATE);                     // 18.0
        System.out.println(new Config("db://local").getUrl());  // db://local
        System.out.println(MathUtils.square(7));                // 49

        // final reference: you can't point it elsewhere, but the OBJECT can still change
        final List<String> names = new ArrayList<>();
        names.add("Asha");                  // allowed: modifying the object
        // names = new ArrayList<>();       // compile error: reassigning the reference
        System.out.println(names);                              // [Asha]

        // For a truly unmodifiable list:
        List<String> fixed = List.of("x", "y");
        try {
            fixed.add("z");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of is immutable");         // List.of is immutable
        }
    }
}
