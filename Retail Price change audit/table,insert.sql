CREATE DATABASE RetailAuditDB;

USE RetailAuditDB;

CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(50),
    cost_price DECIMAL(10,2),
    product_price DECIMAL(10,2)
);

CREATE TABLE Price_Audit (
    audit_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT,
    old_price DECIMAL(10,2),
    new_price DECIMAL(10,2),
    changed_by VARCHAR(100),
    changed_at DATETIME
);

INSERT INTO Products VALUES
(101, 'Laptop', 40000, 50000),
(102, 'Mouse', 300, 500),
(103, 'Keyboard', 700, 1000),
(104, 'Monitor', 8000, 10000),
(105, 'Printer', 5000, 6500);

SELECT * FROM Products;