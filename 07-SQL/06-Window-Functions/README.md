# 06 · Window Functions

Queries with real output: [`queries.sql`](queries.sql)

## The idea
GROUP BY **collapses** rows into one per group. A window function **keeps every row** and adds a calculated value from a "window" of related rows.

> Real-life example: in a class result sheet, each student's row also shows their rank and the class average. Nobody's row disappears.

```sql
function(...) OVER (
    PARTITION BY dept_id      -- split into groups (optional)
    ORDER BY salary DESC      -- order inside each group (optional)
    ROWS BETWEEN ...          -- frame: which rows around the current row (optional)
)
```

## The functions
| Type | Functions |
|---|---|
| Ranking | `ROW_NUMBER()`, `RANK()`, `DENSE_RANK()`, `NTILE(n)`, `PERCENT_RANK()`, `CUME_DIST()` |
| Offset | `LAG(col, n)`, `LEAD(col, n)`, `FIRST_VALUE`, `LAST_VALUE`, `NTH_VALUE` |
| Aggregate | `SUM`, `AVG`, `COUNT`, `MIN`, `MAX` with `OVER (...)` |

## ROW_NUMBER vs RANK vs DENSE_RANK
| salary | ROW_NUMBER | RANK | DENSE_RANK |
|---|---|---|---|
| 150000 | 1 | 1 | 1 |
| 98000 | 2 | 2 | 2 |
| 95000 | 3 | 3 | 3 |
| 90000 | 4 | 4 | 4 |
| 90000 | 5 | 4 | 4 |
| 70000 | 6 | **6** (gap) | **5** (no gap) |

- ROW_NUMBER: always unique (ties broken arbitrarily → add a tie-breaker).
- RANK: ties share a rank, then skips.
- DENSE_RANK: ties share a rank, no gaps → use for "N-th highest salary".

## Frames
- With `ORDER BY` and no frame, the default is `RANGE BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW`, which gives a **running total**.
- `ROWS BETWEEN 2 PRECEDING AND CURRENT ROW` gives a 3-row moving average.
- `LAST_VALUE` needs `ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING`, or it just returns the current row.
- `RANGE` treats rows with equal ORDER BY values as peers; `ROWS` counts physical rows.

## Classic uses
1. **Top N per group**: `ROW_NUMBER() OVER (PARTITION BY dept ORDER BY salary DESC)` then `WHERE rn <= N` (in an outer query/CTE, because WHERE runs before window functions).
2. **Running totals and moving averages.**
3. **Compare with previous row**: LAG for day-over-day growth, gaps between orders.
4. **Percent of total**: `x / SUM(x) OVER ()`.
5. **Gaps and islands** (consecutive days): `date - ROW_NUMBER()` is constant within a streak (lesson 11, P14).
6. **Deduplicate**: keep `ROW_NUMBER() = 1` per duplicate key.

## Where can they be used?
Only in **SELECT** and **ORDER BY** (they are computed after WHERE/GROUP BY/HAVING). To filter on them, wrap the query in a CTE or subquery.

## Quick revision
- Window = aggregate without collapsing rows.
- PARTITION BY = groups, ORDER BY = order, frame = range of rows.
- DENSE_RANK for N-th highest; ROW_NUMBER for top-N-per-group and dedup.
- LAG/LEAD for previous/next. LAST_VALUE needs a full frame.
