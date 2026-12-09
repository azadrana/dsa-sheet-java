-- Sample database used by every lesson.
-- Standard SQL that runs on SQLite, PostgreSQL and MySQL (with tiny changes noted in README).

CREATE TABLE departments (
    id        INTEGER PRIMARY KEY,
    name      VARCHAR(50) NOT NULL UNIQUE,
    location  VARCHAR(50) NOT NULL
);

CREATE TABLE employees (
    id          INTEGER PRIMARY KEY,
    name        VARCHAR(50)   NOT NULL,
    email       VARCHAR(100)  UNIQUE,                       -- can be NULL
    dept_id     INTEGER       REFERENCES departments(id),   -- NULL = not assigned yet
    manager_id  INTEGER       REFERENCES employees(id),     -- self reference, NULL = top boss
    salary      DECIMAL(10,2) NOT NULL CHECK (salary > 0),
    hire_date   DATE          NOT NULL
);

CREATE TABLE customers (
    id           INTEGER PRIMARY KEY,
    name         VARCHAR(50) NOT NULL,
    city         VARCHAR(50) NOT NULL,
    signup_date  DATE        NOT NULL
);

CREATE TABLE products (
    id        INTEGER PRIMARY KEY,
    name      VARCHAR(50)   NOT NULL,
    category  VARCHAR(30)   NOT NULL,
    price     DECIMAL(10,2) NOT NULL CHECK (price >= 0)
);

CREATE TABLE orders (
    id           INTEGER PRIMARY KEY,
    customer_id  INTEGER     NOT NULL REFERENCES customers(id),
    order_date   DATE        NOT NULL,
    status       VARCHAR(20) NOT NULL CHECK (status IN ('PLACED', 'SHIPPED', 'DELIVERED', 'CANCELLED'))
);

CREATE TABLE order_items (
    order_id    INTEGER       NOT NULL REFERENCES orders(id),
    product_id  INTEGER       NOT NULL REFERENCES products(id),
    quantity    INTEGER       NOT NULL CHECK (quantity > 0),
    unit_price  DECIMAL(10,2) NOT NULL,                     -- price at the time of the order
    PRIMARY KEY (order_id, product_id)
);
