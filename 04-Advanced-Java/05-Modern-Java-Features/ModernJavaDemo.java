/*
 * Modern Java features (Java 9 -> 17) that interviewers ask about.
 * Java 21 features (virtual threads, record patterns, pattern-matching switch,
 * sequenced collections) are explained in the README; this file targets Java 17.
 */
import java.util.*;
import java.util.stream.*;

public class ModernJavaDemo {

    // Java 16: record = immutable data carrier
    record Point(int x, int y) {
        Point {                                           // compact constructor: validation
            if (x < 0 || y < 0) throw new IllegalArgumentException("negative coordinate");
        }
        double distanceFromOrigin() { return Math.sqrt(x * x + y * y); }   // records can have methods
        static Point origin() { return new Point(0, 0); }                   // and static factories
    }

    // Java 17: sealed = only the listed classes may implement/extend
    sealed interface Shape permits Circle, Square, Rectangle { }
    record Circle(double radius) implements Shape { }
    record Square(double side) implements Shape { }
    record Rectangle(double width, double height) implements Shape { }

    // Pattern matching for instanceof (Java 16)
    static double area(Shape shape) {
        if (shape instanceof Circle c) return Math.PI * c.radius() * c.radius();   // c is already cast
        if (shape instanceof Square s) return s.side() * s.side();
        if (shape instanceof Rectangle r) return r.width() * r.height();
        throw new IllegalStateException();
    }

    // Switch expression (Java 14) with yield for block bodies
    static String category(int age) {
        return switch (age / 10) {
            case 0 -> "child";
            case 1 -> "teen";
            case 2, 3, 4, 5 -> "adult";
            default -> {
                String label = "senior";
                yield label;                              // yield returns a value from a block
            }
        };
    }

    static Point missingPoint = null;                     // used to show helpful NPE messages

    public static void main(String[] args) {
        // Java 10: var (local variable type inference)
        var names = new ArrayList<String>();              // type is ArrayList<String>
        names.add("Asha");
        for (var name : names) System.out.println(name.toUpperCase());          // ASHA

        // Java 9: collection factory methods (immutable)
        var fruits = List.of("apple", "banana");
        var ages = Map.of("Asha", 21, "Ravi", 23);
        System.out.println(fruits + " " + ages.get("Ravi") + " " + Set.of(1).contains(1));  // [apple, banana] 23 true

        // Records
        Point p = new Point(3, 4);
        System.out.println(p + " " + p.x() + " " + p.distanceFromOrigin() + " " + p.equals(new Point(3, 4)) + " " + Point.origin());
        // Point[x=3, y=4] 3 5.0 true Point[x=0, y=0]

        // Sealed + pattern matching
        List<Shape> shapes = List.of(new Circle(1), new Square(2), new Rectangle(2, 3));
        for (Shape s : shapes) System.out.printf("%s -> %.2f%n", s.getClass().getSimpleName(), area(s));
        // Circle -> 3.14 / Square -> 4.00 / Rectangle -> 6.00

        // Switch expressions
        System.out.println(category(8) + " " + category(15) + " " + category(35) + " " + category(70));  // child teen adult senior

        // Java 15: text blocks
        String sql = """
                SELECT name, salary
                FROM employees
                WHERE salary > 50000
                """;
        System.out.print(sql);

        // Java 11 String methods
        System.out.println("  ".isBlank() + " " + " hi ".strip() + "|" + "ab".repeat(3) + " " + "a\nb\nc".lines().count());
        // true hi|ababab 3

        // Java 12: String transform / indent, Java 15: formatted
        System.out.println("%s is %d".formatted("Asha", 21));                   // Asha is 21

        // Java 16: Stream.toList(), Java 9: takeWhile / dropWhile / Optional.ifPresentOrElse
        System.out.println(Stream.of(1, 2, 3, 10, 4).takeWhile(n -> n < 5).toList());   // [1, 2, 3]
        System.out.println(Stream.of(1, 2, 3, 10, 4).dropWhile(n -> n < 5).toList());   // [10, 4]
        Optional.empty().ifPresentOrElse(v -> System.out.println(v), () -> System.out.println("empty"));  // empty

        // Java 11: Collection.toArray(IntFunction), Predicate.not
        String[] array = names.toArray(String[]::new);
        System.out.println(array.length + " " + Stream.of("a", "", "b").filter(java.util.function.Predicate.not(String::isEmpty)).toList()); // 1 [a, b]

        // Java 14: helpful NullPointerException messages
        try {
            missingPoint.x();
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            // Cannot invoke "ModernJavaDemo$Point.x()" because "ModernJavaDemo.missingPoint" is null
        }
    }
}
