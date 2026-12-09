/*
 * Streams API basics: create -> intermediate operations (lazy) -> terminal operation
 *   list.stream().filter(...).map(...).collect(...)
 */
import java.util.*;
import java.util.stream.*;

public class StreamsBasics {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 8);

        // ---------- Creating streams ----------
        Stream<String> fromValues = Stream.of("a", "b", "c");
        IntStream range = IntStream.rangeClosed(1, 5);                    // 1..5
        Stream<Integer> iterate = Stream.iterate(1, n -> n * 2).limit(5); // 1 2 4 8 16
        System.out.println(fromValues.collect(Collectors.joining()) + " " + range.sum() + " "
                + iterate.toList());                                     // abc 15 [1, 2, 4, 8, 16]
        System.out.println(Arrays.stream(new int[]{1, 2, 3}).map(x -> x * 10).boxed().toList()); // [10, 20, 30]

        // ---------- Intermediate operations (return a new stream, lazy) ----------
        System.out.println(numbers.stream().filter(n -> n % 2 == 0).toList());          // [8, 2, 8]
        System.out.println(numbers.stream().map(n -> n * n).toList());                  // [25, 9, 64, 1, 81, 4, 64]
        System.out.println(numbers.stream().distinct().sorted().toList());              // [1, 2, 3, 5, 8, 9]
        System.out.println(numbers.stream().sorted(Comparator.reverseOrder()).limit(3).toList()); // [9, 8, 8]
        System.out.println(numbers.stream().skip(5).toList());                          // [2, 8]

        // flatMap: each element becomes a stream, then all are flattened into one
        List<List<String>> nested = List.of(List.of("a", "b"), List.of("c"), List.of("d", "e"));
        System.out.println(nested.stream().flatMap(List::stream).toList());             // [a, b, c, d, e]
        System.out.println(Stream.of("hi there", "good day")
                .flatMap(line -> Arrays.stream(line.split(" "))).toList());             // [hi, there, good, day]

        // peek: look at elements as they flow (debugging)
        List<Integer> peeked = new ArrayList<>();
        numbers.stream().peek(peeked::add).filter(n -> n > 7).findFirst();
        System.out.println("elements actually processed: " + peeked);   // [5, 3, 8] -> lazy + short-circuit

        // ---------- Terminal operations (produce a result, stream is then used up) ----------
        System.out.println(numbers.stream().count());                                   // 7
        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());         // 36
        System.out.println(numbers.stream().max(Integer::compare).get());               // 9
        System.out.println(numbers.stream().mapToInt(n -> n).average().getAsDouble() > 5);  // true (36/7 = 5.14)
        System.out.println(numbers.stream().reduce(0, Integer::sum));                   // 36
        System.out.println(numbers.stream().reduce(1, (a, b) -> a * b));                // 17280
        System.out.println(numbers.stream().anyMatch(n -> n > 8) + " "
                + numbers.stream().allMatch(n -> n > 0) + " "
                + numbers.stream().noneMatch(n -> n > 100));                           // true true true
        System.out.println(numbers.stream().filter(n -> n > 4).findFirst().orElse(-1)); // 5

        IntSummaryStatistics stats = numbers.stream().mapToInt(n -> n).summaryStatistics();
        System.out.println(stats.getMin() + " " + stats.getMax() + " " + stats.getSum()); // 1 9 36

        // A stream can be used only ONCE
        Stream<Integer> once = numbers.stream();
        once.count();
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("stream has already been operated upon or closed");
        }

        // ---------- Collectors ----------
        List<String> words = List.of("apple", "banana", "avocado", "cherry", "blueberry");
        System.out.println(words.stream().collect(Collectors.joining(", ", "[", "]")));  // [apple, banana, avocado, cherry, blueberry]
        System.out.println(words.stream().collect(Collectors.toSet()).size());           // 5
        System.out.println(words.stream().collect(Collectors.toMap(w -> w, String::length)).get("cherry")); // 6
        System.out.println(new TreeMap<>(words.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0)))));          // {a=[apple, avocado], b=[banana, blueberry], c=[cherry]}
        System.out.println(new TreeMap<>(words.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0), Collectors.counting()))));   // {a=2, b=2, c=1}
        System.out.println(words.stream()
                .collect(Collectors.partitioningBy(w -> w.length() > 6)));   // {false=[apple, banana, cherry], true=[avocado, blueberry]}

        // ---------- Parallel stream (use carefully) ----------
        long bigSum = LongStream.rangeClosed(1, 1_000_000).parallel().sum();
        System.out.println(bigSum);                                                     // 500000500000
    }
}
