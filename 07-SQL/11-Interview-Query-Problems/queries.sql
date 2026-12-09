-- 11 · Most asked SQL interview query problems (with the sample database)
-- Try each one yourself first, then compare.

-- P1. Second highest salary (distinct). Returns NULL if it does not exist.
SELECT MAX(salary) AS second_highest
FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees);
/* Output:
second_highest
--------------
98000
(1 row)
*/

-- P2. N-th highest salary (N = 4) with DENSE_RANK (handles ties)
SELECT DISTINCT salary AS fourth_highest
FROM (SELECT salary, DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk FROM employees) t
WHERE rnk = 4;
/* Output:
fourth_highest
--------------
90000
(1 row)
*/

-- P2b. Same with LIMIT / OFFSET
SELECT DISTINCT salary FROM employees ORDER BY salary DESC LIMIT 1 OFFSET 3;
/* Output:
salary
------
90000
(1 row)
*/

-- P3. Highest-paid employee(s) in each department (ties included)
SELECT d.name AS department, e.name, e.salary
FROM employees e
JOIN departments d ON d.id = e.dept_id
WHERE e.salary = (SELECT MAX(salary) FROM employees x WHERE x.dept_id = e.dept_id);
/* Output:
department  | name  | salary
------------+-------+-------
Engineering | Asha  | 150000
Sales       | Kavya | 98000
HR          | Rohan | 55000
(3 rows)
*/

-- P4. Employees who earn more than their manager
SELECT e.name AS employee, e.salary, m.name AS manager, m.salary AS manager_salary
FROM employees e
JOIN employees m ON m.id = e.manager_id
WHERE e.salary > m.salary;
/* Output:
employee | salary | manager | manager_salary
---------+--------+---------+---------------
Kavya    | 98000  | Sneha   | 95000
(1 row)
*/

-- P5. Find duplicate values (salaries shared by more than one person)
SELECT salary, COUNT(*) AS people
FROM employees
GROUP BY salary
HAVING COUNT(*) > 1;
/* Output:
salary | people
-------+-------
90000  | 2
(1 row)
*/

-- P6. Delete duplicates but keep one row (the lowest id) — shown as a SELECT of rows that WOULD be deleted
SELECT id, name, salary FROM employees
WHERE id NOT IN (SELECT MIN(id) FROM employees GROUP BY salary);
/* Output:
id | name  | salary
---+-------+-------
3  | Priya | 90000
(1 row)
*/

-- P7. Customers who never placed an order
SELECT c.name FROM customers c
LEFT JOIN orders o ON o.customer_id = c.id
WHERE o.id IS NULL;
/* Output:
name
-----
Divya
(1 row)
*/

-- P8. Departments with more than 2 employees
SELECT d.name, COUNT(*) AS headcount
FROM departments d JOIN employees e ON e.dept_id = d.id
GROUP BY d.id, d.name
HAVING COUNT(*) > 2;
/* Output:
name        | headcount
------------+----------
Engineering | 4
Sales       | 3
(2 rows)
*/

-- P9. Top 3 products by revenue (cancelled orders excluded)
SELECT p.name, SUM(oi.quantity * oi.unit_price) AS revenue
FROM order_items oi
JOIN orders o   ON o.id = oi.order_id AND o.status <> 'CANCELLED'
JOIN products p ON p.id = oi.product_id
GROUP BY p.id, p.name
ORDER BY revenue DESC
LIMIT 3;
/* Output:
name   | revenue
-------+--------
Phone  | 98000
Laptop | 60000
Chair  | 42000
(3 rows)
*/

-- P10. Top 2 salaries per department (DENSE_RANK keeps ties, so Engineering shows 3 people)
SELECT dept_id, name, salary
FROM (SELECT dept_id, name, salary,
             DENSE_RANK() OVER (PARTITION BY dept_id ORDER BY salary DESC) AS rnk
      FROM employees WHERE dept_id IS NOT NULL) t
WHERE rnk <= 2
ORDER BY dept_id, salary DESC, name;
/* Output:
dept_id | name  | salary
--------+-------+-------
1       | Asha  | 150000
1       | Priya | 90000
1       | Rahul | 90000
2       | Kavya | 98000
2       | Sneha | 95000
3       | Rohan | 55000
3       | Meera | 45000
(7 rows)
*/

