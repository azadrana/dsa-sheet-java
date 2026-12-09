-- 06 · Window functions: calculations across related rows WITHOUT collapsing them
-- Syntax: function() OVER (PARTITION BY ... ORDER BY ... ROWS BETWEEN ...)

-- 1. GROUP BY collapses rows; a window keeps every row and adds the group value
SELECT name, dept_id, salary,
       AVG(salary) OVER (PARTITION BY dept_id) AS dept_avg,
       salary - AVG(salary) OVER (PARTITION BY dept_id) AS diff_from_avg
FROM employees
WHERE dept_id IS NOT NULL
ORDER BY dept_id, salary DESC;
/* Output:
name   | dept_id | salary | dept_avg | diff_from_avg
-------+---------+--------+----------+--------------
Asha   | 1       | 150000 | 100000.0 | 50000.0
Rahul  | 1       | 90000  | 100000.0 | -10000.0
Priya  | 1       | 90000  | 100000.0 | -10000.0
Vikram | 1       | 70000  | 100000.0 | -30000.0
Kavya  | 2       | 98000  | 84333.33 | 13666.67
Sneha  | 2       | 95000  | 84333.33 | 10666.67
Arjun  | 2       | 60000  | 84333.33 | -24333.33
Rohan  | 3       | 55000  | 50000.0  | 5000.0
Meera  | 3       | 45000  | 50000.0  | -5000.0
(9 rows)
*/

-- 2. ROW_NUMBER vs RANK vs DENSE_RANK (look at the 90000 tie)
SELECT name, salary,
       ROW_NUMBER() OVER (ORDER BY salary DESC, name) AS row_num,   -- tie-breaker makes it deterministic
       RANK()       OVER (ORDER BY salary DESC) AS rnk,
       DENSE_RANK() OVER (ORDER BY salary DESC) AS dense_rnk
FROM employees
ORDER BY salary DESC, name
LIMIT 6;
/* Output:
name   | salary | row_num | rnk | dense_rnk
-------+--------+---------+-----+----------
Asha   | 150000 | 1       | 1   | 1
Kavya  | 98000  | 2       | 2   | 2
Sneha  | 95000  | 3       | 3   | 3
Priya  | 90000  | 4       | 4   | 4
Rahul  | 90000  | 5       | 4   | 4
Vikram | 70000  | 6       | 6   | 5
(6 rows)
*/

-- 3. Top N per group: highest-paid employee in each department
WITH ranked AS (
    SELECT name, dept_id, salary,
           ROW_NUMBER() OVER (PARTITION BY dept_id ORDER BY salary DESC) AS rn
    FROM employees
    WHERE dept_id IS NOT NULL
)
SELECT dept_id, name, salary FROM ranked WHERE rn = 1;
/* Output:
dept_id | name  | salary
--------+-------+-------
1       | Asha  | 150000
2       | Kavya | 98000
3       | Rohan | 55000
(3 rows)
*/

-- 4. Running total and moving average of daily revenue
WITH daily AS (
    SELECT o.order_date AS day, SUM(oi.quantity * oi.unit_price) AS revenue
    FROM orders o JOIN order_items oi ON oi.order_id = o.id
    WHERE o.status <> 'CANCELLED'
    GROUP BY o.order_date
)
SELECT day, revenue,
       SUM(revenue) OVER (ORDER BY day) AS running_total,
       ROUND(AVG(revenue) OVER (ORDER BY day ROWS BETWEEN 2 PRECEDING AND CURRENT ROW), 0) AS moving_avg_3
FROM daily
ORDER BY day;
/* Output:
day        | revenue | running_total | moving_avg_3
-----------+---------+---------------+-------------
2024-01-10 | 66000   | 66000         | 66000.0
2024-01-11 | 28000   | 94000         | 47000.0
2024-01-15 | 25000   | 119000        | 39667.0
2024-02-01 | 26000   | 145000        | 26333.0
2024-02-02 | 3000    | 148000        | 18000.0
2024-02-03 | 48000   | 196000        | 25667.0
2024-03-05 | 24000   | 220000        | 25000.0
2024-03-07 | 9000    | 229000        | 27000.0
2024-03-15 | 28000   | 257000        | 20333.0
(9 rows)
*/

