/*
 * LLD: Parking Lot
 * Requirements
 *   - Multiple floors, each with spots of type SMALL (bike), MEDIUM (car), LARGE (bus/truck).
 *   - A vehicle parks in the first free spot that FITS (bike can use any, car medium/large, truck large only).
 *   - Entry gives a ticket; exit calculates the fee by hours and vehicle type, and frees the spot.
 *   - Show free spots per floor.
 * Patterns: Strategy (pricing), Singleton-like single lot instance, enums for types.
 */
import java.util.*;

public class ParkingLot {

    enum VehicleType { BIKE, CAR, TRUCK }
    enum SpotSize { SMALL, MEDIUM, LARGE }

    record Vehicle(String number, VehicleType type) { }

    static class Spot {
        final String id; final SpotSize size; Vehicle parked;
        Spot(String id, SpotSize size) { this.id = id; this.size = size; }
        boolean isFree() { return parked == null; }
        boolean fits(Vehicle v) {
            return switch (v.type()) {
                case BIKE -> true;                                   // a bike fits anywhere
                case CAR -> size != SpotSize.SMALL;
                case TRUCK -> size == SpotSize.LARGE;
            };
        }
    }

    static class Floor {
        final int number; final List<Spot> spots = new ArrayList<>();
        Floor(int number, int small, int medium, int large) {
            this.number = number;
            for (int i = 1; i <= small; i++) spots.add(new Spot("F" + number + "-S" + i, SpotSize.SMALL));
            for (int i = 1; i <= medium; i++) spots.add(new Spot("F" + number + "-M" + i, SpotSize.MEDIUM));
            for (int i = 1; i <= large; i++) spots.add(new Spot("F" + number + "-L" + i, SpotSize.LARGE));
        }
        Optional<Spot> findSpot(Vehicle v) {                       // smallest suitable spot first (spots are ordered by size)
            return spots.stream().filter(s -> s.isFree() && s.fits(v)).findFirst();
        }
        long free() { return spots.stream().filter(Spot::isFree).count(); }
    }

    record Ticket(int id, Vehicle vehicle, Spot spot, int entryHour) { }

    // Strategy: pricing can change (weekend pricing, flat rate) without touching ParkingLot
    interface PricingStrategy { int fee(VehicleType type, int hours); }
    static class HourlyPricing implements PricingStrategy {
        private final Map<VehicleType, Integer> ratePerHour = Map.of(VehicleType.BIKE, 10, VehicleType.CAR, 30, VehicleType.TRUCK, 80);
        public int fee(VehicleType type, int hours) { return Math.max(1, hours) * ratePerHour.get(type); }   // min 1 hour
    }

    private final List<Floor> floors = new ArrayList<>();
    private final Map<Integer, Ticket> activeTickets = new HashMap<>();
    private final PricingStrategy pricing;
    private int nextTicketId = 1;

    ParkingLot(PricingStrategy pricing) { this.pricing = pricing; }
    void addFloor(Floor f) { floors.add(f); }

    Optional<Ticket> park(Vehicle v, int hour) {
        for (Floor floor : floors) {
            Optional<Spot> spot = floor.findSpot(v);
            if (spot.isPresent()) {
                spot.get().parked = v;
                Ticket t = new Ticket(nextTicketId++, v, spot.get(), hour);
                activeTickets.put(t.id(), t);
                return Optional.of(t);
            }
        }
        return Optional.empty();                                     // lot full for this vehicle type
    }

    int exit(int ticketId, int hour) {
        Ticket t = activeTickets.remove(ticketId);
        if (t == null) throw new IllegalArgumentException("invalid ticket " + ticketId);
        t.spot().parked = null;                                     // free the spot
        return pricing.fee(t.vehicle().type(), hour - t.entryHour());
    }

    String availability() {
        StringJoiner sj = new StringJoiner(", ");
        for (Floor f : floors) sj.add("floor " + f.number + ": " + f.free() + " free");
        return sj.toString();
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(new HourlyPricing());
        lot.addFloor(new Floor(1, 1, 1, 0));          // 1 small, 1 medium
        lot.addFloor(new Floor(2, 0, 1, 1));          // 1 medium, 1 large

        List<Vehicle> arrivals = List.of(
                new Vehicle("KA01-BIKE", VehicleType.BIKE),
                new Vehicle("KA02-CAR", VehicleType.CAR),
                new Vehicle("KA03-CAR", VehicleType.CAR),
                new Vehicle("KA04-TRUCK", VehicleType.TRUCK),
                new Vehicle("KA05-CAR", VehicleType.CAR));
        List<Ticket> tickets = new ArrayList<>();
        for (Vehicle v : arrivals) {
            Optional<Ticket> t = lot.park(v, 9);
            System.out.println(v.number() + " -> " + t.map(x -> "ticket #" + x.id() + " spot " + x.spot().id).orElse("LOT FULL"));
            t.ifPresent(tickets::add);
        }
        System.out.println(lot.availability());

        System.out.println("KA02-CAR exits at 12:00, fee = Rs " + lot.exit(tickets.get(1).id(), 12));
        System.out.println("KA04-TRUCK exits at 9:00, fee = Rs " + lot.exit(tickets.get(3).id(), 9) + " (minimum 1 hour)");
        System.out.println(lot.availability());
        System.out.println("KA05-CAR tries again -> " + lot.park(new Vehicle("KA05-CAR", VehicleType.CAR), 13).map(x -> "spot " + x.spot().id).orElse("LOT FULL"));
    }
}
/* Expected output:
KA01-BIKE -> ticket #1 spot F1-S1
KA02-CAR -> ticket #2 spot F1-M1
KA03-CAR -> ticket #3 spot F2-M1
KA04-TRUCK -> ticket #4 spot F2-L1
KA05-CAR -> LOT FULL
floor 1: 0 free, floor 2: 0 free
KA02-CAR exits at 12:00, fee = Rs 90
KA04-TRUCK exits at 9:00, fee = Rs 80 (minimum 1 hour)
floor 1: 1 free, floor 2: 1 free
KA05-CAR tries again -> spot F1-M1
*/
