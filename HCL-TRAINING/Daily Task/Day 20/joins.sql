-- DAY 20: JOINS AND AGGREGATIONS
-- E-commerce Sample Database

CREATE DATABASE IF NOT EXISTS ecommerce_day20;
USE ecommerce_day20;

-- 1. Create tables

CREATE TABLE customers (
                           customer_id INT PRIMARY KEY,
                           customer_name VARCHAR(100),
                           city VARCHAR(50)
);

CREATE TABLE orders (
                        order_id INT PRIMARY KEY,
                        customer_id INT,
                        order_date DATE,
                        FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE categories (
                            category_id INT PRIMARY KEY,
                            category_name VARCHAR(100)
);

CREATE TABLE products (
                          product_id INT PRIMARY KEY,
                          product_name VARCHAR(100),
                          category_id INT,
                          supplier_id INT,
                          price DECIMAL(10,2),
                          FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE suppliers (
                           supplier_id INT PRIMARY KEY,
                           supplier_name VARCHAR(100)
);

CREATE TABLE order_items (
                             item_id INT PRIMARY KEY,
                             order_id INT,
                             product_id INT,
                             quantity INT,
                             unit_price DECIMAL(10,2),
                             FOREIGN KEY (order_id) REFERENCES orders(order_id),
                             FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE employees (
                           employee_id INT PRIMARY KEY,
                           employee_name VARCHAR(100),
                           manager_id INT
);

-- 2. Insert sample data

INSERT INTO customers VALUES
                          (1, 'Arun', 'Chennai'),
                          (2, 'Bala', 'Coimbatore'),
                          (3, 'Charan', 'Salem'),
                          (4, 'Divya', 'Erode'),
                          (5, 'Elango', 'Namakkal');

INSERT INTO orders VALUES
                       (101, 1, '2026-12-01'),
                       (102, 2, '2026-12-02'),
                       (103, 1, '2026-12-03'),
                       (104, 3, '2026-12-04');

INSERT INTO categories VALUES
                           (1, 'Electronics'),
                           (2, 'Clothing'),
                           (3, 'Books'),
                           (4, 'Furniture');

INSERT INTO suppliers VALUES
                          (1, 'ABC Suppliers'),
                          (2, 'XYZ Traders'),
                          (3, 'Global Supplies');

INSERT INTO products VALUES
                         (1, 'Laptop', 1, 1, 50000),
                         (2, 'Mobile', 1, 2, 20000),
                         (3, 'Shirt', 2, 1, 1000),
                         (4, 'Jeans', 2, 2, 1500),
                         (5, 'Novel', 3, 3, 500),
                         (6, 'Chair', 4, 3, 3000);

INSERT INTO order_items VALUES
                            (1, 101, 1, 1, 50000),
                            (2, 101, 3, 2, 1000),
                            (3, 102, 2, 1, 20000),
                            (4, 103, 5, 3, 500),
                            (5, 104, 4, 2, 1500);

INSERT INTO employees VALUES
                          (1, 'Manager A', NULL),
                          (2, 'Employee B', 1),
                          (3, 'Employee C', 1),
                          (4, 'Manager D', NULL),
                          (5, 'Employee E', 4);

-- 3. JOIN and aggregation exercises

-- Q1. Display customers who have not placed any orders.
SELECT c.customer_id, c.customer_name
FROM customers c
         LEFT JOIN orders o
                   ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Q2. Calculate revenue for each category.
SELECT c.category_name,
       SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
         JOIN products p ON c.category_id = p.category_id
         JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

-- Q3. Display categories whose average product order value is greater than 1000.
SELECT c.category_name,
       AVG(oi.unit_price) AS average_order_value
FROM categories c
         JOIN products p ON c.category_id = p.category_id
         JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
HAVING AVG(oi.unit_price) > 1000;

-- Q4. Display employee and manager pairs.
SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM employees e
         LEFT JOIN employees m
                   ON e.manager_id = m.employee_id;

-- Q5. Display all products and suppliers, including unmatched records.
SELECT p.product_name, s.supplier_name
FROM products p
         LEFT JOIN suppliers s
                   ON p.supplier_id = s.supplier_id

UNION

SELECT p.product_name, s.supplier_name
FROM products p
         RIGHT JOIN suppliers s
                    ON p.supplier_id = s.supplier_id;

-- Q6. Display customer names and their orders.
SELECT c.customer_name, o.order_id, o.order_date
FROM customers c
         INNER JOIN orders o
                    ON c.customer_id = o.customer_id;

-- Q7. Count the number of orders placed by each customer.
SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
         LEFT JOIN orders o
                   ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

-- Q8. Display products with their category names.
SELECT p.product_name, c.category_name
FROM products p
         INNER JOIN categories c
                    ON p.category_id = c.category_id;

-- Q9. Calculate the total quantity sold for each product.
SELECT p.product_name,
       SUM(oi.quantity) AS total_quantity
FROM products p
         JOIN order_items oi
              ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name;

-- Q10. Display categories having more than one product.
SELECT c.category_name,
       COUNT(p.product_id) AS total_products
FROM categories c
         LEFT JOIN products p
                   ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name
HAVING COUNT(p.product_id) > 1;