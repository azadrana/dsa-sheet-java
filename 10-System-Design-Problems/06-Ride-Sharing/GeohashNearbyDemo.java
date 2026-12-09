/*
 * Finding nearby drivers with a GEOHASH.
 *   A geohash turns (lat, lng) into a string; nearby points share a prefix.
 *   Precision 6 ≈ 1.2 km x 0.6 km cell. Search the rider's cell + its 8 neighbours, then sort by real distance.
 * (Redis GEOADD/GEOSEARCH and Uber's H3 hexagons use the same idea.)
 */
import java.util.*;

public class GeohashNearbyDemo {

    static final String BASE32 = "0123456789bcdefghjkmnpqrstuvwxyz";

    static String encode(double lat, double lng, int precision) {
        double[] latRange = {-90, 90}, lngRange = {-180, 180};
        StringBuilder hash = new StringBuilder();
        boolean evenBit = true; int bit = 0, ch = 0;
        while (hash.length() < precision) {
            double[] range = evenBit ? lngRange : latRange;            // alternate longitude / latitude bits
            double value = evenBit ? lng : lat;
            double mid = (range[0] + range[1]) / 2;
            if (value >= mid) { ch = (ch << 1) | 1; range[0] = mid; } else { ch = ch << 1; range[1] = mid; }
            evenBit = !evenBit;
            if (++bit == 5) { hash.append(BASE32.charAt(ch)); bit = 0; ch = 0; }   // 5 bits = 1 base32 char
        }
        return hash.toString();
    }

    // Haversine distance in km
    static double km(double lat1, double lng1, double lat2, double lng2) {
        double r = 6371, dLat = Math.toRadians(lat2 - lat1), dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return 2 * r * Math.asin(Math.sqrt(a));
    }

    record Driver(String id, double lat, double lng) { }

    public static void main(String[] args) {
        int precision = 6;
        List<Driver> drivers = List.of(
                new Driver("D1", 12.9718, 77.5945),     // very close to the rider (MG Road area)
                new Driver("D2", 12.9760, 77.6010),
                new Driver("D3", 12.9352, 77.6245),     // Koramangala, ~5 km
                new Driver("D4", 13.1986, 77.7066),     // airport, ~27 km
                new Driver("D5", 12.9700, 77.5900));

        // Index: geohash cell → drivers (in production: Redis sorted set / in-memory grid per city)
        Map<String, List<Driver>> index = new TreeMap<>();
        for (Driver d : drivers) index.computeIfAbsent(encode(d.lat(), d.lng(), precision), k -> new ArrayList<>()).add(d);
        System.out.println("driver cells:");
        index.forEach((cell, ds) -> System.out.println("  " + cell + " -> " + ds.stream().map(Driver::id).toList()));

        double riderLat = 12.9716, riderLng = 77.5946;
        String riderCell = encode(riderLat, riderLng, precision);
        // Simplification: search the coarser parent cell (~4.9 km). Real systems search the rider cell + its 8
        // neighbouring cells, because a driver 50 m away can sit just across a cell border with a different prefix.
        String searchPrefix = riderCell.substring(0, 5);
        System.out.println("rider cell " + riderCell + ", searching prefix " + searchPrefix);

        List<String> nearby = new ArrayList<>();
        index.forEach((cell, ds) -> {
            if (cell.startsWith(searchPrefix))
                for (Driver d : ds) nearby.add(String.format("%s %.2f km", d.id(), km(riderLat, riderLng, d.lat(), d.lng())));
        });
        nearby.sort(Comparator.comparingDouble(s -> Double.parseDouble(s.split(" ")[1])));
        System.out.println("nearest drivers: " + nearby);
    }
}
/* Expected output:
driver cells:
  tdr1v9 -> [D1, D5]
  tdr1vf -> [D2]
  tdr1w6 -> [D3]
  tdr706 -> [D4]
rider cell tdr1v9, searching prefix tdr1v
nearest drivers: [D1 0.02 km, D5 0.53 km, D2 0.85 km]
*/
