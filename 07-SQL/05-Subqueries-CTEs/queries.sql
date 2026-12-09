-- 05 · Subqueries and CTEs (WITH), including recursive CTEs

-- 1. Scalar subquery: employees earning more than the company average
SELECT name, salary
FROM employees
WHERE salary > (SELECT AVG(salary) FROM employees)
ORDER BY salary DESC;
/* Output:
name  | salary
------+-------
Asha  | 150000
Kavya | 98000
Sneha | 95000
Rahul | 90000
Priya | 90000
(5 rows)
*/

-- 2. IN subquery: customers who have ordered at least once
SELECT name FROM customers
WHERE id IN (SELECT customer_id FROM orders)
ORDER BY name;
/* Output:
name
------
Amit
Imran
Neha
Pooja
Suresh
(5 rows)
*/

-- 3. NOT EXISTS: products that were never ordered (safer than NOT IN when NULLs exist)
SELECT p.name FROM products p
WHERE NOT EXISTS (SELECT 1 FROM order_items oi WHERE oi.product_id = p.id);
/* Output:
name
--------
Notebook
(1 row)
*/

-- 4. Correlated subquery: runs once per outer row. Employees earning above THEIR department average
SELECT e.name, e.dept_id, e.salary
FROM employees e
WHERE e.salary > (SELECT AVG(x.salary) FROM employees x WHERE x.dept_id = e.dept_id)
ORDER BY e.dept_id;
/* Output:
name  | dept_id | salary
------+---------+-------
Asha  | 1       | 150000
Sneha | 2       | 95000
Kavya | 2       | 98000
Rohan | 3       | 55000
(4 rows)
*/

-- 5. Subquery in FROM (derived table)
SELECT dept_id, avg_salary
FROM (SELECT dept_id, AVG(salary) AS avg_salary FROM employees GROUP BY dept_id) t
WHERE avg_salary > 60000;
/* Output:
dept_id | avg_salary
--------+-----------
1       | 100000.0
2       | 84333.33
(2 rows)
*/

-- 6. The same with a CTE: a named, readable temporary result
WITH dept_avg AS (
    SELECT dept_id, AVG(salary) AS avg_salary
    FROM employees
    GROUP BY dept_id
)
SELECT d.name, ROUND(a.avg_salary, 2) AS avg_salary
FROM dept_avg a
JOIN departments d ON d.id = a.dept_id
ORDER BY avg_salary DESC;
/* Output:
name        | avg_salary
------------+-----------
Engineering | 100000.0
Sales       | 84333.33
HR          | 50000.0
(3 rows)
*/

-- 7. Several CTEs chained: monthly revenue and the best month
WITH order_totals AS (
    SELECT o.id, STRFTIME('%Y-%m', o.order_date) AS month, SUM(oi.quantity * oi.unit_price) AS total
    FROM orders o JOIN order_items oi ON oi.order_id = o.id
    WHERE o.status <> 'CANCELLED'
    GROUP BY o.id, month
),
monthly AS (
    SELECT month, SUM(total) AS revenue FROM order_totals GROUP BY month
)
SELECT month, revenue FROM monthly ORDER BY revenue DESC;
/* Output:
month   | revenue
--------+--------
2024-01 | 119000
2024-02 | 77000
2024-03 | 61000
(3 rows)
*/

-- 8. Recursive CTE: the full reporting chain under Asha (org chart)
WITH RECURSIVE chain AS (
    SELECT id, name, manager_id, 0 AS level
    FROM employees WHERE manager_id IS NULL          -- anchor: the top boss
    UNION ALL
    SELECT e.id, e.name, e.manager_id, c.level + 1
    FROM employees e JOIN chain c ON e.manager_id = c.id   -- recursive step
)
SELECT SUBSTR('        ', 1, level * 2) || name AS org_chart, level
FROM chain
ORDER BY level, name;
/* Output:
org_chart  | level
-----------+------
Asha       | 0
  Karan    | 1
  Rahul    | 1
  Rohan    | 1
  Sneha    | 1
    Arjun  | 2
    Kavya  | 2
    Meera  | 2
    Priya  | 2
    Vikram | 2
(10 rows)
*/

-- 9. Recursive CTE as a number generator: fill missing dates (days with no orders)
WITH RECURSIVE days AS (
    SELECT DATE('2024-02-01') AS day
    UNION ALL
    SELECT DATE(day, '+1 day') FROM days WHERE day < '2024-02-05'
)
SELECT d.day, COUNT(o.id) AS orders
FROM days d LEFT JOIN orders o ON o.order_date = d.day
GROUP BY d.day;
/* Output:
day        | orders
-----------+-------
2024-02-01 | 1
2024-02-02 | 1
2024-02-03 | 1
2024-02-04 | 0
2024-02-05 | 0
(5 rows)
*/
