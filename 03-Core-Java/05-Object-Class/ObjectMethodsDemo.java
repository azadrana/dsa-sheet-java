/*
 * Object class methods: equals, hashCode, toString, clone (shallow vs deep)
 * + how to write an immutable class + records
 */
import java.util.*;

public class ObjectMethodsDemo {

    // ---------- Without equals/hashCode ----------
    static class PointNoEquals {
        int x, y;
        PointNoEquals(int x, int y) { this.x = x; this.y = y; }
    }

    // ---------- With proper equals/hashCode/toString ----------
    static class Point {
        private final int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }

        @Override
        public boolean equals(Object other) {
            if (this == other) return true;                       // same object
            if (!(other instanceof Point)) return false;          // null or different type
            Point p = (Point) other;
            return x == p.x && y == p.y;                          // compare the fields that matter
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);                            // SAME fields as equals
        }

        @Override
        public String toString() {
            return "Point(" + x + ", " + y + ")";
        }
    }

    // ---------- clone: shallow vs deep ----------
    static class Team implements Cloneable {
        String name;
        List<String> members;
        Team(String name, List<String> members) { this.name = name; this.members = members; }

        Team shallowCopy() throws CloneNotSupportedException {
            return (Team) super.clone();          // copies fields as-is -> SAME list object shared
        }

        Team deepCopy() {
            return new Team(name, new ArrayList<>(members));   // new list -> independent copy
        }
    }

    // ---------- Immutable class (rules) ----------
    static final class Employee {                              // 1. final class
        private final String name;                             // 2. private final fields
        private final List<String> skills;

        Employee(String name, List<String> skills) {
            this.name = name;
            this.skills = List.copyOf(skills);                 // 3. defensive copy IN
        }

        String getName() { return name; }                      // 4. getters only, no setters
        List<String> getSkills() { return skills; }            // 5. already unmodifiable copy OUT

        Employee withSkill(String skill) {                     // "change" = return a new object
            List<String> more = new ArrayList<>(skills);
            more.add(skill);
            return new Employee(name, more);
        }
    }

    // ---------- Record (Java 16+): immutable data class in one line ----------
    // Auto-generates: private final fields, constructor, accessors, equals, hashCode, toString
    record Product(String name, double price) {
        Product {                                              // compact constructor for validation
            if (price < 0) throw new IllegalArgumentException("price < 0");
        }
    }

    public static void main(String[] args) throws Exception {
        // equals/hashCode
        PointNoEquals p1 = new PointNoEquals(1, 2), p2 = new PointNoEquals(1, 2);
        System.out.println(p1.equals(p2));                     // false (default equals is ==)

        Point a = new Point(1, 2), b = new Point(1, 2);
        System.out.println(a.equals(b) + " " + (a.hashCode() == b.hashCode()));   // true true
        System.out.println(a);                                 // Point(1, 2)

        Set<Point> set = new HashSet<>(List.of(a));
        System.out.println(set.contains(b));                   // true (works because of equals + hashCode)
        Set<PointNoEquals> broken = new HashSet<>(List.of(p1));
        System.out.println(broken.contains(p2));               // false

        // clone
        Team original = new Team("A", new ArrayList<>(List.of("Asha")));
        Team shallow = original.shallowCopy();
        Team deep = original.deepCopy();
        original.members.add("Ravi");
        System.out.println(shallow.members + " " + deep.members);   // [Asha, Ravi] [Asha]

        // immutable class
        List<String> skills = new ArrayList<>(List.of("Java"));
        Employee emp = new Employee("Neha", skills);
        skills.add("Hacking");                                 // changing the caller's list...
        System.out.println(emp.getSkills());                   // [Java]  ...doesn't affect emp
        Employee upgraded = emp.withSkill("Spring");
        System.out.println(emp.getSkills() + " " + upgraded.getSkills());   // [Java] [Java, Spring]

        // record
        Product phone = new Product("Phone", 15000);
        System.out.println(phone + " " + phone.name() + " " + phone.equals(new Product("Phone", 15000)));
        // Product[name=Phone, price=15000.0] Phone true

        // getClass vs instanceof
        Object obj = "text";
        System.out.println(obj.getClass().getSimpleName() + " " + (obj instanceof CharSequence)); // String true
    }
}
