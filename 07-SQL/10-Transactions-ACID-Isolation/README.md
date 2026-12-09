# 10 · Transactions, ACID and Isolation Levels

Runnable demo (ROLLBACK, COMMIT, SAVEPOINT, failure): [`queries.sql`](queries.sql)

## Transaction
A group of statements that must succeed or fail **together**.

> Real-life example: an ATM transfer of ₹1000. "Debit A" and "credit B" must both happen. If the power fails after the debit, the debit must be undone.

```sql
BEGIN;
UPDATE accounts SET balance = balance - 1000 WHERE id = 'A';
UPDATE accounts SET balance = balance + 1000 WHERE id = 'B';
COMMIT;        -- or ROLLBACK; on any error
```

## ACID
| Property | Meaning | How DBs provide it |
|---|---|---|
| **A**tomicity | all or nothing | undo log / rollback |
| **C**onsistency | constraints are always valid after a transaction | constraints, triggers, app rules |
| **I**solation | concurrent transactions don't see each other's half-done work | locks, MVCC |
| **D**urability | committed data survives crashes | write-ahead log (WAL / redo log) flushed to disk |

## Concurrency problems
| Problem | What happens |
|---|---|
| **Dirty read** | T1 reads data T2 has changed but **not committed**; T2 rolls back → T1 used fake data |
| **Non-repeatable read** | T1 reads a row twice and gets different values because T2 **updated** and committed in between |
| **Phantom read** | T1 runs the same range query twice and gets **new rows** because T2 inserted them |
| **Lost update** | T1 and T2 both read 100, both write 100+10 → one update is lost |

## Isolation levels (SQL standard)
| Level | Dirty read | Non-repeatable read | Phantom |
|---|---|---|---|
| READ UNCOMMITTED | possible | possible | possible |
| READ COMMITTED | ✅ prevented | possible | possible |
| REPEATABLE READ | ✅ | ✅ prevented | possible (standard) |
| SERIALIZABLE | ✅ | ✅ | ✅ prevented |

- Defaults: **PostgreSQL, Oracle, SQL Server → READ COMMITTED**. **MySQL InnoDB → REPEATABLE READ** (which also blocks most phantoms using next-key locks).
- Higher isolation = more correctness, less concurrency.
- Set it: `SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;` or Spring `@Transactional(isolation = Isolation.SERIALIZABLE)`.

## Locks and MVCC
- **Shared (read) lock**: many readers allowed. **Exclusive (write) lock**: one writer, no others.
- **Row-level** locks (InnoDB, PostgreSQL) vs table locks.
- `SELECT ... FOR UPDATE`: lock rows you're about to change (pessimistic locking).
- **MVCC** (Multi-Version Concurrency Control): writers create new row versions, and readers see a consistent **snapshot**, so readers don't block writers. Used by PostgreSQL, MySQL InnoDB, Oracle.

## Preventing lost updates
1. Atomic update: `UPDATE stock SET qty = qty - 1 WHERE id = 1 AND qty > 0;`
2. Pessimistic: `SELECT ... FOR UPDATE` then update.
3. Optimistic: version column, `UPDATE ... SET version = version + 1 WHERE id = ? AND version = ?` (0 rows = conflict, retry). That's JPA `@Version` ([Hibernate lesson](../../06-Hibernate-JPA/07-Caching-Locking-Performance/)).
4. SERIALIZABLE isolation.

## Deadlock
T1 locks row A and wants B; T2 locks B and wants A → both wait forever. The DB detects it and kills one (it gets an error and should **retry**).
Avoid: always lock rows in the **same order**, keep transactions **short**, add proper indexes (fewer rows locked).

## Quick revision
- ACID: atomic, consistent, isolated, durable (WAL).
- Dirty → non-repeatable → phantom; the levels RC → RR → SERIALIZABLE prevent them in turn.
- Defaults: Postgres READ COMMITTED, MySQL REPEATABLE READ.
- Lost update fixes: atomic UPDATE, FOR UPDATE, version column.
- Deadlock: same lock order, short transactions, retry.
