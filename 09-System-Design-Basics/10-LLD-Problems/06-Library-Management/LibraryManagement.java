/*
 * LLD: Library Management System
 * Requirements
 *   - Catalog of books (title, author, ISBN) with multiple physical copies (BookItem with barcode).
 *   - Members borrow up to 3 books for 14 days; late return fine = Rs 10 per day.
 *   - Search by title/author. Reserve a book when all copies are out; notify the first person in the queue on return.
 * Patterns: Observer (notification on return), Repository-style maps, separation of Book (info) vs BookItem (copy).
 */
import java.util.*;
import java.util.function.Consumer;

public class LibraryManagement {

    record Book(String isbn, String title, String author) { }

    static class BookItem {                                       // a physical copy
        final String barcode; final Book book; String borrowedBy; int dueDay;
        BookItem(String barcode, Book book) { this.barcode = barcode; this.book = book; }
        boolean available() { return borrowedBy == null; }
    }

    static class Member {
        final String id; final String name; final List<BookItem> borrowed = new ArrayList<>(); int finesDue;
        Member(String id, String name) { this.id = id; this.name = name; }
    }

    static final int MAX_BOOKS = 3, LOAN_DAYS = 14, FINE_PER_DAY = 10;

    final Map<String, Book> catalog = new LinkedHashMap<>();
    final Map<String, List<BookItem>> copies = new HashMap<>();           // isbn → copies
    final Map<String, Deque<Member>> reservations = new HashMap<>();      // isbn → waiting members
    final List<Consumer<String>> notifiers = new ArrayList<>();          // Observer: email, SMS, push...

    void addBook(Book book, String... barcodes) {
        catalog.put(book.isbn(), book);
        for (String b : barcodes) copies.computeIfAbsent(book.isbn(), k -> new ArrayList<>()).add(new BookItem(b, book));
    }

    List<String> search(String text) {
        String q = text.toLowerCase();
        List<String> result = new ArrayList<>();
        for (Book b : catalog.values())
            if (b.title().toLowerCase().contains(q) || b.author().toLowerCase().contains(q)) {
                long free = copies.get(b.isbn()).stream().filter(BookItem::available).count();
                result.add(b.title() + " by " + b.author() + " (" + free + " available)");
            }
        return result;
    }

    String borrow(Member m, String isbn, int today) {
        if (m.finesDue > 0) return m.name + " must pay Rs " + m.finesDue + " first";
        if (m.borrowed.size() >= MAX_BOOKS) return m.name + " already has " + MAX_BOOKS + " books";
        Deque<Member> queue = reservations.getOrDefault(isbn, new ArrayDeque<>());
        if (!queue.isEmpty() && queue.peekFirst() != m) return "reserved for " + queue.peekFirst().name;
        Optional<BookItem> copy = copies.get(isbn).stream().filter(BookItem::available).findFirst();
        if (copy.isEmpty()) return "no copy available, use reserve()";
        if (!queue.isEmpty()) queue.pollFirst();                          // reservation fulfilled
        BookItem item = copy.get();
        item.borrowedBy = m.id; item.dueDay = today + LOAN_DAYS;
        m.borrowed.add(item);
        return m.name + " borrowed " + item.book.title() + " [" + item.barcode + "], due day " + item.dueDay;
    }

    String reserve(Member m, String isbn) {
        reservations.computeIfAbsent(isbn, k -> new ArrayDeque<>()).addLast(m);
        return m.name + " reserved " + catalog.get(isbn).title() + " (position " + reservations.get(isbn).size() + ")";
    }

    String giveBack(Member m, String barcode, int today) {
        BookItem item = m.borrowed.stream().filter(i -> i.barcode.equals(barcode)).findFirst().orElseThrow();
        m.borrowed.remove(item);
        item.borrowedBy = null;
        int late = Math.max(0, today - item.dueDay);
        m.finesDue += late * FINE_PER_DAY;
        Deque<Member> queue = reservations.get(item.book.isbn());
        if (queue != null && !queue.isEmpty())                             // notify the next person in line
            notifiers.forEach(n -> n.accept(queue.peekFirst().name + ", '" + item.book.title() + "' is ready for pickup"));
        return m.name + " returned " + item.book.title() + (late > 0 ? ", " + late + " days late, fine Rs " + late * FINE_PER_DAY : ", on time");
    }

    public static void main(String[] args) {
        LibraryManagement lib = new LibraryManagement();
        lib.notifiers.add(msg -> System.out.println("  [EMAIL] " + msg));
        lib.addBook(new Book("111", "Clean Code", "Robert Martin"), "CC-1");
        lib.addBook(new Book("222", "Effective Java", "Joshua Bloch"), "EJ-1", "EJ-2");
        lib.addBook(new Book("333", "Clean Architecture", "Robert Martin"), "CA-1");

        Member asha = new Member("M1", "Asha"), ravi = new Member("M2", "Ravi");
        System.out.println("search 'clean': " + lib.search("clean"));
        System.out.println(lib.borrow(asha, "111", 1));
        System.out.println(lib.borrow(ravi, "111", 2));
        System.out.println(lib.reserve(ravi, "111"));
        System.out.println(lib.giveBack(asha, "CC-1", 20));
        System.out.println(lib.borrow(asha, "222", 20));
        System.out.println(lib.borrow(ravi, "111", 21));
        System.out.println("search 'martin': " + lib.search("martin"));
    }
}
/* Expected output:
search 'clean': [Clean Code by Robert Martin (1 available), Clean Architecture by Robert Martin (1 available)]
Asha borrowed Clean Code [CC-1], due day 15
no copy available, use reserve()
Ravi reserved Clean Code (position 1)
  [EMAIL] Ravi, 'Clean Code' is ready for pickup
Asha returned Clean Code, 5 days late, fine Rs 50
Asha must pay Rs 50 first
Ravi borrowed Clean Code [CC-1], due day 35
search 'martin': [Clean Code by Robert Martin (0 available), Clean Architecture by Robert Martin (1 available)]
*/
