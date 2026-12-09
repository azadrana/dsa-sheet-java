-- 08 · Indexes and query plans
-- SQLite: EXPLAIN QUERY PLAN   |   PostgreSQL / MySQL: EXPLAIN (ANALYZE) SELECT ...
-- "SCAN" = read every row (full table scan). "SEARCH ... USING INDEX" = jump straight to the rows.

-- 1. No index on name yet → full table scan
EXPLAIN QUERY PLAN SELECT * FROM employees WHERE name = 'Priya';
/* Output:
QUERY PLAN
  SCAN employees
*/

-- 2. Create an index, and the plan becomes an index search
CREATE INDEX idx_employees_name ON employees(name);
/* Output:
OK
*/

EXPLAIN QUERY PLAN SELECT * FROM employees WHERE name = 'Priya';
/* Output:
QUERY PLAN
  SEARCH employees USING INDEX idx_employees_name (name=?)
*/

-- 3. PRIMARY KEY lookups always use the key
EXPLAIN QUERY PLAN SELECT * FROM employees WHERE id = 3;
/* Output:
QUERY PLAN
  SEARCH employees USING INTEGER PRIMARY KEY (rowid=?)
*/

-- 4. A function on the column hides it from the index (not sargable)
EXPLAIN QUERY PLAN SELECT * FROM employees WHERE UPPER(name) = 'PRIYA';
/* Output:
QUERY PLAN
  SCAN employees
*/

-- 5. LIKE 'abc%' can use an index in some databases; LIKE '%abc' never can
EXPLAIN QUERY PLAN SELECT * FROM employees WHERE name LIKE '%ya';
/* Output:
QUERY PLAN
  SCAN employees
*/

-- 6. Composite index: column order matters (leftmost prefix rule)
CREATE INDEX idx_orders_customer_date ON orders(customer_id, order_date);
/* Output:
OK
*/

EXPLAIN QUERY PLAN SELECT id FROM orders WHERE customer_id = 3 AND order_date >= '2024-02-02';
/* Output:
QUERY PLAN
  SEARCH orders USING COVERING INDEX idx_orders_customer_date (customer_id=? AND order_date>?)
*/

EXPLAIN QUERY PLAN SELECT id FROM orders WHERE customer_id = 3;
/* Output:
QUERY PLAN
  SEARCH orders USING COVERING INDEX idx_orders_customer_date (customer_id=?)
*/

-- order_date alone is the SECOND column, so no SEARCH is possible (only a scan of the index)
EXPLAIN QUERY PLAN SELECT id FROM orders WHERE order_date = '2024-02-02';
/* Output:
QUERY PLAN
  SCAN orders USING COVERING INDEX idx_orders_customer_date
*/

-- 7. Covering index: every needed column is in the index, so the table is not touched
EXPLAIN QUERY PLAN SELECT customer_id, order_date FROM orders WHERE customer_id = 1;
/* Output:
QUERY PLAN
  SEARCH orders USING COVERING INDEX idx_orders_customer_date (customer_id=?)
*/

-- 8. Index foreign keys: "which orders contain product 3?" scans order_items until product_id has an index
EXPLAIN QUERY PLAN SELECT order_id, quantity FROM order_items WHERE product_id = 3;
/* Output:
QUERY PLAN
  SCAN order_items
*/

CREATE INDEX idx_order_items_product ON order_items(product_id);
/* Output:
OK
*/

EXPLAIN QUERY PLAN SELECT order_id, quantity FROM order_items WHERE product_id = 3;
/* Output:
QUERY PLAN
  SEARCH order_items USING INDEX idx_order_items_product (product_id=?)
*/

-- 9. Look at the whole plan of a join
EXPLAIN QUERY PLAN
SELECT c.name, o.id FROM customers c JOIN orders o ON o.customer_id = c.id WHERE c.city = 'Delhi';
/* Output:
QUERY PLAN
  SCAN c
  SEARCH o USING COVERING INDEX idx_orders_customer_date (customer_id=?)
*/

-- 10. Unique index enforces uniqueness too
CREATE UNIQUE INDEX idx_products_name ON products(name);
/* Output:
OK
*/

INSERT INTO products (id, name, category, price) VALUES (7, 'Laptop', 'Electronics', 1);   -- expect error (duplicate)
/* Output:
ERROR: UNIQUE constraint failed: products.name
*/
