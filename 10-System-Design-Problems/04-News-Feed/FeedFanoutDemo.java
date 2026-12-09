/*
 * News feed generation: fan-out on WRITE vs fan-out on READ vs HYBRID.
 *   Fan-out on write (push): when you post, copy the post id into every follower's feed cache.
 *                            Reads are instant; a celebrity with millions of followers makes writes explode.
 *   Fan-out on read  (pull): build the feed when the user opens the app by merging followees' recent posts.
 *                            Writes are cheap; reads are slow for users following many people.
 *   Hybrid: push for normal users, pull for celebrities (followers > threshold), merge at read time.
 */
import java.util.*;

public class FeedFanoutDemo {

    record Post(long id, String author, long time) { }

    static final Map<String, Set<String>> followers = new HashMap<>();      // author → followers
    static final Map<String, Set<String>> following = new HashMap<>();      // user → authors
    static final Map<String, List<Post>> postsByAuthor = new HashMap<>();
    static final Map<String, Deque<Post>> feedCache = new HashMap<>();      // precomputed feeds (Redis lists in real life)
    static final int CELEBRITY_THRESHOLD = 3, FEED_SIZE = 5;
    static int writeOps = 0;

    static void follow(String user, String author) {
        followers.computeIfAbsent(author, k -> new LinkedHashSet<>()).add(user);
        following.computeIfAbsent(user, k -> new LinkedHashSet<>()).add(author);
    }

    static boolean isCelebrity(String author) { return followers.getOrDefault(author, Set.of()).size() > CELEBRITY_THRESHOLD; }

    static void publish(Post p) {
        postsByAuthor.computeIfAbsent(p.author(), k -> new ArrayList<>()).add(p);
        if (isCelebrity(p.author())) return;                                // hybrid: no push for celebrities
        for (String f : followers.getOrDefault(p.author(), Set.of())) {     // push to each follower's feed
            Deque<Post> feed = feedCache.computeIfAbsent(f, k -> new ArrayDeque<>());
            feed.addFirst(p);
            if (feed.size() > FEED_SIZE) feed.removeLast();                  // keep only the latest N
            writeOps++;
        }
    }

    static List<String> readFeed(String user) {
        List<Post> merged = new ArrayList<>(feedCache.getOrDefault(user, new ArrayDeque<>()));
        for (String author : following.getOrDefault(user, Set.of()))        // pull celebrity posts at read time
            if (isCelebrity(author)) merged.addAll(postsByAuthor.getOrDefault(author, List.of()));
        merged.sort(Comparator.comparingLong(Post::time).reversed());
        List<String> result = new ArrayList<>();
        for (Post p : merged.subList(0, Math.min(FEED_SIZE, merged.size()))) result.add(p.author() + "#" + p.id());
        return result;
    }

    public static void main(String[] args) {
        // "star" has 5 followers (celebrity), "riya" has 2
        for (String u : List.of("u1", "u2", "u3", "u4", "u5")) follow(u, "star");
        follow("u1", "riya"); follow("u2", "riya");

        long t = 0;
        publish(new Post(1, "riya", ++t));
        publish(new Post(2, "star", ++t));
        publish(new Post(3, "riya", ++t));
        publish(new Post(4, "star", ++t));

        System.out.println("feed writes done at post time: " + writeOps + " (riya's 2 posts x 2 followers; star's posts not pushed)");
        System.out.println("pure push would have needed  : " + (2 * 2 + 2 * 5) + " writes");
        System.out.println("u1 feed (push + pulled star): " + readFeed("u1"));
        System.out.println("u5 feed (only follows star) : " + readFeed("u5"));
    }
}
/* Expected output:
feed writes done at post time: 4 (riya's 2 posts x 2 followers; star's posts not pushed)
pure push would have needed  : 14 writes
u1 feed (push + pulled star): [star#4, riya#3, star#2, riya#1]
u5 feed (only follows star) : [star#4, star#2]
*/
