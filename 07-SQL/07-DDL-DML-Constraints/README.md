# 07 · DDL, DML and Constraints

Queries with real output (including the errors constraints raise): [`queries.sql`](queries.sql)

## Constraints = rules the database enforces
| Constraint | Guarantees | Example |
|---|---|---|
| `PRIMARY KEY` | unique + not null; one per table | `id INTEGER PRIMARY KEY` |
| `FOREIGN KEY` | value exists in the parent table | `dept_id REFERENCES departments(id)` |
| `UNIQUE` | no duplicates (NULLs usually allowed) | `email UNIQUE` |
| `NOT NULL` | value required | `name NOT NULL` |
| `CHECK` | custom rule | `CHECK (salary > 0)` |
| `DEFAULT` | value when none is given | `status DEFAULT 'ACTIVE'` |

Constraints are the **last line of defense**: even if the app has a bug, bad data can't get in.

### Foreign key actions
```sql
FOREIGN KEY (dept_id) REFERENCES departments(id)
    ON DELETE NO ACTION  -- the default (RESTRICT is similar): block deleting a parent that has children (query 7)
    ON DELETE CASCADE    -- delete children too
    ON DELETE SET NULL   -- keep children, clear the reference
```

### Primary key choices
| Natural key (email, PAN) | Surrogate key (auto id / UUID) |
|---|---|
| Has business meaning | No meaning, never changes |
| Can change → painful updates | Stable, small, fast joins |
Use a surrogate key + a UNIQUE constraint on the natural key.

## DML
- `INSERT INTO t (cols) VALUES (...), (...);`: always list the columns.
- `UPDATE t SET ... WHERE ...;`: **run the WHERE as a SELECT first**. An UPDATE without WHERE changes every row.
- `DELETE FROM t WHERE ...;`
- **UPSERT**: `INSERT ... ON CONFLICT (id) DO UPDATE` (PostgreSQL/SQLite) or `ON DUPLICATE KEY UPDATE` (MySQL) or `MERGE` (SQL Server/Oracle).
- `INSERT INTO t SELECT ...` copies query results.

## DELETE vs TRUNCATE vs DROP
| | DELETE | TRUNCATE | DROP |
|---|---|---|---|
| Removes | chosen rows (WHERE) | all rows | the whole table |
| Speed | slow (row by row, logged) | very fast | fast |
| Rollback | yes | depends on DB (yes in PostgreSQL, no in MySQL) | depends on DB |
| Triggers fire | yes | no | no |
| Identity reset | no | yes | n/a |

## Views
A **view** is a saved SELECT. Uses: hide complex joins, expose only some columns (security), stable API for reports.
A **materialized view** stores the result and must be refreshed.

## Quick revision
- PK = unique + not null. FK = must exist in parent. CHECK = custom rule.
- Test the WHERE before UPDATE/DELETE.
- UPSERT syntax differs by DB.
- DELETE (rows, rollback) vs TRUNCATE (all rows, fast) vs DROP (table).
