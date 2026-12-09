# 05 · Subqueries and CTEs

Queries with real output: [`queries.sql`](queries.sql)

## Kinds of subqueries
| Kind | Returns | Example |
|---|---|---|
| Scalar | one value | `WHERE salary > (SELECT AVG(salary) FROM employees)` |
| Multi-row | a list | `WHERE id IN (SELECT customer_id FROM orders)` |
| Derived table | a table, in FROM | `FROM (SELECT dept_id, AVG(salary) ...) t` |
| Correlated | depends on the outer row, runs per row | `WHERE salary > (SELECT AVG(...) WHERE x.dept_id = e.dept_id)` |
| EXISTS | true/false | `WHERE EXISTS (SELECT 1 FROM orders o WHERE o.customer_id = c.id)` |

### IN vs EXISTS
- `EXISTS` stops at the first match and is safe with NULLs. Good for "is there any?".
- `NOT EXISTS` is the safe anti join. `NOT IN` breaks when the list contains NULL.
- Modern optimizers often turn IN/EXISTS into the same plan.

## CTE (Common Table Expression) = WITH clause
```sql
WITH dept_avg AS (
    SELECT dept_id, AVG(salary) AS avg_salary FROM employees GROUP BY dept_id
)
SELECT * FROM dept_avg WHERE avg_salary > 60000;
```
- A named temporary result **for one query**.
- Makes complex queries readable step by step (chain many CTEs, query 7).
- Can be referenced several times.
- Subquery vs CTE: same power for normal use; a CTE is easier to read and can be recursive.

## Recursive CTE
```sql
WITH RECURSIVE chain AS (
    SELECT ... FROM employees WHERE manager_id IS NULL       -- anchor (start)
    UNION ALL
    SELECT ... FROM employees e JOIN chain c ON e.manager_id = c.id   -- step
)
SELECT * FROM chain;
```
It repeats the step until it returns no new rows. Uses: **org charts, category trees, bill of materials, generating date series** (query 9 fills days with zero orders).
Always make sure it terminates (a `WHERE` limit, or data without cycles).

## CTE vs temp table vs view
| | Lifetime | Use |
|---|---|---|
| CTE | one query | readability, recursion |
| Temporary table | session | reuse a big intermediate result many times, can be indexed |
| View | permanent (definition only) | reusable query, security layer |
| Materialized view | permanent, stores data | expensive reports, refreshed periodically |

## Quick revision
- Correlated subquery runs per outer row. Often rewrite it as a JOIN or window function.
- Prefer NOT EXISTS over NOT IN.
- CTE = named subquery; RECURSIVE for hierarchies and series.
