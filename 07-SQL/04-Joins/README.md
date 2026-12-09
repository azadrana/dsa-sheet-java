# 04 · Joins

Queries with real output: [`queries.sql`](queries.sql)

## Join types
```
 INNER          LEFT           RIGHT          FULL
 (A ∩ B)        (all A)        (all B)        (A ∪ B)
  A ●● B         A ●●○ B        A ○●● B        A ●●● B
```
| Join | Returns | Example use |
|---|---|---|
| `INNER JOIN` | only matching rows | employees with their department |
| `LEFT JOIN` | all left rows + matches (NULL if none) | all customers, even without orders |
| `RIGHT JOIN` | all right rows + matches | rarely used (swap tables and use LEFT) |
| `FULL OUTER JOIN` | all rows from both | reconciliation reports (MySQL: LEFT UNION RIGHT) |
| `CROSS JOIN` | every combination (m × n) | generate all size/colour combinations |
| `SELF JOIN` | table joined with itself | employee ↔ manager |

> Real-life example: LEFT JOIN is like the class attendance list joined with today's test scores. Every student appears, and absent students get a blank (NULL) score.

## Patterns you must know
- **Anti join** (rows with no match): `LEFT JOIN ... WHERE right.id IS NULL` or `NOT EXISTS`.
- **Semi join** (rows with at least one match, no duplicates): `WHERE EXISTS (...)` or `IN (...)`.
- **ON vs WHERE in LEFT JOIN**: a condition on the right table in **WHERE** removes the NULL rows, turning it into an INNER JOIN. Put it in **ON** to keep all left rows (query 9).
- **Join + aggregate**: use `COALESCE(SUM(...), 0)` and LEFT JOIN to include zero rows.

## Row explosion
Joining a parent to two child tables (orders → items AND orders → payments) multiplies rows. Sums become wrong. Aggregate each child in a subquery first, then join.

## UNION vs UNION ALL
| UNION | UNION ALL |
|---|---|
| Removes duplicates (extra sort/hash) | Keeps all rows |
| Slower | Faster |

Both need the same number of columns with compatible types.

## How joins execute (interview bonus)
- **Nested loop**: for each row in A, look up B (fast with an index on B's join column).
- **Hash join**: build a hash table on the smaller table, probe with the other (large unsorted sets).
- **Merge join**: both inputs sorted on the key, walk them together.

## Quick revision
- INNER = matches only. LEFT = all left. Anti join = LEFT JOIN + IS NULL.
- Right-table filters go in ON for LEFT JOINs.
- UNION removes duplicates; UNION ALL is faster.
- Index foreign key columns used in joins.
