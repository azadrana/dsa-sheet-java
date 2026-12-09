import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * Q13. Find Itinerary from a Given List of Tickets
 * Companies: Microsoft, Ola, eBay
 *
 * Problem : Each ticket is (from -> to). There is one valid journey using all tickets.
 *           Print it.
 * Example : Chennai->Banglore, Bombay->Delhi, Goa->Chennai, Delhi->Goa
 *           -> Bombay->Delhi, Delhi->Goa, Goa->Chennai, Chennai->Banglore
 *
 * Approach: HashMap from -> to. The start city is the one that never appears as a
 *           destination. Then follow the map from the start.
 * Time: O(n)   Space: O(n)
 */
public class Q13_ItineraryFromTickets {

    static void printItinerary(Map<String, String> tickets) {
        Set<String> destinations = new HashSet<>(tickets.values());
        String start = null;
        for (String from : tickets.keySet()) {
            if (!destinations.contains(from)) { start = from; break; }   // nobody flies here
        }
        StringBuilder sb = new StringBuilder();
        while (tickets.containsKey(start)) {
            String next = tickets.get(start);
            sb.append(start).append("->").append(next).append(", ");
            start = next;
        }
        System.out.println(sb.substring(0, sb.length() - 2));
    }

    public static void main(String[] args) {
        Map<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Banglore");
        tickets.put("Bombay", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");
        printItinerary(tickets);
    }
}
