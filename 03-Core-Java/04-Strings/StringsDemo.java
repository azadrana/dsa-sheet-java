/*
 * Strings: immutability, String pool, == vs equals, StringBuilder, common methods
 */
public class StringsDemo {

    public static void main(String[] args) {
        // ---------- 1. String pool and == vs equals ----------
        String a = "java";                 // literal -> stored in the String Pool (reused)
        String b = "java";                 // same literal -> SAME object from the pool
        String c = new String("java");     // `new` -> always a NEW object on the heap
        String d = c.intern();             // intern() -> returns the pooled copy

        System.out.println(a == b);        // true  (same object)
        System.out.println(a == c);        // false (different objects)
        System.out.println(a.equals(c));   // true  (same characters) <- ALWAYS use equals for content
        System.out.println(a == d);        // true

        // ---------- 2. Immutability ----------
        String name = "hello";
        name.toUpperCase();                // creates a NEW string, result ignored!
        System.out.println(name);          // hello
        name = name.toUpperCase();         // re-point the variable to the new string
        System.out.println(name);          // HELLO

        // ---------- 3. Concatenation in a loop: String vs StringBuilder ----------
        long start = System.nanoTime();
        String slow = "";
        for (int i = 0; i < 20_000; i++) slow += "x";        // copies the whole string every time: O(n^2)
        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuilder fast = new StringBuilder();
        for (int i = 0; i < 20_000; i++) fast.append("x");   // appends in place: O(n)
        long builderTime = System.nanoTime() - start;
        System.out.println("same result: " + slow.equals(fast.toString()));   // same result: true
        System.out.println("StringBuilder faster: " + (builderTime < stringTime)); // StringBuilder faster: true

        // StringBuilder methods
        StringBuilder sb = new StringBuilder("abc");
        sb.append("def").insert(0, ">").reverse();
        System.out.println(sb);                               // fedcba>
        sb.setCharAt(0, 'F');
        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb);                               // Fedcba

        // ---------- 4. Common String methods ----------
        String text = "  Java is Fun  ";
        System.out.println("[" + text.trim() + "]");          // [Java is Fun]
        System.out.println("[" + text.strip() + "]");         // [Java is Fun] (Unicode-aware, Java 11)
        String s = "Java is Fun";
        System.out.println(s.length() + " " + s.charAt(0) + " " + s.indexOf("is") + " " + s.lastIndexOf('a')); // 11 J 5 3
        System.out.println(s.substring(5) + "|" + s.substring(0, 4));        // is Fun|Java (end index excluded)
        System.out.println(s.contains("Fun") + " " + s.startsWith("Ja") + " " + s.endsWith("x"));  // true true false
        System.out.println(s.replace('a', '@') + " " + s.toLowerCase());     // J@v@ is Fun java is fun
        System.out.println(String.join("-", s.split(" ")));                   // Java-is-Fun
        System.out.println("JAVA".equalsIgnoreCase("java") + " " + "apple".compareTo("banana")); // true -1
        System.out.println("".isEmpty() + " " + "   ".isBlank() + " " + "ab".repeat(3));         // true true ababab
        System.out.println(String.valueOf(42) + 1 + " " + (Integer.parseInt("42") + 1));        // 421 43
        System.out.println(String.format("%s scored %d (%.1f%%)", "Asha", 45, 90.0));           // Asha scored 45 (90.0%)

        // chars: counting vowels
        int vowels = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) >= 0) vowels++;
        }
        System.out.println("vowels: " + vowels);              // vowels: 4

        // text blocks (Java 15+)
        String json = """
                {"name": "Asha", "age": 21}
                """;
        System.out.print(json);                               // {"name": "Asha", "age": 21}

        // Compile-time constant concatenation is done by the compiler -> pooled
        String joined = "ja" + "va";
        System.out.println(joined == a);                      // true
        String part = "ja";
        System.out.println((part + "va") == a);               // false (built at runtime)
    }
}
