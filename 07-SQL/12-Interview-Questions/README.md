# 12 · SQL / DBMS Interview Questions (60)

Short answers for revision. The lesson number is in brackets.

## Basics
1. **SQL vs MySQL?** SQL is the language. MySQL is a database system that uses it. [01]
2. **DDL, DML, DQL, DCL, TCL?** Define structure, modify rows, query, permissions, transactions. [01]
3. **Logical order of a SELECT?** FROM, JOIN, WHERE, GROUP BY, HAVING, SELECT, DISTINCT, ORDER BY, LIMIT. [01]
4. **Why can't WHERE use a SELECT alias?** WHERE is evaluated before SELECT. [01]
5. **What is NULL?** Unknown/missing. Compare with IS NULL. Arithmetic with NULL gives NULL. [01]
6. **COALESCE vs IFNULL/NVL?** COALESCE is standard and takes many arguments; the others are vendor-specific with two. [01]
7. **DISTINCT vs GROUP BY?** Both can remove duplicates. GROUP BY is for aggregating per group. [03]
8. **BETWEEN inclusive?** Yes, both ends. [02]
9. **LIKE wildcards?** `%` any number of characters, `_` exactly one. [02]
10. **Why NOT IN fails with NULL?** `x <> NULL` is unknown, so no row passes. Use NOT EXISTS. [02]

## Aggregation and joins
11. **WHERE vs HAVING?** WHERE filters rows before grouping. HAVING filters groups after. [03]
12. **COUNT(*) vs COUNT(col) vs COUNT(1)?** COUNT(*) and COUNT(1) count rows. COUNT(col) skips NULLs. [03]
13. **Types of joins?** INNER, LEFT, RIGHT, FULL OUTER, CROSS, SELF. [04]
14. **LEFT JOIN with filter in WHERE?** Removes the NULL rows, so it acts like an INNER JOIN. Put the filter in ON. [04]
15. **UNION vs UNION ALL?** UNION removes duplicates (slower). UNION ALL keeps all rows. [04]
16. **JOIN vs subquery?** Often equivalent. Joins combine columns; subqueries filter/compute. Choose the readable one and check the plan. [05]
17. **Self join use case?** Hierarchies (employee-manager), comparing rows of the same table. [04]
18. **Cross join row count?** rows(A) × rows(B). [04]
19. **Join algorithms?** Nested loop, hash join, merge join. [04]
20. **Anti join vs semi join?** Anti: rows without a match (NOT EXISTS). Semi: rows with at least one match (EXISTS), no duplicates. [04]

## Subqueries, CTEs, windows
21. **Correlated subquery?** Refers to the outer query and runs per outer row. [05]
22. **EXISTS vs IN?** EXISTS stops at the first match and is NULL-safe. IN compares against a list. [05]
23. **What is a CTE?** A named temporary result defined with WITH for one query. [05]
24. **Recursive CTE uses?** Hierarchies, trees, generating number/date series. [05]
25. **View vs materialized view?** A view stores the query. A materialized view stores the data and needs refresh. [05/07]
26. **Window function vs GROUP BY?** Window functions keep every row; GROUP BY collapses rows. [06]
27. **RANK vs DENSE_RANK vs ROW_NUMBER?** Ties with gaps, ties without gaps, always unique. [06]
28. **LAG/LEAD?** Value from a previous/next row in the window. [06]
29. **Running total?** `SUM(x) OVER (ORDER BY date)`. [06]
30. **Why can't you filter a window function in WHERE?** Windows are computed after WHERE; wrap the query in a CTE. [06]

## DDL, constraints, design
31. **Primary key vs unique key?** PK: one per table, not null. UNIQUE: many allowed, usually allows NULL. [07]
32. **Foreign key?** Ensures the value exists in the parent table (referential integrity). [07]
33. **DELETE vs TRUNCATE vs DROP?** Rows with WHERE vs all rows fast vs the whole table. [07]
34. **What is UPSERT?** Insert or update on conflict (ON CONFLICT / ON DUPLICATE KEY / MERGE). [07]
35. **Surrogate vs natural key?** Artificial stable id vs business value. Prefer surrogate + unique natural key. [07]
36. **What is normalization?** Organizing tables to remove redundancy and anomalies. [09]
37. **1NF, 2NF, 3NF?** Atomic values; no partial dependency; no transitive dependency. [09]
38. **BCNF?** Every determinant is a candidate key. [09]
39. **Denormalization?** Adding redundancy for faster reads (reporting/OLAP). [09]
40. **Candidate vs super key?** A candidate key is a minimal super key. [09]
41. **How to model many-to-many?** A junction table with two foreign keys. [09]
42. **OLTP vs OLAP?** Many small transactions (normalized) vs big analytical queries (star schema, denormalized). [09]

## Indexes and performance
43. **What is an index?** A sorted structure (B+ tree) for fast lookups, at the cost of slower writes and extra space. [08]
44. **Why a B+ tree?** Balanced, shallow, sorted, linked leaves for range scans, disk-friendly. [08]
45. **Clustered vs non-clustered?** Clustered stores the rows in key order (one per table). Non-clustered is a separate structure pointing to rows. [08]
46. **Composite index and leftmost prefix?** Index (a, b) helps queries on a or a+b, not on b alone. [08]
47. **Covering index?** Contains every column a query needs, so the table isn't read. [08]
48. **When is an index not used?** Functions on the column, leading %, type conversion, low selectivity, wrong column order. [08]
49. **How do you optimize a slow query?** EXPLAIN, add indexes, select fewer columns, sargable filters, rewrite subqueries, paginate, cache. [08]
50. **Offset vs keyset pagination?** OFFSET reads and discards rows (slow deep pages). Keyset uses `WHERE id > last_id`. [08]
51. **Partitioning vs sharding?** Partitioning splits a table inside one DB. Sharding splits data across multiple servers. [08]

## Transactions
52. **ACID?** Atomicity, Consistency, Isolation, Durability. [10]
53. **Dirty, non-repeatable, phantom reads?** Uncommitted data; changed row; new rows in a range. [10]
54. **Isolation levels?** READ UNCOMMITTED, READ COMMITTED, REPEATABLE READ, SERIALIZABLE. [10]
55. **Default isolation in MySQL and PostgreSQL?** MySQL InnoDB: REPEATABLE READ. PostgreSQL: READ COMMITTED. [10]
56. **What is MVCC?** Multiple row versions, so readers see a snapshot and don't block writers. [10]
57. **Optimistic vs pessimistic locking?** Version check at write vs lock at read (FOR UPDATE). [10]
58. **What is a deadlock and how to avoid it?** Circular wait. Use the same lock order, short transactions, retries. [10]
59. **SAVEPOINT?** A marker inside a transaction you can roll back to without undoing everything. [10]
60. **How does durability work?** Changes go to the write-ahead log on disk before commit returns, and are replayed after a crash. [10]
