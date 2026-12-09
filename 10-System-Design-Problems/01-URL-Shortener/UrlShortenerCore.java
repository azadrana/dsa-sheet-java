/*
 * Core of a URL shortener:
 *   - Base62 encoding of a unique numeric id → short code (a-z, A-Z, 0-9)
 *   - Create (with dedupe of the same long URL), redirect lookup, custom alias, expiry
 */
import java.util.*;

public class UrlShortenerCore {

    static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    static String toBase62(long id) {
        if (id == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (id > 0) {
            sb.append(ALPHABET.charAt((int) (id % 62)));   // remainder picks the character
            id /= 62;
        }
        return sb.reverse().toString();
    }

    static long fromBase62(String code) {
        long id = 0;
        for (char c : code.toCharArray()) id = id * 62 + ALPHABET.indexOf(c);
        return id;
    }

    record Link(String longUrl, long expiresAt) { }

    static class Shortener {
        private long nextId;                                     // in production: id ranges from a counter service / Snowflake
        private final Map<String, Link> byCode = new HashMap<>();
        private final Map<String, String> byLongUrl = new HashMap<>();   // optional dedupe
        long now = 0;

        Shortener(long startId) { this.nextId = startId; }

        String shorten(String longUrl, String customAlias, long ttlMs) {
            if (customAlias == null && byLongUrl.containsKey(longUrl)) return byLongUrl.get(longUrl);   // same URL → same code
            String code = (customAlias != null) ? customAlias : toBase62(nextId++);
            if (byCode.containsKey(code)) throw new IllegalArgumentException("alias '" + code + "' is taken");
            byCode.put(code, new Link(longUrl, ttlMs > 0 ? now + ttlMs : Long.MAX_VALUE));
            if (customAlias == null) byLongUrl.put(longUrl, code);
            return code;
        }

        String redirect(String code) {
            Link link = byCode.get(code);
            if (link == null) return "404 Not Found";
            if (link.expiresAt() <= now) return "410 Gone (expired)";
            return "302 Location: " + link.longUrl();
        }
    }

    public static void main(String[] args) {
        System.out.println("Base62 examples:");
        for (long id : new long[]{0, 61, 62, 3_843, 1_000_000, 56_800_235_583L})
            System.out.println("  " + id + " -> " + toBase62(id) + " -> " + fromBase62(toBase62(id)));
        System.out.println("  7 characters cover 62^7 = " + (long) Math.pow(62, 7) + " ids (~3.5 trillion)");

        Shortener s = new Shortener(1_000_000_000L);             // start high so codes are not guessable-short
        String a = s.shorten("https://example.com/articles/system-design-basics?ref=newsletter", null, 0);
        String b = s.shorten("https://example.com/docs/very/long/path", null, 0);
        String again = s.shorten("https://example.com/articles/system-design-basics?ref=newsletter", null, 0);
        String custom = s.shorten("https://example.com/sale", "diwali", 60_000);
        System.out.println("\nshort codes: " + a + ", " + b + ", same URL again -> " + again + ", custom -> " + custom);
        System.out.println("GET /" + a + "  => " + s.redirect(a));
        System.out.println("GET /nope => " + s.redirect("nope"));
        try { s.shorten("https://other.com", "diwali", 0); } catch (IllegalArgumentException e) { System.out.println("custom alias again => " + e.getMessage()); }
        s.now = 120_000;
        System.out.println("GET /diwali after 2 minutes => " + s.redirect("diwali"));
    }
}
/* Expected output:
Base62 examples:
  0 -> 0 -> 0
  61 -> Z -> 61
  62 -> 10 -> 62
  3843 -> ZZ -> 3843
  1000000 -> 4c92 -> 1000000
  56800235583 -> ZZZZZZ -> 56800235583
  7 characters cover 62^7 = 3521614606208 ids (~3.5 trillion)

short codes: 15FTGg, 15FTGh, same URL again -> 15FTGg, custom -> diwali
GET /15FTGg  => 302 Location: https://example.com/articles/system-design-basics?ref=newsletter
GET /nope => 404 Not Found
custom alias again => alias 'diwali' is taken
GET /diwali after 2 minutes => 410 Gone (expired)
*/
