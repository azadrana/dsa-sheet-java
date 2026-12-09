# 05 · Video Streaming (YouTube / Netflix-like)

## 1. Requirements
**Functional**: upload videos, watch videos (smooth on any network/device), search, view counts, recommendations.
**Non-functional**: smooth playback (fast start, little buffering), highly available, huge storage and bandwidth, global users, uploads can be processed asynchronously.

## 2. Estimation
- 500 M DAU watch 5 videos/day → 2.5 B views/day ≈ 30k views/s.
- 500k uploads/day × 300 MB raw → **150 TB/day**; after transcoding into ~6 resolutions, ~2–3× more.
- Bandwidth: 30k concurrent-start/s × ~3 Mbps → **tens of Tbps** → must be served by **CDNs**, not origin servers.

## 3. Upload pipeline
```mermaid
flowchart LR
    C[Creator app] -->|1. get pre-signed URL| API[Upload API]
    C -->|2. upload chunks directly| RAW[(Raw video bucket)]
    RAW -->|3. event| Q[(Queue)]
    Q --> T[Transcoding workers<br/>split into segments,<br/>encode 240p..4K, H.264/VP9/AV1]
    T --> PROC[(Processed segments bucket)]
    T --> TH[Thumbnails, captions,<br/>content moderation]
    T -->|4. ready| META[(Metadata DB)]
    PROC --> CDN[CDN edge servers]
```
- **Resumable chunked upload** directly to object storage via a pre-signed URL, so app servers don't carry video bytes.
- Transcoding is a **DAG of tasks** (split → encode per resolution in parallel → package → thumbnails); parallelizing over segments makes it fast.

## 4. Playback
```mermaid
flowchart LR
    V[Viewer] -->|watch?v=id| API[Video API] --> META[(Metadata + cache)]
    API -->|manifest URL| V
    V -->|segments| CDN[Nearest CDN edge] -->|miss| ORIGIN[(Origin storage)]
```
- **Adaptive bitrate streaming (HLS / MPEG-DASH)**: the video is cut into 2–10 s segments at several qualities. The player downloads a **manifest** and picks the quality per segment based on the current bandwidth (switches from 1080p to 480p when the network drops, without stopping).
- **CDN**: popular videos are cached at edges near users; long-tail videos come from the origin or regional caches. Netflix even places cache boxes inside ISPs (Open Connect).
- Pre-fetch the next segments; start with a low quality for a fast first frame.

## 5. Data model
```
videos(video_id, owner_id, title, description, status: UPLOADING/PROCESSING/READY, duration, created_at)
video_files(video_id, resolution, codec, manifest_url)
views_counter: Redis / stream aggregation → periodic write to DB
```
Metadata in SQL/NoSQL with caching; search via Elasticsearch; the bytes in object storage (S3/GCS).

## 6. Deep dives
- **View counts**: high write rate → count in Kafka/stream processing or Redis, persist in batches; eventual consistency is acceptable.
- **Recommendations**: offline ML on watch history → candidate lists stored per user → ranking online.
- **Cost**: storage tiers (hot → cold for old videos), encode popular videos in more formats (AV1) to save bandwidth.
- **Copyright / safety**: fingerprinting (Content ID), moderation in the pipeline.
- **Live streaming**: ingest (RTMP/SRT) → real-time transcoding → low-latency HLS/WebRTC → CDN.

## Quick revision
Pre-signed chunked upload → queue → parallel transcoding into segments at many bitrates → object storage → CDN. Playback with HLS/DASH adaptive bitrate. Metadata DB + cache; counts async.
