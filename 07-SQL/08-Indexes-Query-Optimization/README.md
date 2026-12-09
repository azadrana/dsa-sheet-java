# 08 · Indexes and Query Optimization

Real query plans before and after indexes: [`queries.sql`](queries.sql)

## What is an index?
A separate, **sorted** data structure (usually a **B+ tree**) that points to table rows.

> Real-life example: the index at the back of a book. To find "Recursion" you don't read all 500 pages (full table scan). You look it up in the sorted index and jump to page 212.

Without an index, `WHERE name = 'Priya'` reads every row: O(n). With a B+ tree index it's O(log n).

## B+ tree in one picture
```
                [ 50 | 100 ]                 ← root
              /      |       \
      [10|30]     [60|80]     [120|150]      ← internal nodes (just keys)
       / | \       / | \        / | \
     leaves (sorted keys + row pointers), linked left ↔ right for range scans
```
Good for `=`, `<`, `>`, `BETWEEN`, `ORDER BY`, prefix `LIKE 'abc%'`.
**Hash indexes** are good only for `=`.

## Clustered vs non-clustered
| Clustered | Non-clustered (secondary) |
|---|---|
| Table rows are **stored in index order** | Separate structure pointing to rows |
| Only **one** per table (usually the PK) | Many per table |
| MySQL InnoDB: PK is clustered | Lookup: index → PK/row (extra hop) |

## Types you should know
- **Composite index** `(customer_id, order_date)`: the **leftmost prefix rule** means it helps `customer_id = ?` and `customer_id = ? AND order_date > ?`, but **not** `order_date = ?` alone (query 6).
  Put equality columns first, range columns last.
- **Covering index**: contains every column the query needs, so the table is never read ("USING COVERING INDEX").
- **Unique index**: also enforces uniqueness.
- **Partial/filtered index**: `CREATE INDEX ... WHERE status = 'ACTIVE'` (PostgreSQL, SQLite).
- **Full-text index**: word search in text.

## When an index is NOT used
1. A function or calculation on the column: `UPPER(name) = 'X'`, `YEAR(d) = 2024`, `salary * 2 > 100`. Rewrite it, or create an expression index.
2. Leading wildcard: `LIKE '%ya'`.
3. Type mismatch / implicit conversion (`phone = 98765` when phone is VARCHAR).
4. `OR` across different columns (sometimes).
5. Low selectivity: if most rows match (e.g. gender), a scan is cheaper and the optimizer skips the index.
6. Not the leftmost column of a composite index.

## Cost of indexes
- Every INSERT/UPDATE/DELETE must update every index → slower writes.
- Extra disk and memory.
- So index columns used in **WHERE, JOIN ON, ORDER BY, GROUP BY**, especially **foreign keys**. Don't index everything.

## Reading a plan
| SQLite | PostgreSQL | MySQL | Meaning |
|---|---|---|---|
| `SCAN t` | `Seq Scan` | `type: ALL` | full table scan (bad on big tables) |
| `SEARCH t USING INDEX` | `Index Scan` | `type: ref/range` | uses an index |
| `USING COVERING INDEX` | `Index Only Scan` | `Using index` | never touches the table |
| `USE TEMP B-TREE` | `Sort` | `Using filesort` | extra sort step |

## Query optimization checklist
1. Look at the plan: `EXPLAIN` / `EXPLAIN ANALYZE`.
2. Add the right index (FKs, filters, composite in the right order).
3. Select only the needed columns (no `SELECT *`), which may allow a covering index.
4. Keep columns "sargable" (no functions on indexed columns).
5. Filter early (WHERE, not HAVING). Avoid `DISTINCT` to hide bad joins.
6. Replace correlated subqueries with JOINs/window functions when slow.
7. Paginate with keyset (`WHERE id > ?`) instead of large OFFSET.
8. Batch inserts, avoid N+1 queries from the app.
9. Update statistics (`ANALYZE`), and consider partitioning, caching, or read replicas for very large data.

## Quick revision
- Index = sorted B+ tree → O(log n) lookups, slower writes.
- One clustered index (the PK in InnoDB), many secondary.
- Composite: leftmost prefix; equality first, range last.
- Functions on columns and leading `%` kill index use.
- Always check `EXPLAIN`.
