# LLD 01 · Parking Lot

Code: [`ParkingLot.java`](ParkingLot.java) · Run: `java ParkingLot.java`

## Requirements (clarify these first in an interview)
- Multiple floors; spot sizes SMALL / MEDIUM / LARGE.
- Vehicle types BIKE / CAR / TRUCK; each fits certain spot sizes.
- Entry issues a ticket; exit computes the fee (hourly, by vehicle type, minimum 1 hour) and frees the spot.
- Show availability per floor.
- Out of scope (mention them): payments, multiple gates, EV charging, reservations.

## Class diagram
```mermaid
classDiagram
    ParkingLot "1" --> "*" Floor
    Floor "1" --> "*" Spot
    Spot --> "0..1" Vehicle : parked
    ParkingLot --> PricingStrategy
    PricingStrategy <|.. HourlyPricing
    ParkingLot --> "*" Ticket
    Ticket --> Vehicle
    Ticket --> Spot
    class ParkingLot { +park(vehicle, hour) Ticket +exit(ticketId, hour) int +availability() }
    class Spot { id; size; +fits(vehicle) bool +isFree() bool }
    class PricingStrategy { <<interface>> +fee(type, hours) int }
```

## Design decisions
- **Spot.fits()** keeps the size rule in one place (a bike fits anywhere, a truck only LARGE).
- Spots are ordered small → large, so the **smallest suitable spot** is used first (cars don't waste truck spots).
- **Strategy pattern** for pricing: weekend or flat pricing = new class, no change to `ParkingLot` (Open/Closed).
- The ticket keeps the entry time and spot, so exit is O(1) with a `Map<ticketId, Ticket>`.

## Follow-up questions
| Question | Answer |
|---|---|
| Thread safety with many gates? | Synchronize spot assignment per floor, or `AtomicReference`/compare-and-set on the spot; in a DB use a row lock / unique constraint. |
| Faster spot search? | Keep a free-spot queue per (floor, size) instead of scanning. O(1) park. |
| Display boards? | Observer: floors publish availability changes to display panels. |
| Different entry/exit gates? | `Gate` entities calling the same `ParkingLot` service. |
