# 01 · SQL Basics

Queries with real output: [`queries.sql`](queries.sql)

## What is SQL?
**S**tructured **Q**uery **L**anguage is used to talk to relational databases (MySQL, PostgreSQL, Oracle, SQL Server, SQLite).
Data lives in **tables** (rows + columns). You describe **what** you want and the database decides **how** to get it.

| Category | Commands | Purpose |
|---|---|---|
| DQL (query) | `SELECT` | Read data |
| DML (manipulate) | `INSERT`, `UPDATE`, `DELETE` | Change rows |
| DDL (define) | `CREATE`, `ALTER`, `DROP`, `TRUNCATE` | Change structure |
| DCL (control) | `GRANT`, `REVOKE` | Permissions |
| TCL (transaction) | `COMMIT`, `ROLLBACK`, `SAVEPOINT` | Transactions |

## Anatomy of a SELECT
```sql
SELECT   name, salary            -- 5. which columns
FROM     employees               -- 1. which table
WHERE    dept_id = 1             -- 2. which rows
GROUP BY ...                     -- 3. make groups
HAVING   ...                     -- 4. which groups
ORDER BY salary DESC             -- 6. sort
LIMIT    3;                      -- 7. how many
```

### Logical execution order (very important)
`FROM → JOIN → WHERE → GROUP BY → HAVING → SELECT → DISTINCT → ORDER BY → LIMIT`

That's why you **cannot** use a SELECT alias inside WHERE (WHERE runs first), but you **can** use it in ORDER BY.

## Key ideas
- **Aliases**: `salary AS monthly_pay` (column), `employees e` (table).
- **ORDER BY** has no default order guarantee without it. Never rely on "natural" row order.
- **LIMIT/OFFSET** for pagination. Large OFFSETs are slow; use keyset pagination (`WHERE id > last_seen_id`) for big tables.
- **DISTINCT** removes duplicate rows in the result.

## NULL = unknown
- `NULL = NULL` is not true; it's **unknown**, so `WHERE email = NULL` returns nothing.
- Use `IS NULL` / `IS NOT NULL`.
- Any arithmetic with NULL gives NULL (`salary + NULL = NULL`).
- `COALESCE(a, b, c)` returns the first non-NULL value.

## Common mistakes
- Mixing AND/OR without brackets.
- `= NULL` instead of `IS NULL`.
- `SELECT *` in production code (fetches unused columns, breaks when columns change).

## Quick revision
- Execution order: FROM, WHERE, GROUP BY, HAVING, SELECT, ORDER BY, LIMIT.
- NULL needs IS NULL. COALESCE for defaults.
- Always ORDER BY when the order matters.
