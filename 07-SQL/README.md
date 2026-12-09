# 07 · SQL (Basic → Advanced)

Learn SQL by **running real queries** on a small company + shop database.
Every lesson has a `README.md` (concepts) and a `queries.sql` where **each query is followed by its real output**.

## Study order
| # | Lesson | Topics |
|---|---|---|
| 00 | [Sample database](00-Sample-Database/) | schema, ER diagram, how to load it |
| 01 | [SQL basics](01-SQL-Basics/) | SELECT, WHERE, ORDER BY, LIMIT, DISTINCT, NULL, execution order |
| 02 | [Filtering & functions](02-Filtering-Functions/) | IN, BETWEEN, LIKE, CASE, string/date functions, NOT IN trap |
| 03 | [Aggregation](03-Aggregation-Group-By/) | COUNT/SUM/AVG, GROUP BY, HAVING, pivoting |
| 04 | [Joins](04-Joins/) | INNER/LEFT/RIGHT/FULL/SELF/CROSS, anti join, UNION |
| 05 | [Subqueries & CTEs](05-Subqueries-CTEs/) | correlated subqueries, EXISTS, WITH, recursive CTEs |
| 06 | [Window functions](06-Window-Functions/) | ROW_NUMBER/RANK/DENSE_RANK, LAG/LEAD, running totals, frames |
| 07 | [DDL, DML, constraints](07-DDL-DML-Constraints/) | CREATE/ALTER, keys, CHECK, UPSERT, views, DELETE vs TRUNCATE |
| 08 | [Indexes & optimization](08-Indexes-Query-Optimization/) | B+ tree, composite/covering indexes, EXPLAIN, checklist |
| 09 | [Normalization & design](09-Normalization-Database-Design/) | anomalies, 1NF–BCNF, keys, denormalization, schema design steps |
| 10 | [Transactions & isolation](10-Transactions-ACID-Isolation/) | ACID, read anomalies, isolation levels, MVCC, locks, deadlocks |
| 11 | [Interview query problems](11-Interview-Query-Problems/) | 25 classic problems (N-th salary, top N per group, streaks...) |
| 12 | [Interview questions](12-Interview-Questions/) | 60 short theory Q&A |

## Run the queries
Only Python 3 is needed (it includes SQLite):
```bash
cd 07-SQL
python run_sql.py 06-Window-Functions/queries.sql   # print results of one lesson
python run_sql.py                                   # check that every stored output is correct (CI runs this)
python run_sql.py --write                           # regenerate outputs after editing a query
```
You can also paste the queries into any online SQLite/PostgreSQL playground after loading
[`schema.sql`](00-Sample-Database/schema.sql) and [`data.sql`](00-Sample-Database/data.sql).
Dialect differences (MySQL, PostgreSQL) are noted in comments.

## 1-minute revision
- Order: FROM → WHERE → GROUP BY → HAVING → SELECT → ORDER BY → LIMIT.
- NULL: `IS NULL`, COALESCE; NOT IN + NULL = empty → use NOT EXISTS.
- LEFT JOIN + `IS NULL` = rows without a match. Right-table filters go in ON.
- Window functions keep rows: DENSE_RANK for N-th highest, ROW_NUMBER for top-N-per-group, LAG for previous row.
- Index = B+ tree; leftmost prefix; no functions on indexed columns; check EXPLAIN.
- 3NF: "the key, the whole key, nothing but the key".
- ACID; isolation RC/RR/SERIALIZABLE; Postgres default RC, MySQL RR.
