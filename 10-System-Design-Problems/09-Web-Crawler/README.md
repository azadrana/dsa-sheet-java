# 09 · Web Crawler

## 1. Requirements
**Functional**: start from seed URLs, download pages, extract links, repeat; store page content for indexing; re-crawl pages periodically.
**Non-functional**: scale to billions of pages, **politeness** (don't overload any website, respect `robots.txt`), robustness (bad HTML, traps, timeouts), avoid duplicates, extensible (images, PDFs).

## 2. Estimation
- 1 B pages/month → ~400 pages/s (peak 800). Average page 500 KB → **500 TB/month** of raw HTML (compressed much less).

## 3. High-level design
```mermaid
flowchart LR
    SEED[Seed URLs] --> FR[URL Frontier<br/>priority + per-host queues]
    FR --> FW[Fetcher workers]
    FW --> DNS[DNS cache]
    FW --> RB[robots.txt cache]
    FW -->|HTML| CS[(Content store<br/>object storage)]
    FW --> PARSE[Parser / link extractor]
    PARSE --> DD{Content seen?<br/>hash / SimHash}
    PARSE --> UF{URL seen?<br/>Bloom filter + URL DB}
    UF -- new --> FR
    CS --> IDX[Indexer / downstream]
```

## 4. Key components
- **URL Frontier**: decides *what* to crawl next and *when*.
  - **Priority** queues (PageRank, freshness, site importance).
  - **Politeness**: one queue per host, and a worker only takes from a host after its delay (e.g. 1 request per host per few seconds, or the `Crawl-delay` in robots.txt).
- **Fetcher**: async HTTP with timeouts, a DNS cache (DNS lookups are slow), and respects robots.txt (cached per host).
- **Parser**: extracts links, normalizes URLs (lowercase host, remove fragments, resolve relative links).
- **URL dedupe**: Bloom filter for fast "seen?" checks + a persistent URL store.
- **Content dedupe**: hash of the content (exact duplicates) or **SimHash** (near duplicates: mirrors, small differences).

## 5. Deep dives
- **BFS vs DFS**: crawl mostly breadth-first with priorities; DFS falls into deep traps.
- **Crawler traps**: infinite calendars or session ids in URLs → max depth, URL length limits, pattern blacklists.
- **Distributed crawling**: partition URLs by **host hash** across crawler nodes so a single node owns each host's politeness queue (consistent hashing).
- **Re-crawl**: frequency based on how often a page changes (news hourly, static pages monthly); use `If-Modified-Since`/ETags.
- **Robustness**: checkpoint the frontier; a crash shouldn't lose progress; retry failed fetches with backoff.
- **Dynamic sites**: headless browsers for JS-rendered pages (expensive; use selectively).

## Quick revision
Frontier (priority + per-host politeness queues) → fetchers (DNS + robots cache) → store content → parse links → dedupe URLs (Bloom filter) and content (hash/SimHash) → back to frontier. Partition by host.
