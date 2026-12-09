-- 03 · Aggregation: COUNT, SUM, AVG, MIN, MAX, GROUP BY, HAVING

-- 1. Aggregate over the whole table
SELECT COUNT(*) AS employees, SUM(salary) AS total, AVG(salary) AS average,
       MIN(salary) AS lowest, MAX(salary) AS highest
FROM employees;
/* Output:
employees | total  | average | lowest | highest
----------+--------+---------+--------+--------
10        | 793000 | 79300.0 | 40000  | 150000
(1 row)
*/

-- 2. COUNT(*) counts rows, COUNT(column) skips NULLs, COUNT(DISTINCT col) counts unique values
SELECT COUNT(*) AS all_rows, COUNT(email) AS with_email, COUNT(dept_id) AS with_dept,
       COUNT(DISTINCT dept_id) AS distinct_depts
FROM employees;
/* Output:
all_rows | with_email | with_dept | distinct_depts
---------+------------+-----------+---------------
10       | 9          | 9         | 3
(1 row)
*/

-- 3. GROUP BY: one result row per group
SELECT dept_id, COUNT(*) AS headcount, ROUND(AVG(salary), 2) AS avg_salary
FROM employees
GROUP BY dept_id
ORDER BY dept_id;
/* Output:
dept_id | headcount | avg_salary
--------+-----------+-----------
NULL    | 1         | 40000.0
1       | 4         | 100000.0
2       | 3         | 84333.33
3       | 2         | 50000.0
(4 rows)
*/

-- 4. HAVING filters groups (WHERE filters rows BEFORE grouping)
SELECT dept_id, COUNT(*) AS headcount
FROM employees
WHERE salary > 50000          -- 1) remove rows
GROUP BY dept_id              -- 2) make groups
HAVING COUNT(*) >= 2          -- 3) remove groups
ORDER BY headcount DESC;
/* Output:
dept_id | headcount
--------+----------
1       | 4
2       | 3
(2 rows)
*/

-- 5. Revenue per order (sum of quantity * unit_price)
SELECT order_id, SUM(quantity * unit_price) AS order_total
FROM order_items
GROUP BY order_id
ORDER BY order_total DESC, order_id
LIMIT 5;
/* Output:
order_id | order_total
---------+------------
1        | 66000
7        | 60000
6        | 48000
2        | 28000
10       | 28000
(5 rows)
*/

-- 6. Group by more than one column
SELECT customer_id, status, COUNT(*) AS orders
FROM orders
GROUP BY customer_id, status
ORDER BY customer_id, status;
/* Output:
customer_id | status    | orders
------------+-----------+-------
1           | DELIVERED | 2
1           | SHIPPED   | 1
2           | DELIVERED | 1
2           | PLACED    | 1
3           | DELIVERED | 2
3           | SHIPPED   | 1
4           | CANCELLED | 1
5           | DELIVERED | 1
(8 rows)
*/

-- 7. Conditional aggregation: pivot statuses into columns
SELECT customer_id,
       SUM(CASE WHEN status = 'DELIVERED' THEN 1 ELSE 0 END) AS delivered,
       SUM(CASE WHEN status = 'CANCELLED' THEN 1 ELSE 0 END) AS cancelled,
       COUNT(*) AS total
FROM orders
GROUP BY customer_id;
/* Output:
customer_id | delivered | cancelled | total
------------+-----------+-----------+------
1           | 2         | 0         | 3
2           | 1         | 0         | 2
3           | 2         | 0         | 3
4           | 0         | 1         | 1
5           | 1         | 0         | 1
(5 rows)
*/

-- 8. Every selected column must be grouped or aggregated
--    SQLite and MySQL (without ONLY_FULL_GROUP_BY) accept this, but which name you get is not guaranteed
--    by the SQL standard. PostgreSQL, SQL Server and modern MySQL reject it. Use a window function instead (lesson 06).
SELECT dept_id, name, MAX(salary) FROM employees GROUP BY dept_id;   -- avoid this
/* Output:
dept_id | name  | MAX(salary)
--------+-------+------------
NULL    | Karan | 40000
1       | Asha  | 150000
2       | Kavya | 98000
3       | Rohan | 55000
(4 rows)
*/
