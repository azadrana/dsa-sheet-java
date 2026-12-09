# 10 · Payment System (checkout / wallet)

## 1. Requirements
**Functional**: customers pay for orders (card, UPI, wallet) through external payment service providers (PSPs like Razorpay/Stripe); refunds; merchant payouts; transaction history.
**Non-functional**: **correctness above all** (never charge twice, never lose money), strong consistency for balances, auditability, security/compliance (PCI DSS), high availability; throughput is moderate (thousands TPS), not extreme.

## 2. High-level design
```mermaid
flowchart LR
    C[Checkout / Order Service] -->|create payment<br/>Idempotency-Key| PS[Payment Service]
    PS --> PDB[(Payments DB<br/>state machine)]
    PS -->|redirect / token| PSP[External PSP<br/>card networks, UPI]
    PSP -->|webhook: success / failure| PS
    PS --> LED[Ledger Service<br/>double-entry]
    LED --> LDB[(Ledger DB<br/>append-only)]
    PS -->|PaymentSucceeded<br/>via outbox| K[(Kafka)]
    K --> O[Order Service]
    K --> N[Notifications]
    REC[Reconciliation job<br/>daily] --> LDB
    REC --> PSPR[PSP settlement files]
```

## 3. Payment state machine
`CREATED → PENDING (sent to PSP) → SUCCEEDED / FAILED`, plus `REFUND_PENDING → REFUNDED`. Every transition is persisted; only valid transitions are allowed.

## 4. Deep dives
### Exactly-once effect: idempotency
- The client sends an **Idempotency-Key** (e.g. order id). The server stores `key → payment/result` with a unique constraint. A retried request (timeout, double click) returns the same result instead of charging again.
- Pass an idempotency key to the PSP too.

### Handling uncertainty (timeouts)
A timeout means **unknown**, not failure. Mark PENDING, then resolve through the PSP **webhook** or by **polling the PSP status API**. Never blindly retry a charge.

### Double-entry ledger
Every money movement = two entries that sum to zero: `debit customer 500, credit merchant_payable 500`. The ledger is **append-only** (corrections are new entries), so balances are derivable and auditable. Use ACID SQL (PostgreSQL) for the ledger.

### Reliable events
Update the payment row and an **outbox** row in one transaction; a relay publishes `PaymentSucceeded` to Kafka ([outbox pattern](../../08-Microservices/06-Data-Management-Saga-Outbox/)). Consumers (order, notifications) are idempotent.

### Reconciliation
Daily job compares the internal ledger with PSP/bank settlement reports; mismatches are flagged for automatic or manual fixing. The safety net that catches every other bug.

### Security and compliance
Never store raw card numbers: use PSP **tokenization**/hosted payment pages (keeps you out of most PCI scope). Encrypt sensitive data, strict access control, audit logs, fraud checks (velocity rules, ML risk scores), 3-D Secure/OTP.

### Wallet balance updates
`UPDATE wallets SET balance = balance - :amt, version = version + 1 WHERE id = :id AND balance >= :amt AND version = :v` (atomic, no negative balances, optimistic locking), recorded in the ledger in the same transaction.

## 5. Order ↔ payment as a saga
Order PENDING → payment succeeded → order CONFIRMED; payment failed → order CANCELLED + release inventory (compensation).

## Quick revision
Idempotency keys everywhere, payment state machine, PENDING on timeouts resolved by webhooks/polling, double-entry append-only ledger in ACID SQL, outbox for events, daily reconciliation, tokenization for card data.
