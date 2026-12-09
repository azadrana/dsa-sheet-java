# 00 · Sample Database

Every lesson uses this small company + online shop database. It is small enough that you can check every answer by hand.

```mermaid
erDiagram
    departments ||--o{ employees : has
    employees   ||--o{ employees : manages
    customers   ||--o{ orders : places
    orders      ||--|{ order_items : contains
    products    ||--o{ order_items : "appears in"
```

| Table | Rows | Interesting data for practice |
|---|---|---|
| `departments` | 4 | Marketing has **no employees** (LEFT JOIN / anti join) |
| `employees` | 10 | `manager_id` self reference, Rahul & Priya **same salary** (ranking ties), Kavya has **NULL email** and earns more than her manager, Karan has **no department** |
| `customers` | 6 | Divya **never ordered** |
| `products` | 6 | Notebook **never ordered** |
| `orders` | 10 | statuses PLACED / SHIPPED / DELIVERED / CANCELLED, consecutive-day orders |
| `order_items` | 13 | `unit_price` = price at order time (can differ from the current price) |

Files: [`schema.sql`](schema.sql) (tables and constraints) and [`data.sql`](data.sql) (rows).

## Load it yourself
```bash
# SQLite (simplest; comes with Python)
sqlite3 shop.db < schema.sql && sqlite3 shop.db < data.sql
# PostgreSQL
psql -d shop -f schema.sql -f data.sql
# MySQL
mysql shop < schema.sql && mysql shop < data.sql
```
Or just run `python ../run_sql.py ../04-Joins/queries.sql`, which loads it in memory automatically.
