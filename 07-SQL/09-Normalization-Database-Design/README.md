# 09 · Normalization and Database Design

## Why normalize?
To remove **redundancy** and the problems it causes, called **anomalies**.

Bad table (everything in one place):

| order_id | customer | customer_city | product | price |
|---|---|---|---|---|
| 1 | Amit | Delhi | Laptop | 60000 |
| 2 | Amit | Delhi | Chair | 7000 |
| 3 | Neha | Mumbai | Laptop | 60000 |

| Anomaly | Problem in the table above |
|---|---|
| **Update** | Amit moves to Pune → must update many rows; miss one = inconsistent data |
| **Insert** | Can't add a new product until someone orders it |
| **Delete** | Delete order 3 → we lose that Neha exists at all |

## Normal forms (simple rules)
### 1NF: atomic values, no repeating groups
❌ `phones = '98..., 99...'` → ✅ one value per cell (separate `phones` table).

### 2NF: 1NF + no partial dependency
Every non-key column depends on the **whole** primary key (matters for composite keys).
❌ `order_items(order_id, product_id, quantity, product_name)`: `product_name` depends only on `product_id` → move it to `products`.

### 3NF: 2NF + no transitive dependency
Non-key columns depend **only on the key**, not on other non-key columns.
❌ `employees(id, dept_id, dept_name)`: `dept_name` depends on `dept_id` → move it to `departments`.

> Memory trick: "The key, the whole key, and nothing but the key."

### BCNF: every determinant is a candidate key
A stricter 3NF. Fixes rare cases where a non-key column determines part of a key.
Example: `(student, subject) → teacher`, but `teacher → subject`. Split into `(teacher, subject)` and `(student, teacher)`.

### 4NF / 5NF
Remove multi-valued and join dependencies. Rarely needed in interviews; just know they exist.

Our [sample database](../00-Sample-Database/schema.sql) is in 3NF: customers, products, orders and order_items are separate tables.

## Denormalization
Deliberately adding redundancy for **read speed**: storing `order_total` on `orders`, or `author_name` on a search table.
- ✅ Fewer joins, faster reads (reporting, analytics, NoSQL, caches).
- ❌ Must keep copies in sync (triggers, events, batch jobs).

**OLTP** apps (banking, orders): normalize. **OLAP** (data warehouse): denormalize (star schema: fact table + dimension tables).

## Keys vocabulary
| Key | Meaning |
|---|---|
| Super key | any set of columns that uniquely identifies a row |
| Candidate key | minimal super key (no extra columns) |
| Primary key | the chosen candidate key |
| Alternate key | the other candidate keys (put UNIQUE on them) |
| Foreign key | references a key in another table |
| Composite key | key made of 2+ columns (`order_items(order_id, product_id)`) |
| Surrogate key | artificial id with no business meaning |

## Relationship design
| Relationship | How to model |
|---|---|
| One-to-one | FK with UNIQUE in one table (or share the PK) |
| One-to-many | FK in the "many" table (`employees.dept_id`) |
| Many-to-many | Junction table with two FKs (`order_items`) |
| Hierarchy | Self FK (`employees.manager_id`) + recursive CTE |

## Design steps (interview: "design the schema for X")
1. List the **entities** (nouns): User, Product, Order.
2. List the **attributes** and pick primary keys.
3. Find the **relationships** and cardinalities (1-1, 1-N, N-N).
4. Normalize to 3NF.
5. Add constraints (NOT NULL, UNIQUE, CHECK, FK).
6. Add indexes for the main queries.
7. Denormalize only where measured reads demand it.

## Quick revision
- 1NF atomic, 2NF whole key, 3NF nothing but the key, BCNF every determinant is a key.
- Normalization removes update/insert/delete anomalies.
- Denormalize for read-heavy reporting, and keep copies in sync.