-- P11. Running total of revenue by order date
SELECT o.order_date, SUM(oi.quantity * oi.unit_price) AS day_revenue,
       SUM(SUM(oi.quantity * oi.unit_price)) OVER (ORDER BY o.order_date) AS running_total
FROM orders o JOIN order_items oi ON oi.order_id = o.id
WHERE o.status <> 'CANCELLED'
GROUP BY o.order_date
ORDER BY o.order_date
LIMIT 4;
/* Output:
order_date | day_revenue | running_total
-----------+-------------+--------------
2024-01-10 | 66000       | 66000
2024-01-11 | 28000       | 94000
2024-01-15 | 25000       | 119000
2024-02-01 | 26000       | 145000
(4 rows)
*/

-- P12. Month-over-month revenue change (LAG)
WITH monthly AS (
    SELECT STRFTIME('%Y-%m', o.order_date) AS month, SUM(oi.quantity * oi.unit_price) AS revenue
    FROM orders o JOIN order_items oi ON oi.order_id = o.id
    WHERE o.status <> 'CANCELLED'
    GROUP BY month
)
SELECT month, revenue,
       revenue - LAG(revenue) OVER (ORDER BY month) AS change,
       ROUND(100.0 * (revenue - LAG(revenue) OVER (ORDER BY month)) / LAG(revenue) OVER (ORDER BY month), 1) AS pct_change
FROM monthly;
/* Output:
month   | revenue | change | pct_change
--------+---------+--------+-----------
2024-01 | 119000  | NULL   | NULL
2024-02 | 77000   | -42000 | -35.3
2024-03 | 61000   | -16000 | -20.8
(3 rows)
*/

-- P13. Customers who ordered on consecutive days (gaps-and-islands with LAG)
SELECT DISTINCT customer_id
FROM (SELECT customer_id, order_date,
             LAG(order_date) OVER (PARTITION BY customer_id ORDER BY order_date) AS prev_date
      FROM orders) t
WHERE JULIANDAY(order_date) - JULIANDAY(prev_date) = 1;
/* Output:
customer_id
-----------
1
3
(2 rows)
*/

-- P14. Longest streak of consecutive order days per customer (islands: date - row_number is constant)
WITH numbered AS (
    SELECT customer_id, order_date,
           JULIANDAY(order_date) - ROW_NUMBER() OVER (PARTITION BY customer_id ORDER BY order_date) AS grp
    FROM orders
)
SELECT customer_id, MIN(order_date) AS streak_start, MAX(order_date) AS streak_end, COUNT(*) AS days
FROM numbered
GROUP BY customer_id, grp
HAVING COUNT(*) > 1;
/* Output:
customer_id | streak_start | streak_end | days
------------+--------------+------------+-----
1           | 2024-01-10   | 2024-01-11 | 2
3           | 2024-02-01   | 2024-02-03 | 3
(2 rows)
*/

-- P15. Each customer's first order (earliest), using ROW_NUMBER
SELECT customer_id, id AS first_order_id, order_date
FROM (SELECT o.*, ROW_NUMBER() OVER (PARTITION BY customer_id ORDER BY order_date) AS rn FROM orders o) t
WHERE rn = 1;
/* Output:
customer_id | first_order_id | order_date
------------+----------------+-----------
1           | 1              | 2024-01-10
2           | 3              | 2024-01-15
3           | 4              | 2024-02-01
4           | 7              | 2024-02-20
5           | 9              | 2024-03-07
(5 rows)
*/

-- P16. Employees hired in the last 3 years relative to a reference date
SELECT name, hire_date FROM employees
WHERE hire_date >= DATE('2024-12-31', '-3 years')
ORDER BY hire_date;
/* Output:
name  | hire_date
------+-----------
Kavya | 2022-08-30
Meera | 2023-01-02
Karan | 2024-04-01
(3 rows)
*/

-- P17. Salary as percentage of department total
SELECT name, dept_id, salary,
       ROUND(100.0 * salary / SUM(salary) OVER (PARTITION BY dept_id), 1) AS pct_of_dept
