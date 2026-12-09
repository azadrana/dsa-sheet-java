# 02 · Filtering and Functions

Queries with real output: [`queries.sql`](queries.sql)

## Filtering operators
| Operator | Example | Note |
|---|---|---|
| `=, <>, <, >, <=, >=` | `salary >= 60000` | `<>` and `!=` both work in most DBs |
| `IN (...)` | `city IN ('Delhi', 'Pune')` | Short for many ORs |
| `BETWEEN a AND b` | `salary BETWEEN 60000 AND 90000` | **Inclusive** both ends |
| `LIKE` | `name LIKE 'R%'` | `%` any characters, `_` exactly one |
| `IS NULL` | `email IS NULL` | Never `= NULL` |
| `NOT` | `NOT IN`, `NOT LIKE`, `NOT BETWEEN` | |

### The NOT IN + NULL trap
`dept_id NOT IN (1, 2, NULL)` means `dept_id <> 1 AND dept_id <> 2 AND dept_id <> NULL`.
The last part is **unknown**, so no row qualifies. The same happens with `NOT IN (SELECT ...)` when the subquery returns a NULL. **Use `NOT EXISTS`** instead.

## CASE expression (if/else)
```sql
CASE WHEN salary >= 95000 THEN 'High'
     WHEN salary >= 60000 THEN 'Medium'
     ELSE 'Low' END AS band
```
Used in SELECT, ORDER BY, GROUP BY and inside aggregates (pivoting, lesson 03).

## Functions cheat sheet (SQLite / PostgreSQL / MySQL)
| Purpose | SQLite | PostgreSQL | MySQL |
|---|---|---|---|
| Concatenate | `a \|\| b` | `a \|\| b`, `CONCAT` | `CONCAT(a, b)` |
| Length | `LENGTH` | `LENGTH` | `CHAR_LENGTH` |
| Substring | `SUBSTR(s, 1, 3)` | `SUBSTRING(s, 1, 3)` | `SUBSTRING(s, 1, 3)` |
| Upper/lower | `UPPER/LOWER` | same | same |
| Current date | `DATE('now')` | `CURRENT_DATE` | `CURDATE()` |
| Year of a date | `STRFTIME('%Y', d)` | `EXTRACT(YEAR FROM d)` | `YEAR(d)` |
| Add days | `DATE(d, '+30 days')` | `d + INTERVAL '30 days'` | `DATE_ADD(d, INTERVAL 30 DAY)` |
| Days between | `JULIANDAY(a) - JULIANDAY(b)` | `a - b` | `DATEDIFF(a, b)` |
| Null default | `COALESCE` / `IFNULL` | `COALESCE` | `COALESCE` / `IFNULL` |
| Round | `ROUND(x, 2)` | same | same |

## Date range tip
Use `order_date >= '2024-02-01' AND order_date < '2024-03-01'` instead of `MONTH(order_date) = 2`.
It's correct for timestamps too, and it can use an index (lesson 08).

## Integer division
`7 / 2 = 3` in SQLite, PostgreSQL and SQL Server (both operands are integers). Write `7 / 2.0` or `CAST(x AS DECIMAL)` for 3.5.

## Quick revision
- BETWEEN is inclusive. LIKE: `%` many, `_` one.
- NOT IN with NULL returns nothing → use NOT EXISTS.
- CASE = if/else. Use half-open date ranges.
