-- 07 · DDL (define structure), DML (change data) and constraints
-- Each file starts from a fresh copy of the sample database, so changes here are safe.

-- 1. CREATE TABLE with constraints
CREATE TABLE projects (
    id          INTEGER PRIMARY KEY,                         -- PRIMARY KEY = NOT NULL + UNIQUE
    name        VARCHAR(100) NOT NULL UNIQUE,
    dept_id     INTEGER NOT NULL REFERENCES departments(id), -- FOREIGN KEY
    budget      DECIMAL(12,2) DEFAULT 0 CHECK (budget >= 0),
    status      VARCHAR(20) DEFAULT 'ACTIVE'
);
/* Output:
OK
*/

-- 2. INSERT (single row, multi row, columns listed explicitly)
INSERT INTO projects (id, name, dept_id, budget) VALUES (1, 'Website Revamp', 1, 500000);
/* Output:
(1 row affected)
*/

INSERT INTO projects (id, name, dept_id) VALUES (2, 'Hiring Drive', 3), (3, 'Diwali Campaign', 2);
/* Output:
(2 rows affected)
*/

SELECT * FROM projects;
/* Output:
id | name            | dept_id | budget | status
---+-----------------+---------+--------+-------
1  | Website Revamp  | 1       | 500000 | ACTIVE
2  | Hiring Drive    | 3       | 0      | ACTIVE
3  | Diwali Campaign | 2       | 0      | ACTIVE
(3 rows)
*/

-- 3. Constraints reject bad data
INSERT INTO projects (id, name, dept_id) VALUES (4, 'Website Revamp', 1);        -- expect error (UNIQUE)
/* Output:
ERROR: UNIQUE constraint failed: projects.name
*/

INSERT INTO projects (id, name, dept_id) VALUES (5, 'Ghost Project', 99);        -- expect error (FOREIGN KEY)
/* Output:
ERROR: FOREIGN KEY constraint failed
*/

INSERT INTO projects (id, name, dept_id, budget) VALUES (6, 'Negative', 1, -10); -- expect error (CHECK)
/* Output:
ERROR: CHECK constraint failed: budget >= 0
*/

INSERT INTO projects (id, dept_id) VALUES (7, 1);                                -- expect error (NOT NULL)
/* Output:
ERROR: NOT NULL constraint failed: projects.name
*/

-- 4. UPDATE: always think about the WHERE clause first!
UPDATE employees SET salary = salary * 1.10 WHERE dept_id = 3;
/* Output:
(2 rows affected)
*/

SELECT name, salary FROM employees WHERE dept_id = 3;
/* Output:
name  | salary
------+-------
Rohan | 60500
Meera | 49500
(2 rows)
*/

-- 5. UPDATE using another table (raise for everyone in Sales)
UPDATE employees
SET salary = salary + 5000
WHERE dept_id = (SELECT id FROM departments WHERE name = 'Sales');
/* Output:
(3 rows affected)
*/

-- 6. DELETE rows
DELETE FROM projects WHERE status = 'ACTIVE' AND budget = 0;
/* Output:
(2 rows affected)
*/

SELECT id, name FROM projects;
/* Output:
id | name
---+---------------
1  | Website Revamp
(1 row)
*/

-- 7. Foreign keys protect parents: cannot delete a department that still has employees
DELETE FROM departments WHERE id = 3;   -- expect error (FOREIGN KEY)
/* Output:
ERROR: FOREIGN KEY constraint failed
*/

-- 8. UPSERT: insert, or update if the key already exists
--    (PostgreSQL / SQLite: ON CONFLICT ... DO UPDATE; MySQL: ON DUPLICATE KEY UPDATE)
INSERT INTO projects (id, name, dept_id, budget) VALUES (1, 'Website Revamp', 1, 750000)
ON CONFLICT (id) DO UPDATE SET budget = excluded.budget;
/* Output:
(1 row affected)
*/

SELECT id, name, budget FROM projects WHERE id = 1;
/* Output:
id | name           | budget
---+----------------+-------
1  | Website Revamp | 750000
(1 row)
*/

-- 9. ALTER TABLE: add a column
ALTER TABLE projects ADD COLUMN end_date DATE;
/* Output:
OK
*/

-- 10. INSERT ... SELECT: copy data from a query
CREATE TABLE high_earners (name VARCHAR(50), salary DECIMAL(10,2));
/* Output:
OK
*/

INSERT INTO high_earners (name, salary) SELECT name, salary FROM employees WHERE salary >= 95000;
/* Output:
(3 rows affected)
*/

SELECT * FROM high_earners ORDER BY salary DESC;
/* Output:
name  | salary
------+-------
Asha  | 150000
Kavya | 103000
Sneha | 100000
(3 rows)
*/

-- 11. Views: a saved query you can select from like a table
CREATE VIEW employee_directory AS
SELECT e.name, d.name AS department, COALESCE(e.email, '-') AS email
FROM employees e LEFT JOIN departments d ON d.id = e.dept_id;
/* Output:
OK
*/

SELECT * FROM employee_directory WHERE department = 'HR';
/* Output:
name  | department | email
------+------------+---------------
Rohan | HR         | rohan@corp.com
Meera | HR         | meera@corp.com
(2 rows)
*/

-- 12. DELETE vs TRUNCATE vs DROP
--     DELETE FROM t        → removes rows (can have WHERE, logged row by row, can roll back)
--     TRUNCATE TABLE t     → removes ALL rows fast, resets identity (not in SQLite)
--     DROP TABLE t         → removes the table itself
DROP TABLE high_earners;
/* Output:
OK
*/

SELECT COUNT(*) FROM high_earners;   -- expect error (table is gone)
/* Output:
ERROR: no such table: high_earners
*/
