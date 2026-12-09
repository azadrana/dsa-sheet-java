-- 10 · Transactions: BEGIN / COMMIT / ROLLBACK / SAVEPOINT
-- A transaction is all-or-nothing. Example: transferring a salary budget between two employees.

-- 1. ROLLBACK undoes everything since BEGIN
BEGIN;
UPDATE employees SET salary = salary - 10000 WHERE name = 'Asha';
/* Output:
(1 row affected)
*/
UPDATE employees SET salary = salary + 10000 WHERE name = 'Karan';
/* Output:
(1 row affected)
*/
SELECT name, salary FROM employees WHERE name IN ('Asha', 'Karan');
/* Output:
name  | salary
------+-------
Asha  | 140000
Karan | 50000
(2 rows)
*/
ROLLBACK;
SELECT name, salary FROM employees WHERE name IN ('Asha', 'Karan');
/* Output:
name  | salary
------+-------
Asha  | 150000
Karan | 40000
(2 rows)
*/

-- 2. COMMIT makes the changes permanent
BEGIN;
UPDATE employees SET salary = salary - 10000 WHERE name = 'Asha';
/* Output:
(1 row affected)
*/
UPDATE employees SET salary = salary + 10000 WHERE name = 'Karan';
/* Output:
(1 row affected)
*/
COMMIT;
SELECT name, salary FROM employees WHERE name IN ('Asha', 'Karan');
/* Output:
name  | salary
------+-------
Asha  | 140000
Karan | 50000
(2 rows)
*/

-- 3. SAVEPOINT: roll back only part of a transaction
BEGIN;
INSERT INTO customers (id, name, city, signup_date) VALUES (7, 'Ravi', 'Delhi', '2024-05-01');
/* Output:
(1 row affected)
*/
SAVEPOINT before_second;
INSERT INTO customers (id, name, city, signup_date) VALUES (8, 'Tina', 'Pune', '2024-05-02');
/* Output:
(1 row affected)
*/
ROLLBACK TO before_second;
COMMIT;
SELECT id, name FROM customers WHERE id >= 7;
/* Output:
id | name
---+-----
7  | Ravi
(1 row)
*/

-- 4. Atomicity with a failing statement: the app sees the error and rolls back
BEGIN;
UPDATE products SET price = price - 1000 WHERE name = 'Phone';
/* Output:
(1 row affected)
*/
UPDATE products SET price = -1 WHERE name = 'Notebook';   -- expect error (CHECK price >= 0)
/* Output:
ERROR: CHECK constraint failed: price >= 0
*/
ROLLBACK;
SELECT name, price FROM products WHERE name IN ('Phone', 'Notebook');
/* Output:
name     | price
---------+------
Phone    | 25000
Notebook | 50
(2 rows)
*/