FROM employees
WHERE dept_id = 2;
/* Output:
name  | dept_id | salary | pct_of_dept
------+---------+--------+------------
Sneha | 2       | 95000  | 37.5
Arjun | 2       | 60000  | 23.7
Kavya | 2       | 98000  | 38.7
(3 rows)
*/

-- P18. Customers who bought BOTH a Laptop and Headphones (relational division, small case)
SELECT o.customer_id
FROM orders o
JOIN order_items oi ON oi.order_id = o.id
JOIN products p ON p.id = oi.product_id
WHERE p.name IN ('Laptop', 'Headphones')
GROUP BY o.customer_id
HAVING COUNT(DISTINCT p.name) = 2;
/* Output:
customer_id
-----------
1
(1 row)
*/

-- P19. Pivot: number of orders per status as columns
--      (SUM(condition) works in SQLite/MySQL; PostgreSQL: COUNT(*) FILTER (WHERE status = ...) or SUM(CASE ...))
SELECT SUM(status = 'DELIVERED') AS delivered, SUM(status = 'SHIPPED') AS shipped,
       SUM(status = 'PLACED') AS placed, SUM(status = 'CANCELLED') AS cancelled
FROM orders;
/* Output:
delivered | shipped | placed | cancelled
----------+---------+--------+----------
6         | 2       | 1      | 1
(1 row)
*/

-- P20. Managers and their number of direct reports
SELECT m.name, COUNT(e.id) AS direct_reports
FROM employees m
LEFT JOIN employees e ON e.manager_id = m.id
GROUP BY m.id, m.name
HAVING COUNT(e.id) > 0
ORDER BY direct_reports DESC, m.name;
/* Output:
name  | direct_reports
------+---------------
Asha  | 4
Rahul | 2
Sneha | 2
Rohan | 1
(4 rows)
*/

-- P21. Median salary (no MEDIAN function in standard SQL)
SELECT AVG(salary) AS median
FROM (SELECT salary, ROW_NUMBER() OVER (ORDER BY salary) AS rn, COUNT(*) OVER () AS cnt FROM employees) t
WHERE rn IN ((cnt + 1) / 2, (cnt + 2) / 2);
/* Output:
median
-------
80000.0
(1 row)
*/

-- P22. Average order value per city (all orders)
SELECT c.city, ROUND(AVG(t.total), 2) AS avg_order_value, COUNT(*) AS orders
FROM (SELECT order_id, SUM(quantity * unit_price) AS total FROM order_items GROUP BY order_id) t
JOIN orders o    ON o.id = t.order_id
JOIN customers c ON c.id = o.customer_id
GROUP BY c.city
ORDER BY avg_order_value DESC;
/* Output:
city      | avg_order_value | orders
----------+-----------------+-------
Delhi     | 45500.0         | 4
Bangalore | 25666.67        | 3
Mumbai    | 24500.0         | 2
Pune      | 9000.0          | 1
(4 rows)
*/

-- P23. Products whose price is above their category average
SELECT name, category, price
FROM (SELECT p.*, AVG(price) OVER (PARTITION BY category) AS cat_avg FROM products p) t
WHERE price > cat_avg;
/* Output:
name   | category    | price
-------+-------------+------
Laptop | Electronics | 60000
Desk   | Furniture   | 12000
(2 rows)
*/

-- P24. Swap a column's values in one UPDATE (DELIVERED ↔ SHIPPED), shown as SELECT
SELECT id, status,
       CASE status WHEN 'DELIVERED' THEN 'SHIPPED' WHEN 'SHIPPED' THEN 'DELIVERED' ELSE status END AS swapped
FROM orders WHERE customer_id = 1;
/* Output:
id | status    | swapped
---+-----------+----------
1  | DELIVERED | SHIPPED
2  | DELIVERED | SHIPPED
10 | SHIPPED   | DELIVERED
(3 rows)
*/

-- P25. Repeat customers: ordered in more than one distinct month
SELECT customer_id, COUNT(DISTINCT STRFTIME('%Y-%m', order_date)) AS active_months
FROM orders
GROUP BY customer_id
HAVING active_months > 1;
/* Output:
customer_id | active_months
------------+--------------
1           | 2
2           | 2
(2 rows)
*/
