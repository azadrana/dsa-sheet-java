# 11 · Interview Query Problems

25 classic problems with solutions and verified output: [`queries.sql`](queries.sql)

| # | Problem | Key technique |
|---|---|---|
| P1 | Second highest salary | `MAX` with subquery |
| P2 | N-th highest salary | `DENSE_RANK` / `LIMIT OFFSET` |
| P3 | Highest paid per department | correlated subquery |
| P4 | Employees earning more than their manager | self join |
| P5 | Find duplicates | `GROUP BY ... HAVING COUNT(*) > 1` |
| P6 | Delete duplicates keeping one | `NOT IN (SELECT MIN(id) ... GROUP BY)` / ROW_NUMBER |
| P7 | Customers who never ordered | anti join |
| P8 | Departments with > 2 employees | `HAVING` |
| P9 | Top 3 products by revenue | join + group + order + limit |
| P10 | Top N per group | `DENSE_RANK() OVER (PARTITION BY ...)` |
| P11 | Running total | `SUM() OVER (ORDER BY ...)` |
| P12 | Month-over-month change | `LAG` |
| P13 | Orders on consecutive days | `LAG` + date diff |
| P14 | Longest streak (gaps and islands) | `date - ROW_NUMBER()` |
| P15 | First order per customer | `ROW_NUMBER() = 1` |
| P16 | Hired in the last 3 years | date arithmetic |
| P17 | Percent of department total | `SUM() OVER (PARTITION BY ...)` |
| P18 | Bought both A and B | `HAVING COUNT(DISTINCT ...) = 2` |
| P19 | Pivot rows to columns | conditional aggregation |
| P20 | Direct reports per manager | self LEFT JOIN + group |
| P21 | Median | ROW_NUMBER + COUNT window |
| P22 | Average order value per city | aggregate in a subquery, then join |
| P23 | Price above category average | `AVG() OVER (PARTITION BY ...)` |
| P24 | Swap values in one statement | `CASE` |
| P25 | Repeat customers across months | `COUNT(DISTINCT ...)` |

## How to approach any SQL question in an interview
1. **Clarify**: ties? NULLs? "top" by what? include zero rows?
2. **Identify tables and the grain** of the result (one row per what?).
3. **Write it step by step with CTEs**: join → filter → aggregate → rank → final filter.
4. **Check edge cases**: empty result, duplicates, NULL keys, ties.
5. **Talk about performance**: which indexes would help.

## Patterns summary
- "for each X, the top/first/latest Y" → `ROW_NUMBER/DENSE_RANK OVER (PARTITION BY X ORDER BY ...)`.
- "X that never/doesn't have Y" → `LEFT JOIN ... IS NULL` or `NOT EXISTS`.
- "compare with previous" → `LAG`.
- "consecutive" → `LAG` or `date - ROW_NUMBER()` islands.
- "both / all of" → `GROUP BY ... HAVING COUNT(DISTINCT ...) = n`.
- "percentage of total" → `x * 100.0 / SUM(x) OVER (...)`.
