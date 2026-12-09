-- 04 · Joins: INNER, LEFT, RIGHT, FULL, SELF, CROSS, anti / semi join

-- 1. INNER JOIN: only rows that match on both sides (Karan has no dept → missing)
SELECT e.name, d.name AS department
FROM employees e
INNER JOIN departments d ON d.id = e.dept_id
ORDER BY e.id;
/* Output:
name   | department
-------+------------
Asha   | Engineering
Rahul  | Engineering
Priya  | Engineering
Vikram | Engineering
Sneha  | Sales
Arjun  | Sales
Kavya  | Sales
Rohan  | HR
Meera  | HR
(9 rows)
*/

-- 2. LEFT JOIN: all rows from the left table, NULLs where no match
SELECT d.name AS department, e.name AS employee
FROM departments d
LEFT JOIN employees e ON e.dept_id = d.id
WHERE d.id IN (3, 4);
/* Output:
department | employee
-----------+---------
HR         | Rohan
HR         | Meera
Marketing  | NULL
(3 rows)
*/

-- 3. Anti join: departments with NO employees (LEFT JOIN + IS NULL)
SELECT d.name
FROM departments d
LEFT JOIN employees e ON e.dept_id = d.id
WHERE e.id IS NULL;
/* Output:
name
---------
Marketing
(1 row)
*/

-- 4. RIGHT JOIN = LEFT JOIN with the tables swapped (supported by PostgreSQL, MySQL, SQL Server, SQLite 3.39+)
SELECT e.name, d.name AS department
FROM departments d
RIGHT JOIN employees e ON e.dept_id = d.id
WHERE d.id IS NULL;
/* Output:
name  | department
------+-----------
Karan | NULL
(1 row)
*/

-- 5. FULL OUTER JOIN: everything from both sides (MySQL: LEFT JOIN UNION RIGHT JOIN)
SELECT e.name AS employee, d.name AS department
FROM employees e
FULL OUTER JOIN departments d ON d.id = e.dept_id
WHERE e.id IS NULL OR d.id IS NULL;
/* Output:
employee | department
---------+-----------
Karan    | NULL
NULL     | Marketing
(2 rows)
*/

-- 6. SELF JOIN: employee with their manager
SELECT e.name AS employee, m.name AS manager
FROM employees e
LEFT JOIN employees m ON m.id = e.manager_id
ORDER BY e.id;
/* Output:
employee | manager
---------+--------
Asha     | NULL
Rahul    | Asha
Priya    | Rahul
Vikram   | Rahul
Sneha    | Asha
Arjun    | Sneha
Kavya    | Sneha
Rohan    | Asha
Meera    | Rohan
Karan    | Asha
(10 rows)
*/

-- 7. Joining many tables: what did each customer buy?
SELECT c.name AS customer, o.id AS order_id, p.name AS product, oi.quantity
FROM customers c
JOIN orders o       ON o.customer_id = c.id
JOIN order_items oi ON oi.order_id = o.id
JOIN products p     ON p.id = oi.product_id
WHERE c.id = 1
ORDER BY o.id, p.name;
/* Output:
customer | order_id | product    | quantity
---------+----------+------------+---------
Amit     | 1        | Headphones | 2
Amit     | 1        | Laptop     | 1
Amit     | 2        | Chair      | 4
Amit     | 10       | Headphones | 1
Amit     | 10       | Phone      | 1
(5 rows)
*/

-- 8. Join + GROUP BY: total spent per customer (cancelled orders excluded), including customers with 0
SELECT c.name, COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_spent
FROM customers c
LEFT JOIN orders o       ON o.customer_id = c.id AND o.status <> 'CANCELLED'
LEFT JOIN order_items oi ON oi.order_id = o.id
GROUP BY c.id, c.name
ORDER BY total_spent DESC;
/* Output:
name   | total_spent
-------+------------
Amit   | 122000
Suresh | 77000
Neha   | 49000
Imran  | 9000
Pooja  | 0
Divya  | 0
(6 rows)
*/

-- 9. ON vs WHERE in a LEFT JOIN: a filter in WHERE turns it into an INNER JOIN
SELECT c.name, o.id AS order_id
FROM customers c
LEFT JOIN orders o ON o.customer_id = c.id
WHERE o.status = 'PLACED';
/* Output:
name | order_id
-----+---------
Neha | 8
(1 row)
*/

SELECT c.name, o.id AS order_id
FROM customers c
LEFT JOIN orders o ON o.customer_id = c.id AND o.status = 'PLACED'
ORDER BY c.id;
/* Output:
name   | order_id
-------+---------
Amit   | NULL
Neha   | 8
Suresh | NULL
Pooja  | NULL
Imran  | NULL
Divya  | NULL
(6 rows)
*/

-- 10. CROSS JOIN: every combination (rows = left x right)
SELECT d.name AS department, p.category
FROM departments d CROSS JOIN (SELECT DISTINCT category FROM products) p
WHERE d.id <= 2
ORDER BY d.name, p.category;
/* Output:
department  | category
------------+------------
Engineering | Electronics
Engineering | Furniture
Engineering | Stationery
Sales       | Electronics
Sales       | Furniture
Sales       | Stationery
(6 rows)
*/

-- 11. UNION removes duplicates, UNION ALL keeps them
SELECT city FROM customers WHERE id <= 2
UNION
SELECT location FROM departments WHERE id <= 2;
/* Output:
city
---------
Bangalore
Delhi
Mumbai
(3 rows)
*/

SELECT city FROM customers WHERE id <= 2
UNION ALL
SELECT location FROM departments WHERE id <= 2;
/* Output:
city
---------
Delhi
Mumbai
Bangalore
Mumbai
(4 rows)
*/
