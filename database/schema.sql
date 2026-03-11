
-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS shopease_db;
USE shopease_db;

-- Step 2: Products table
CREATE TABLE IF NOT EXISTS products (
    id    INT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    price DOUBLE       NOT NULL
);

-- Step 3: Cart table 
CREATE TABLE IF NOT EXISTS cart (
    cart_id    INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT          NOT NULL,
    name       VARCHAR(100) NOT NULL,
    price      DOUBLE       NOT NULL,
    added_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Step 4: Orders table (stores checkout history)
CREATE TABLE IF NOT EXISTS orders (
    order_id   INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT          NOT NULL,
    name       VARCHAR(100) NOT NULL,
    price      DOUBLE       NOT NULL,
    ordered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Step 5: Default products 
INSERT IGNORE INTO products (id, name, price) VALUES
(1,  'Laptop',       55000),
(2,  'Smartphone',   20000),
(3,  'Headphones',    1500),
(4,  'Keyboard',       800),
(5,  'Mouse',          500),
(6,  'Monitor',      12000),
(7,  'External HDD',  4000),
(8,  'USB Drive',      600),
(9,  'Smartwatch',    7000),
(10, 'Speaker',       3000);

-- Verify
SELECT * FROM products;
SELECT * FROM cart;
SELECT * FROM orders;