-- 5. LAG / LEAD: compare with the previous / next row (days since the customer's previous order)
SELECT customer_id, id AS order_id, order_date,
       LAG(order_date) OVER (PARTITION BY customer_id ORDER BY order_date) AS prev_order,
       JULIANDAY(order_date) - JULIANDAY(LAG(order_date) OVER (PARTITION BY customer_id ORDER BY order_date)) AS days_gap
FROM orders
WHERE customer_id IN (1, 3)
ORDER BY customer_id, order_date;
/* Output:
customer_id | order_id | order_date | prev_order | days_gap
------------+----------+------------+------------+---------
1           | 1        | 2024-01-10 | NULL       | NULL
1           | 2        | 2024-01-11 | 2024-01-10 | 1.0
1           | 10       | 2024-03-15 | 2024-01-11 | 64.0
3           | 4        | 2024-02-01 | NULL       | NULL
3           | 5        | 2024-02-02 | 2024-02-01 | 1.0
3           | 6        | 2024-02-03 | 2024-02-02 | 1.0
(6 rows)
*/

-- 6. FIRST_VALUE / LAST_VALUE (LAST_VALUE needs the full frame!)
SELECT name, dept_id, salary,
       FIRST_VALUE(name) OVER (PARTITION BY dept_id ORDER BY salary DESC) AS top_earner,
       LAST_VALUE(name)  OVER (PARTITION BY dept_id ORDER BY salary DESC
                               ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING) AS lowest_earner
FROM employees
WHERE dept_id IN (1, 2)
ORDER BY dept_id, salary DESC;
/* Output:
name   | dept_id | salary | top_earner | lowest_earner
-------+---------+--------+------------+--------------
Asha   | 1       | 150000 | Asha       | Vikram
Rahul  | 1       | 90000  | Asha       | Vikram
Priya  | 1       | 90000  | Asha       | Vikram
Vikram | 1       | 70000  | Asha       | Vikram
Kavya  | 2       | 98000  | Kavya      | Arjun
Sneha  | 2       | 95000  | Kavya      | Arjun
Arjun  | 2       | 60000  | Kavya      | Arjun
(7 rows)
*/

-- 7. NTILE: split into buckets (quartiles); PERCENT_RANK: relative position 0..1
SELECT name, salary,
       NTILE(4) OVER (ORDER BY salary DESC) AS quartile,
       ROUND(PERCENT_RANK() OVER (ORDER BY salary), 2) AS pct_rank
FROM employees
ORDER BY salary DESC;
/* Output:
name   | salary | quartile | pct_rank
-------+--------+----------+---------
Asha   | 150000 | 1        | 1.0
Kavya  | 98000  | 1        | 0.89
Sneha  | 95000  | 1        | 0.78
Rahul  | 90000  | 2        | 0.56
Priya  | 90000  | 2        | 0.56
Vikram | 70000  | 2        | 0.44
Arjun  | 60000  | 3        | 0.33
Rohan  | 55000  | 3        | 0.22
Meera  | 45000  | 4        | 0.11
Karan  | 40000  | 4        | 0.0
(10 rows)
*/

-- 8. Share of total: each department's percentage of the salary bill
SELECT dept_id, SUM(salary) AS dept_total,
       ROUND(100.0 * SUM(salary) / SUM(SUM(salary)) OVER (), 1) AS pct_of_company
FROM employees
GROUP BY dept_id
ORDER BY dept_total DESC;
/* Output:
dept_id | dept_total | pct_of_company
--------+------------+---------------
1       | 400000     | 50.4
2       | 253000     | 31.9
3       | 100000     | 12.6
NULL    | 40000      | 5.0
(4 rows)
*/

-- 9. Named window (WINDOW clause) to avoid repeating the definition
SELECT name, salary,
       MIN(salary) OVER w AS dept_min,
       MAX(salary) OVER w AS dept_max
FROM employees
WHERE dept_id = 2
WINDOW w AS (PARTITION BY dept_id);
/* Output:
name  | salary | dept_min | dept_max
------+--------+----------+---------
Sneha | 95000  | 60000    | 98000
Arjun | 60000  | 60000    | 98000
Kavya | 98000  | 60000    | 98000
(3 rows)
*/
