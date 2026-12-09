/*
 * The most asked Java 8 stream questions in interviews (Employee dataset + string/number puzzles)
 */
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class StreamInterviewQuestions {

    record Employee(String name, String department, double salary, int age, String gender) { }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Asha", "IT", 90000, 28, "F"),
                new Employee("Ravi", "IT", 75000, 35, "M"),
                new Employee("Neha", "HR", 60000, 30, "F"),
                new Employee("Aman", "HR", 52000, 26, "M"),
                new Employee("Zoya", "Sales", 70000, 41, "F"),
                new Employee("Karan", "Sales", 48000, 23, "M"),
                new Employee("Dev", "IT", 120000, 45, "M"));

        // 1. Highest paid employee
        System.out.println("1. " + employees.stream()
                .max(Comparator.comparingDouble(Employee::salary)).get().name());           // Dev

        // 2. Second highest salary
        System.out.println("2. " + employees.stream().map(Employee::salary).distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst().get());              // 90000.0

        // 3. Employees grouped by department (names only)
        Map<String, List<String>> byDept = employees.stream().collect(Collectors.groupingBy(
                Employee::department, TreeMap::new, Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println("3. " + byDept);   // {HR=[Neha, Aman], IT=[Asha, Ravi, Dev], Sales=[Zoya, Karan]}

        // 4. Count per department
        System.out.println("4. " + employees.stream().collect(
                Collectors.groupingBy(Employee::department, TreeMap::new, Collectors.counting())));   // {HR=2, IT=3, Sales=2}

        // 5. Average salary per department
        System.out.println("5. " + employees.stream().collect(
                Collectors.groupingBy(Employee::department, TreeMap::new, Collectors.averagingDouble(Employee::salary))));
        // {HR=56000.0, IT=95000.0, Sales=59000.0}

        // 6. Highest paid employee in each department
        Map<String, String> topPerDept = employees.stream().collect(Collectors.groupingBy(
                Employee::department, TreeMap::new,
                Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::salary)),
                        e -> e.get().name())));
        System.out.println("6. " + topPerDept);                    // {HR=Neha, IT=Dev, Sales=Zoya}

        // 7. Names of employees older than 30, sorted by salary descending
        System.out.println("7. " + employees.stream().filter(e -> e.age() > 30)
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .map(Employee::name).toList());                    // [Dev, Ravi, Zoya]

        // 8. Partition by salary > 70000
        System.out.println("8. " + employees.stream().collect(Collectors.partitioningBy(
                e -> e.salary() > 70000, Collectors.mapping(Employee::name, Collectors.toList()))));
        // {false=[Neha, Aman, Zoya, Karan], true=[Asha, Ravi, Dev]}

        // 9. Total salary, and male/female count
        System.out.println("9. " + employees.stream().mapToDouble(Employee::salary).sum() + " "
                + employees.stream().collect(Collectors.groupingBy(Employee::gender, TreeMap::new, Collectors.counting())));
        // 515000.0 {F=3, M=4}

        // 10. Give a 10% raise to IT and collect the new salaries
        System.out.println("10. " + employees.stream().filter(e -> e.department().equals("IT"))
                .map(e -> e.salary() * 1.10).map(Math::round).toList());  // [99000, 82500, 132000]

        // ---------- String / number puzzles ----------
        String text = "programming";

        // 11. Character frequency (in order of first appearance)
        Map<Character, Long> freq = text.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println("11. " + freq);                        // {p=1, r=2, o=1, g=2, a=1, m=2, i=1, n=1}

        // 12. First non-repeated character
        System.out.println("12. " + freq.entrySet().stream().filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey).findFirst().get());       // p

        // 13. First repeated character
        Set<Character> seen = new HashSet<>();
        System.out.println("13. " + text.chars().mapToObj(c -> (char) c)
                .filter(c -> !seen.add(c)).findFirst().get());    // r

        // 14. Duplicate elements in a list
        List<Integer> nums = List.of(1, 4, 2, 4, 5, 1, 7);
        Set<Integer> unique = new HashSet<>();
        System.out.println("14. " + nums.stream().filter(n -> !unique.add(n)).collect(Collectors.toSet())); // [1, 4]

        // 15. Word count in a sentence
        String sentence = "the cat and the hat and the bat";
        System.out.println("15. " + Arrays.stream(sentence.split(" ")).collect(
                Collectors.groupingBy(w -> w, TreeMap::new, Collectors.counting())));   // {and=2, bat=1, cat=1, hat=1, the=3}

        // 16. Reverse each word / reverse the sentence
        System.out.println("16. " + Arrays.stream(sentence.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.joining(" ")));
        // eht tac dna eht tah dna eht tab

        // 17. Sum of even numbers, squares of odd numbers
        System.out.println("17. " + nums.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum() + " "
                + nums.stream().filter(n -> n % 2 == 1).map(n -> n * n).toList());   // 10 [1, 25, 1, 49]

        // 18. Join list of strings, longest string
        List<String> langs = List.of("Java", "Python", "Go", "Kotlin");
        System.out.println("18. " + String.join("|", langs) + " "
                + langs.stream().max(Comparator.comparingInt(String::length)).get());   // Java|Python|Go|Kotlin Python

        // 19. Merge two lists without duplicates, sorted
        System.out.println("19. " + Stream.concat(List.of(3, 1, 5).stream(), List.of(5, 2, 3).stream())
                .distinct().sorted().toList());                   // [1, 2, 3, 5]

        // 20. Check if a string is a palindrome using IntStream
        String word = "racecar";
        System.out.println("20. " + IntStream.range(0, word.length() / 2)
                .allMatch(i -> word.charAt(i) == word.charAt(word.length() - 1 - i)));   // true
    }
}
