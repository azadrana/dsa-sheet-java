# 08 · Typeahead / Search Autocomplete

Core algorithm demo: [`TypeaheadTrie.java`](TypeaheadTrie.java) (trie with cached top-K per node)

## 1. Requirements
**Functional**: as the user types, show the top 5–10 suggestions for the prefix, ranked by popularity (optionally personalized, trending, localized).
**Non-functional**: **< 100 ms** end to end (ideally < 20 ms server side), very high QPS (every keystroke), highly available; suggestions may be slightly stale (minutes/hours).

## 2. Estimation
- 100 M DAU × 10 searches × ~6 keystrokes = 6 B requests/day ≈ **70k QPS** (peak 150k+).
- Unique queries: a few hundred million; the trie for the top ~10–50 M phrases fits in memory of a server (sharded if needed).

## 3. Design
```mermaid
flowchart LR
    U[Search box] -->|debounced keystrokes| CDN[CDN / edge cache<br/>popular prefixes]
    CDN --> LB[LB] --> TS[Typeahead Service<br/>in-memory trie with top-K]
    SL[Search logs] --> K[(Kafka)] --> AGG[Aggregation job<br/>counts per phrase, decay]
    AGG --> BUILD[Trie builder<br/>offline, e.g. hourly]
    BUILD --> SNAP[(Trie snapshots<br/>object storage)]
    SNAP -->|load / hot swap| TS
```

## 4. Core data structure
- **Trie** where each node stores the **top-K completions** for its prefix (precomputed). A query walks `len(prefix)` nodes and returns the cached list: **O(length)**, no subtree search.
- Memory trade-off: storing top-K at every node costs space; limit prefix length (e.g. 20 chars) and K.
- Alternative: a key-value store `prefix → [top suggestions]` (Redis), easy to shard and cache.

## 5. Data collection and updates
- Log every completed search → Kafka → aggregate counts over windows with **time decay** (recent searches weigh more) → rebuild the trie offline and **hot swap** it.
- **Trending**: a fast path with a streaming job (last 15 min counts) that boosts rising queries.
- Filter offensive/illegal suggestions before publishing.

## 6. Deep dives
- **Client**: debounce (~150 ms), cancel stale requests, cache recent prefixes locally.
- **Caching**: short prefixes ("a", "ip") are extremely hot → CDN/edge and browser cache with a TTL of minutes.
- **Sharding**: by prefix range (a–c, d–f...), balanced by traffic, not alphabet size; or replicate the full trie on every server if it fits (simplest, read-only).
- **Personalization**: merge global suggestions with the user's own recent searches on the fly.
- **Multi-language/region**: one trie per locale.

## Quick revision
Trie with precomputed top-K per node (O(prefix length) lookups), built offline from aggregated search logs with decay, hot-swapped; CDN + client debounce for the hottest prefixes; streaming boost for trending.
