INSERT INTO departments (id, name, location) VALUES
(1, 'Engineering', 'Bangalore'),
(2, 'Sales',       'Mumbai'),
(3, 'HR',          'Delhi'),
(4, 'Marketing',   'Pune');            -- no employees (useful for LEFT JOIN)

INSERT INTO employees (id, name, email, dept_id, manager_id, salary, hire_date) VALUES
(1,  'Asha',    'asha@corp.com',    1, NULL, 150000, '2015-03-01'),   -- CEO-like top boss
(2,  'Rahul',   'rahul@corp.com',   1, 1,     90000, '2018-07-15'),
(3,  'Priya',   'priya@corp.com',   1, 2,     90000, '2019-01-10'),   -- same salary as Rahul (ties)
(4,  'Vikram',  'vikram@corp.com',  1, 2,     70000, '2021-06-01'),
(5,  'Sneha',   'sneha@corp.com',   2, 1,     95000, '2017-11-20'),
(6,  'Arjun',   'arjun@corp.com',   2, 5,     60000, '2020-02-14'),
(7,  'Kavya',   NULL,               2, 5,     98000, '2022-08-30'),   -- earns MORE than her manager Sneha
(8,  'Rohan',   'rohan@corp.com',   3, 1,     55000, '2016-05-05'),
(9,  'Meera',   'meera@corp.com',   3, 8,     45000, '2023-01-02'),
(10, 'Karan',   'karan@corp.com',   NULL, 1,  40000, '2024-04-01');   -- no department yet

INSERT INTO customers (id, name, city, signup_date) VALUES
(1, 'Amit',   'Delhi',     '2023-01-05'),
(2, 'Neha',   'Mumbai',    '2023-02-11'),
(3, 'Suresh', 'Bangalore', '2023-03-20'),
(4, 'Pooja',  'Delhi',     '2023-05-02'),
(5, 'Imran',  'Pune',      '2023-06-18'),
(6, 'Divya',  'Mumbai',    '2024-01-09');   -- never ordered

INSERT INTO products (id, name, category, price) VALUES
(1, 'Laptop',     'Electronics', 60000),
(2, 'Phone',      'Electronics', 25000),
(3, 'Headphones', 'Electronics',  3000),
(4, 'Desk',       'Furniture',   12000),
(5, 'Chair',      'Furniture',    7000),
(6, 'Notebook',   'Stationery',     50);   -- never ordered

INSERT INTO orders (id, customer_id, order_date, status) VALUES
(1,  1, '2024-01-10', 'DELIVERED'),
(2,  1, '2024-01-11', 'DELIVERED'),
(3,  2, '2024-01-15', 'DELIVERED'),
(4,  3, '2024-02-01', 'SHIPPED'),
(5,  3, '2024-02-02', 'DELIVERED'),
(6,  3, '2024-02-03', 'DELIVERED'),
(7,  4, '2024-02-20', 'CANCELLED'),
(8,  2, '2024-03-05', 'PLACED'),
(9,  5, '2024-03-07', 'DELIVERED'),
(10, 1, '2024-03-15', 'SHIPPED');

INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 1, 60000),
(1, 3, 2,  3000),
(2, 5, 4,  7000),
(3, 2, 1, 25000),
(4, 4, 1, 12000),
(4, 5, 2,  7000),
(5, 3, 1,  3000),
(6, 2, 2, 24000),          -- discounted price at that time
(7, 1, 1, 60000),
(8, 4, 2, 12000),
(9, 3, 3,  3000),
(10, 2, 1, 25000),
(10, 3, 1,  3000);
