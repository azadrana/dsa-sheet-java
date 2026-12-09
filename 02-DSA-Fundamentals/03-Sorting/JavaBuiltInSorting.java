/*
 * Sorting in Java (what you actually use in interviews and real code)
 *
 *  Arrays.sort(int[])        -> Dual-Pivot Quick Sort, O(n log n) average, NOT stable
 *                               (stability doesn't matter for primitives)
 *  Arrays.sort(Object[])     -> TimSort (merge + insertion), O(n log n), STABLE
 *  Collections.sort(list)    -> TimSort, stable
 *  list.sort(comparator)     -> same, with custom order
 *
 *  Comparable  -> the class's "natural order" (compareTo inside the class)
 *  Comparator  -> any custom order, written outside the class
 */
import java.util.*;

public class JavaBuiltInSorting {

    // A simple class with a natural order (by marks)
    static class Student implements Comparable<Student> {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.marks, other.marks);   // ascending by marks
        }

        @Override
        public String toString() {
            return name + "(" + marks + ")";
        }
    }

    public static void main(String[] args) {
        // 1. Primitive array
        int[] numbers = {5, 2, 9, 1};
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));          // [1, 2, 5, 9]

        // 2. Descending order needs a wrapper type (Integer), not int
        Integer[] boxed = {5, 2, 9, 1};
        Arrays.sort(boxed, Collections.reverseOrder());
        System.out.println(Arrays.toString(boxed));            // [9, 5, 2, 1]

        // 3. Natural order with Comparable
        List<Student> students = new ArrayList<>(List.of(
                new Student("Asha", 82), new Student("Ravi", 75),
                new Student("Neha", 91), new Student("Aman", 75)));
        Collections.sort(students);
        System.out.println(students);  // [Ravi(75), Aman(75), Asha(82), Neha(91)] (stable: Ravi before Aman)

        // 4. Custom order with Comparator: marks descending, then name ascending
        students.sort(Comparator.comparingInt((Student s) -> s.marks).reversed()
                                .thenComparing(s -> s.name));
        System.out.println(students);  // [Neha(91), Asha(82), Aman(75), Ravi(75)]

        // 5. Sort 2D array (intervals) by start time
        int[][] intervals = {{5, 6}, {1, 3}, {2, 4}};
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println(Arrays.deepToString(intervals));    // [[1, 3], [2, 4], [5, 6]]

        // 6. Sort strings by length, then alphabetically
        List<String> words = new ArrayList<>(List.of("banana", "kiwi", "apple", "fig"));
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(words);                             // [fig, kiwi, apple, banana]

        // Tip: prefer Integer.compare(a, b) over (a - b). a - b can overflow for big values.
    }
}
