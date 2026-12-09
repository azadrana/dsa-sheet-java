/*
 * LLD: Elevator System
 * Requirements
 *   - N elevators, floors 0..max. People press UP/DOWN on a floor (external request)
 *     or a floor button inside the car (internal request).
 *   - A dispatcher assigns each external request to the best elevator.
 *   - Each elevator serves stops using the SCAN / LOOK algorithm:
 *     keep moving in the current direction while there are stops ahead, then reverse.
 * Patterns: Strategy (dispatching), State (direction), simulation with discrete time steps.
 */
import java.util.*;

public class ElevatorSystem {

    enum Direction { UP, DOWN, IDLE }

    static class Elevator {
        final int id; int floor = 0; Direction direction = Direction.IDLE;
        final TreeSet<Integer> stops = new TreeSet<>();
        final List<String> log = new ArrayList<>();
        Elevator(int id) { this.id = id; }

        void addStop(int f) { if (f != floor) stops.add(f); }

        // One time step: move one floor (LOOK algorithm)
        void step() {
            if (stops.isEmpty()) { direction = Direction.IDLE; return; }
            if (direction == Direction.IDLE) direction = stops.first() > floor ? Direction.UP : Direction.DOWN;
            if (direction == Direction.UP && stops.ceiling(floor) == null) direction = Direction.DOWN;   // nothing above → reverse
            if (direction == Direction.DOWN && stops.floor(floor) == null) direction = Direction.UP;     // nothing below → reverse
            floor += (direction == Direction.UP) ? 1 : -1;
            if (stops.remove(floor)) log.add("E" + id + " stops at " + floor);
        }

        int cost(int requestFloor, Direction requestDir) {          // lower = better
            int distance = Math.abs(floor - requestFloor);
            if (direction == Direction.IDLE) return distance;
            boolean onTheWay = (direction == Direction.UP && requestDir == Direction.UP && requestFloor >= floor)
                            || (direction == Direction.DOWN && requestDir == Direction.DOWN && requestFloor <= floor);
            return onTheWay ? distance : distance + 100;               // penalty: it must finish its trip first
        }
    }

    // Strategy: choose the elevator for an external (hall) call
    interface DispatchStrategy { Elevator choose(List<Elevator> elevators, int floor, Direction dir); }
    static class NearestSuitableElevator implements DispatchStrategy {
        public Elevator choose(List<Elevator> elevators, int floor, Direction dir) {
            return Collections.min(elevators, Comparator.comparingInt((Elevator e) -> e.cost(floor, dir)).thenComparingInt(e -> e.id));
        }
    }

    final List<Elevator> elevators = new ArrayList<>();
    final DispatchStrategy strategy;
    ElevatorSystem(int count, DispatchStrategy strategy) {
        for (int i = 1; i <= count; i++) elevators.add(new Elevator(i));
        this.strategy = strategy;
    }

    void hallCall(int floor, Direction dir) {
        Elevator e = strategy.choose(elevators, floor, dir);
        e.addStop(floor);
        System.out.println("hall call floor " + floor + " " + dir + " -> assigned to E" + e.id + " (at floor " + e.floor + ", " + e.direction + ")");
    }

    void carCall(int elevatorId, int floor) {
        elevators.get(elevatorId - 1).addStop(floor);
        System.out.println("inside E" + elevatorId + ": pressed " + floor);
    }

    void tick(int steps) {
        for (int i = 0; i < steps; i++) elevators.forEach(Elevator::step);
    }

    public static void main(String[] args) {
        ElevatorSystem building = new ElevatorSystem(2, new NearestSuitableElevator());
        building.elevators.get(1).floor = 10;                 // E2 waits at floor 10, E1 at ground

        building.hallCall(3, Direction.UP);                   // E1 is nearer
        building.hallCall(9, Direction.DOWN);                 // E2 is nearer
        building.tick(3);                                     // E1 reaches 3, E2 reaches 9
        building.carCall(1, 7);
        building.carCall(2, 0);
        building.hallCall(5, Direction.UP);                   // E1 is going up past 5 → on the way
        building.tick(9);
        building.carCall(1, 2);                               // E1 now goes back down
        building.tick(6);

        for (Elevator e : building.elevators) System.out.println(String.join(", ", e.log) + "  | now at " + e.floor + " " + e.direction);
    }
}
/* Expected output:
hall call floor 3 UP -> assigned to E1 (at floor 0, IDLE)
hall call floor 9 DOWN -> assigned to E2 (at floor 10, IDLE)
inside E1: pressed 7
inside E2: pressed 0
hall call floor 5 UP -> assigned to E1 (at floor 3, UP)
inside E1: pressed 2
E1 stops at 3, E1 stops at 5, E1 stops at 7, E1 stops at 2  | now at 2 IDLE
E2 stops at 9, E2 stops at 0  | now at 0 IDLE
*/
