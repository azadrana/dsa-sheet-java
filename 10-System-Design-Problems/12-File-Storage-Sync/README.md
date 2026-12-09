# 12 · File Storage and Sync (Google Drive / Dropbox-like)

## 1. Requirements
**Functional**: upload/download files, sync across devices automatically, share with others (view/edit), version history, offline edits synced later.
**Non-functional**: **never lose data** (high durability), large files (GBs), bandwidth-efficient sync, consistency of metadata, scale to billions of files.

## 2. Estimation
- 50 M users × 10 GB average = **500 PB** of storage → object storage with replication/erasure coding.
- Most files change by small edits → upload only changes.

## 3. High-level design
```mermaid
flowchart LR
    C[Desktop / mobile client<br/>watcher + chunker + local DB] -->|metadata API| MS[Metadata Service]
    MS --> MDB[(Metadata DB<br/>files, versions, chunks, ACLs)]
    C -->|upload/download chunks<br/>pre-signed URLs| BS[(Block storage<br/>S3 / object store)]
    MS -->|change events| K[(Queue / notification)]
    K --> NS[Sync notification service<br/>long poll / WebSocket]
    NS -->|"file X changed"| C2[Other devices]
    BS --> CDN[CDN for downloads / shared links]
```

## 4. Key ideas
- **Chunking**: split files into blocks (e.g. 4 MB); each block identified by its **content hash (SHA-256)**.
  - Changed file → re-upload only the changed blocks (**delta sync**).
  - **Deduplication**: identical blocks (same hash) stored once across all users.
  - Resumable uploads: retry only failed blocks.
- **Metadata vs data**: metadata (file tree, versions, block lists, permissions) in a strongly consistent DB (sharded SQL); bytes in object storage.
- **Upload flow**: client chunks + hashes → asks the metadata service which blocks are missing → uploads only those directly to storage → commits a new **file version** = ordered list of block hashes (atomic metadata commit).
- **Sync flow**: other devices get a notification (long polling/WebSocket) → fetch the new version's block list → download missing blocks → rebuild the file.

## 5. Deep dives
- **Conflicts**: two devices edit the same file offline → detect by base version mismatch at commit; keep both ("file (conflicted copy)") or merge for supported formats. Real-time co-editing (Docs) uses OT/CRDTs instead.
- **Versioning**: keep old block lists; blocks are immutable and garbage-collected when no version references them.
- **Durability**: object storage replicates across zones (11 nines); erasure coding saves space vs 3× replication; cold tiers for old versions.
- **Sharing/ACLs**: permission checks in the metadata service; shared links with tokens and expiry.
- **Bandwidth**: compression, throttle background sync, LAN sync between devices.
- **Security**: encryption in transit and at rest; optional client-side encryption.

## Quick revision
Chunk files by content hash → upload only missing blocks (delta sync + dedupe) to object storage; metadata (versions = block lists, ACLs) in a consistent DB; notify devices via long poll/WebSocket; resolve conflicts by version check.
