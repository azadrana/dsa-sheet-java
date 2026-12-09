# 03 · Aggregation, GROUP BY and HAVING

Queries with real output: [`queries.sql`](queries.sql)

## Aggregate functions
| Function | Meaning | NULLs |
|---|---|---|
| `COUNT(*)` | number of rows | counted |
| `COUNT(col)` | rows where col is not NULL | skipped |
| `COUNT(DISTINCT col)` | unique non-NULL values | skipped |
| `SUM`, `AVG` | total, average | skipped (AVG of 10, NULL, 20 = 15) |
| `MIN`, `MAX` | smallest, largest | skipped |

## GROUP BY
Groups rows with the same value and returns **one row per group**.

> Real-life example: put all exam papers into piles by class (GROUP BY class), then count each pile (COUNT).

Rule: every column in SELECT must be either **in GROUP BY** or **inside an aggregate**.
NULL values form their own group.

## WHERE vs HAVING
| WHERE | HAVING |
|---|---|
| Filters **rows** | Filters **groups** |
| Runs **before** GROUP BY | Runs **after** GROUP BY |
| Cannot use aggregates | Uses aggregates (`HAVING COUNT(*) > 2`) |

Put conditions in WHERE whenever possible. Fewer rows to group is faster.

## Conditional aggregation (pivot)
```sql
SUM(CASE WHEN status = 'DELIVERED' THEN 1 ELSE 0 END) AS delivered
```
Turns row values into columns. Very common in reports and interviews.

## Common mistakes
- Selecting a non-grouped column (`SELECT dept_id, name, MAX(salary) ... GROUP BY dept_id`). To get "the employee with the max salary", use a window function or join (lessons 05/06).
- Using `COUNT(col)` when you meant `COUNT(*)` (NULLs are skipped).
- Using HAVING for row filters.

## Quick revision
- COUNT(*) counts rows; COUNT(col) skips NULLs.
- WHERE → GROUP BY → HAVING.
- CASE inside SUM to pivot.
