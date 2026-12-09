# LLD 02 · Elevator System

Code: [`ElevatorSystem.java`](ElevatorSystem.java) · Run: `java ElevatorSystem.java`

## Requirements
- N elevators, floors 0..max.
- **Hall call** (UP/DOWN button on a floor) → the dispatcher assigns an elevator.
- **Car call** (floor button inside) → added to that elevator's stops.
- Elevators serve stops efficiently, not first-come-first-served.

## Class diagram
```mermaid
classDiagram
    ElevatorSystem "1" --> "*" Elevator
    ElevatorSystem --> DispatchStrategy
    DispatchStrategy <|.. NearestSuitableElevator
    Elevator --> Direction
    class Elevator { id; floor; direction; stops: TreeSet +addStop(f) +step() +cost(floor, dir) int }
    class DispatchStrategy { <<interface>> +choose(elevators, floor, dir) Elevator }
    class Direction { <<enumeration>> UP DOWN IDLE }
```

## Algorithms
- **LOOK (elevator algorithm)**: keep moving in the current direction while there are stops ahead; then reverse. `TreeSet.ceiling/floor` find the next stop in O(log n).
- **Dispatch cost**: distance, plus a big penalty if the elevator is moving away or in the opposite direction. An idle or "on the way" elevator wins.
- Time is simulated with `tick()`, which makes the logic testable and deterministic.

## Patterns
- **Strategy** for dispatching (nearest, zone-based, least-loaded).
- **State**: direction drives behavior (could grow into full State classes: Moving, DoorsOpen, Maintenance).

## Follow-ups
- Capacity/weight limit, door open/close timing, emergency stop, maintenance mode (State pattern).
- Peak hours: zone dispatching (E1 for floors 0–10, E2 for 11–20).
- Concurrency: each elevator runs in its own thread with a `BlockingQueue` of requests.
