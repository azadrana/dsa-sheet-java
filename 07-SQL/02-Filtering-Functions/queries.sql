-- 02 · Filtering and Functions: IN, BETWEEN, LIKE, CASE, string / number / date functions

-- 1. IN: match any value in a list
SELECT name, city FROM customers WHERE city IN ('Delhi', 'Pune');
/* Output:
name  | city
------+------
Amit  | Delhi
Pooja | Delhi
Imran | Pune
(3 rows)
*/

-- 2. BETWEEN is inclusive on both ends
SELECT name, salary FROM employees WHERE salary BETWEEN 60000 AND 90000 ORDER BY salary;
/* Output:
name   | salary
-------+-------
Arjun  | 60000
Vikram | 70000
Rahul  | 90000
Priya  | 90000
(4 rows)
*/

-- 3. LIKE: % = any number of characters, _ = exactly one character
SELECT name FROM employees WHERE name LIKE 'R%';
/* Output:
name
-----
Rahul
Rohan
(2 rows)
*/

SELECT name FROM employees WHERE name LIKE '_a%';
/* Output:
name
-----
Rahul
Kavya
Karan
(3 rows)
*/

-- 4. NOT IN with a NULL inside returns nothing (classic trap!)
SELECT name FROM employees WHERE dept_id NOT IN (1, 2, NULL);
/* Output:
name
----
(0 rows)
*/

-- 5. CASE: if / else inside SQL
SELECT name, salary,
       CASE
           WHEN salary >= 95000 THEN 'High'
           WHEN salary >= 60000 THEN 'Medium'
           ELSE 'Low'
       END AS band
FROM employees
ORDER BY salary DESC;
/* Output:
name   | salary | band
-------+--------+-------
Asha   | 150000 | High
Kavya  | 98000  | High
Sneha  | 95000  | High
Rahul  | 90000  | Medium
Priya  | 90000  | Medium
Vikram | 70000  | Medium
Arjun  | 60000  | Medium
Rohan  | 55000  | Low
Meera  | 45000  | Low
Karan  | 40000  | Low
(10 rows)
*/

-- 6. String functions  (|| concatenates in SQLite/PostgreSQL; MySQL uses CONCAT())
SELECT UPPER(name) AS upper_name, LENGTH(name) AS len, SUBSTR(name, 1, 3) AS first3,
       name || ' <' || COALESCE(email, '-') || '>' AS label
FROM employees WHERE id <= 3;
/* Output:
upper_name | len | first3 | label
-----------+-----+--------+-----------------------
ASHA       | 4   | Ash    | Asha <asha@corp.com>
RAHUL      | 5   | Rah    | Rahul <rahul@corp.com>
PRIYA      | 5   | Pri    | Priya <priya@corp.com>
(3 rows)
*/

-- 7. REPLACE, TRIM, INSTR
SELECT REPLACE('2024-01-10', '-', '/') AS replaced, TRIM('  hi  ') AS trimmed, INSTR('hello', 'l') AS first_l;
/* Output:
replaced   | trimmed | first_l
-----------+---------+--------
2024/01/10 | hi      | 3
(1 row)
*/

-- 8. Number functions (integer / integer = integer in SQLite, PostgreSQL, SQL Server; MySQL returns 3.5)
SELECT ROUND(1234.567, 1) AS r, ABS(-5) AS a, 17 % 5 AS modulo, 7 / 2 AS int_div, 7 / 2.0 AS real_div;
/* Output:
r      | a | modulo | int_div | real_div
-------+---+--------+---------+---------
1234.6 | 5 | 2      | 3       | 3.5
(1 row)
*/

-- 9. Dates. SQLite stores them as text 'YYYY-MM-DD'.
--    PostgreSQL: EXTRACT(YEAR FROM hire_date), hire_date + INTERVAL '30 days'
--    MySQL: YEAR(hire_date), DATE_ADD(hire_date, INTERVAL 30 DAY), DATEDIFF(a, b)
SELECT name, hire_date,
       STRFTIME('%Y', hire_date)     AS hire_year,
       DATE(hire_date, '+30 days')   AS plus_30_days
FROM employees WHERE hire_date >= '2021-01-01' ORDER BY hire_date;
/* Output:
name   | hire_date  | hire_year | plus_30_days
-------+------------+-----------+-------------
Vikram | 2021-06-01 | 2021      | 2021-07-01
Kavya  | 2022-08-30 | 2022      | 2022-09-29
Meera  | 2023-01-02 | 2023      | 2023-02-01
Karan  | 2024-04-01 | 2024      | 2024-05-01
(4 rows)
*/

-- 10. Orders placed in February 2024
SELECT id, order_date FROM orders WHERE order_date >= '2024-02-01' AND order_date < '2024-03-01';
/* Output:
id | order_date
---+-----------
4  | 2024-02-01
5  | 2024-02-02
6  | 2024-02-03
7  | 2024-02-20
(4 rows)
*/
