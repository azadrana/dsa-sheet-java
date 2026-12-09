# 09 · How to Approach LLD (Low-Level Design) Questions

Related: [SOLID](../../04-Advanced-Java/08-SOLID-Principles/) · [Design patterns](../../04-Advanced-Java/07-Design-Patterns/) · Solved problems: [10-LLD-Problems](../10-LLD-Problems/)

## The steps (≈ 45–60 min, usually with working code)
1. **Clarify requirements** (5 min): core use cases, actors, what's out of scope. Write them down.
2. **Identify entities** (nouns) and their **relationships** (has-a, is-a, 1-to-many).
3. **Define behaviors** (verbs) → methods. Who owns each responsibility?
4. **Draw a class diagram**: classes, interfaces, enums, key fields and methods.
5. **Apply patterns** only where they fit (Strategy for interchangeable rules, State for status-driven behavior, Observer for notifications, Factory for creation, Singleton rarely).
6. **Write code**: start with the core flow; keep it compiling; add a small `main` to demonstrate.
7. **Discuss** concurrency, extensibility, edge cases, testing.

## Example: identifying entities (Parking Lot)
"A **parking lot** has many **floors**; each floor has **spots** of different **sizes**. A **vehicle** gets a **ticket** at entry and pays a **fee** at exit."
→ Nouns: ParkingLot, Floor, Spot, SpotSize, Vehicle, VehicleType, Ticket, (Pricing).
→ Verbs: park, exit, calculateFee, findSpot, showAvailability.

## Principles to show
| Principle | In LLD terms |
|---|---|
| **S**ingle responsibility | `Spot` knows if a vehicle fits; pricing lives in `PricingStrategy` |
| **O**pen/closed | new pricing or split types = new class, not edits to old code |
| **L**iskov | every `SplitStrategy` can replace another without breaking callers |
| **I**nterface segregation | small interfaces (`Notifier.notify`) |
| **D**ependency inversion | `ParkingLot` depends on the `PricingStrategy` interface, injected via constructor |
| Composition over inheritance | `Floor` *has* spots; avoid deep class trees |
| Encapsulation | keep fields private, expose behavior (`lot.park()`, not `spot.parked = v` from outside) |

## Pattern cheat sheet for LLD
| Situation | Pattern | Example |
|---|---|---|
| Algorithms/rules that vary | Strategy | pricing, split type, dispatch, payment method |
| Behavior depends on status | State | vending machine, order lifecycle, elevator |
| Notify many listeners | Observer | reservations, stock alerts, display boards |
| Complex object creation | Builder / Factory | `Pizza.builder()`, `VehicleFactory.create(type)` |
| Undo/redo, queue requests | Command | text editor, task scheduler |
| Pass a request along handlers | Chain of responsibility | ATM cash dispenser (2000 → 500 → 100), logging levels, approvals |
| Single shared instance | Singleton | configuration (prefer DI) |
| Wrap to add features | Decorator | toppings on coffee, logging around a service |

## Concurrency talking points
- Shared mutable state: who modifies it? Use `synchronized`, locks, atomic classes, or `ConcurrentHashMap.compute` ([Movie booking](../10-LLD-Problems/05-Movie-Ticket-Booking/)).
- In real systems the DB enforces it: unique constraints, row locks, optimistic versions.
- Prefer immutable value objects (`record`).

## UML relationship quick reference
| Relation | Meaning | Mermaid |
|---|---|---|
| Association | uses / knows | `A --> B` |
| Aggregation | has-a, parts can exist alone | `A o-- B` |
| Composition | owns, parts die with the whole | `A *-- B` |
| Inheritance | is-a | `B <|-- A` |
| Realization | implements an interface | `I <|.. A` |

## Quick revision
- Requirements → entities → behaviors → class diagram → patterns → code → concurrency/extensions.
- Strategy, State, Observer, Factory/Builder cover most LLD rounds.
- Show SOLID, encapsulation and a runnable `main`.
