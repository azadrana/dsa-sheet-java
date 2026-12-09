# 06 · Ride Sharing (Uber / Ola-like)

Core algorithm demo: [`GeohashNearbyDemo.java`](GeohashNearbyDemo.java) (geohash cells, nearest drivers by distance)

## 1. Requirements
**Functional**: riders request a ride and see an ETA/price; match with a nearby driver; live location tracking during the trip; trip history, payment, ratings.
**Non-functional**: matching in seconds, location updates in near real time, highly available, a driver can't be assigned to two rides (consistency for matching).

## 2. Estimation
- 5 M active drivers sending GPS every 4 s → **~1.25 M location updates/s**. Write heavy, but each update is tiny and only the latest matters.
- 20 M rides/day ≈ 230 ride requests/s.

## 3. High-level design
```mermaid
flowchart LR
    D[Driver app] -->|GPS every 4 s<br/>WebSocket| LS[Location Service]
    LS --> GEO[(Geo index in memory / Redis GEO<br/>cell → drivers)]
    R[Rider app] --> API[Ride API]
    API --> PR[Pricing / ETA Service<br/>surge, maps]
    API --> MS[Matching Service]
    MS --> GEO
    MS -->|offer ride| D
    MS --> TRIP[Trip Service] --> TDB[(Trips DB)]
    TRIP -->|events| K[(Kafka)] --> PAY[Payment] 
    K --> AN[Analytics / surge computation]
    LS -->|live location| R
```

## 4. Finding nearby drivers
- Can't scan 5 M drivers per request. Use a **spatial index**:
  - **Geohash**: lat/lng → string; nearby points share a prefix; search the rider's cell + 8 neighbours (demo).
  - **Quadtree**: recursively split dense areas into 4.
  - **H3 (hexagons)**: Uber's grid with uniform neighbour distances.
- Keep only the **latest** location per driver in memory (Redis `GEOADD drivers lng lat id` / `GEOSEARCH ... BYRADIUS 2 km`), sharded by city/region. History goes to Kafka → cold storage for analytics.

## 5. Matching flow
1. Rider requests → Matching finds the K nearest **available** drivers (sorted by ETA, not just straight-line distance).
2. Offer to the best driver with a timeout (~10 s); if declined/timeout, offer to the next.
3. **Prevent double assignment**: atomically change driver status `AVAILABLE → RESERVED` (Redis `SET NX` / conditional update / distributed lock per driver).
4. Accepted → Trip created (state machine: REQUESTED → ACCEPTED → ARRIVED → IN_PROGRESS → COMPLETED / CANCELLED).

## 6. Deep dives
- **Location ingestion**: WebSocket connections to location servers; batch writes; drop stale updates.
- **ETA**: road graph (Dijkstra/A*/contraction hierarchies) + live traffic + ML.
- **Surge pricing**: demand/supply per geo cell from the event stream, computed every minute.
- **Trip consistency**: trip and payment flow as a **saga** (charge after completion, refunds as compensation).
- **Scale by region**: cities are independent → shard everything by city/region; a region failure doesn't affect others.
- **Privacy**: masked phone numbers, location access only during trips.

## Quick revision
Driver GPS → location service → in-memory geo index (geohash/H3, Redis GEO) sharded by city. Match by ETA with atomic driver reservation. Trip state machine + events (Kafka) for payment, surge and analytics.
