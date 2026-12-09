/*
 * Java Collections Framework tour: List, Set, Map, Queue/Deque, iteration, utilities,
 * fail-fast vs fail-safe iterators, immutable collections
 */
import java.util.*;
import java.util.concurrent.*;

public class CollectionsDemo {

    public static void main(String[] args) {
        // ---------- LIST: ordered, index-based, duplicates allowed ----------
        List<String> fruits = new ArrayList<>(List.of("mango", "apple", "banana", "apple"));
        fruits.add("kiwi");
        fruits.add(1, "grape");                 // insert at index (shifts the rest)
        fruits.remove("apple");                 // removes the FIRST "apple" only
        System.out.println(fruits + " get(2)=" + fruits.get(2) + " indexOf(apple)=" + fruits.indexOf("apple"));
        // [mango, grape, banana, apple, kiwi] get(2)=banana indexOf(apple)=3

        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        numbers.remove(Integer.valueOf(10));    // remove by VALUE
        numbers.remove(0);                      // remove by INDEX (removes 20)
        System.out.println(numbers);                                  // [30]

        // ---------- SET: no duplicates ----------
        List<String> input = List.of("banana", "apple", "cherry", "apple");
        System.out.println(new HashSet<>(input));        // order NOT guaranteed (depends on hash codes)
        System.out.println(new LinkedHashSet<>(input));  // [banana, apple, cherry]   insertion order
        System.out.println(new TreeSet<>(input));        // [apple, banana, cherry]   sorted
        Set<String> seen = new HashSet<>();
        System.out.println(seen.add("x") + " " + seen.add("x"));      // true false (duplicate rejected)

        TreeSet<Integer> scores = new TreeSet<>(List.of(40, 75, 90, 60));
        System.out.println(scores.first() + " " + scores.last() + " " + scores.floor(70)
                + " " + scores.ceiling(70) + " " + scores.headSet(60) + " " + scores.descendingSet());
        // 40 90 60 75 [40] [90, 75, 60, 40]

        // ---------- MAP: key -> value, unique keys ----------
        Map<String, Integer> stock = new HashMap<>();
        stock.put("pen", 10);
        stock.put("book", 5);
        stock.put("pen", 12);                   // same key -> value replaced
        stock.putIfAbsent("bag", 3);
        stock.merge("book", 1, Integer::sum);   // 5 + 1
        stock.computeIfPresent("bag", (k, v) -> v * 2);
        System.out.println(stock.get("pen") + " " + stock.get("book") + " " + stock.get("bag")
                + " " + stock.getOrDefault("cup", 0) + " " + stock.containsKey("pen"));
        // 12 6 6 0 true

        Map<String, Integer> sortedStock = new TreeMap<>(stock);       // sorted by key
        for (Map.Entry<String, Integer> entry : sortedStock.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue() + " ");
        }
        System.out.println();                                         // bag=6 book=6 pen=12

        // Word frequency (classic)
        Map<String, Integer> frequency = new LinkedHashMap<>();
        for (String word : "to be or not to be".split(" ")) frequency.merge(word, 1, Integer::sum);
        System.out.println(frequency);                                // {to=2, be=2, or=1, not=1}

        // ---------- QUEUE / DEQUE / PRIORITY QUEUE ----------
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("first"); queue.offer("second");
        System.out.println(queue.poll() + " " + queue.peek());        // first second

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println(stack.pop() + " " + stack.peek());         // 3 2

        PriorityQueue<int[]> tasks = new PriorityQueue<>((x, y) -> Integer.compare(x[1], y[1]));  // by priority
        tasks.offer(new int[]{101, 3}); tasks.offer(new int[]{102, 1}); tasks.offer(new int[]{103, 2});
        StringBuilder order = new StringBuilder();
        while (!tasks.isEmpty()) order.append(tasks.poll()[0]).append(" ");
        System.out.println(order.toString().trim());                   // 102 103 101

        // ---------- Removing while iterating ----------
        List<Integer> values = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        Iterator<Integer> it = values.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();     // safe removal through the iterator
        }
        System.out.println(values);                                   // [1, 3, 5]
        values.removeIf(v -> v > 3);                 // simplest way (Java 8)
        System.out.println(values);                                   // [1, 3]

        // ---------- Fail-fast vs fail-safe ----------
        List<String> failFast = new ArrayList<>(List.of("a", "b", "c"));
        try {
            for (String s : failFast) if (s.equals("a")) failFast.add("d");
        } catch (ConcurrentModificationException e) {
            System.out.println("ArrayList iterator is fail-fast");    // ArrayList iterator is fail-fast
        }
        List<String> failSafe = new CopyOnWriteArrayList<>(List.of("a", "b", "c"));
        for (String s : failSafe) if (s.equals("a")) failSafe.add("d");   // iterates over a snapshot
        System.out.println("CopyOnWriteArrayList is fail-safe: " + failSafe); // [a, b, c, d]

        // ---------- Collections utility class ----------
        List<Integer> list = new ArrayList<>(List.of(5, 3, 9, 1));
        Collections.sort(list);
        System.out.println(list + " max=" + Collections.max(list) + " min=" + Collections.min(list)); // [1, 3, 5, 9] max=9 min=1
        Collections.reverse(list);
        System.out.println(list + " freq(9)=" + Collections.frequency(list, 9));  // [9, 5, 3, 1] freq(9)=1
        Collections.swap(list, 0, 3);
        System.out.println(list);                                     // [1, 5, 3, 9]

        // ---------- Immutable / unmodifiable ----------
        List<String> immutable = List.of("a", "b");                   // Java 9+, no nulls allowed
        List<String> backing = new ArrayList<>(List.of("x"));
        List<String> view = Collections.unmodifiableList(backing);    // read-only VIEW
        backing.add("y");                                             // changes show through the view!
        System.out.println(view);                                     // [x, y]
        try {
            immutable.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of cannot be modified");
        }

        // ---------- Arrays.asList gotcha ----------
        List<Integer> fixedSize = Arrays.asList(1, 2, 3);              // backed by an array: set OK, add NOT OK
        fixedSize.set(0, 99);
        System.out.println(fixedSize);                                // [99, 2, 3]

        // ---------- Thread-safe map ----------
        Map<String, Integer> concurrent = new ConcurrentHashMap<>();
        concurrent.merge("hits", 1, Integer::sum);
        System.out.println(concurrent);                               // {hits=1}
    }
}
