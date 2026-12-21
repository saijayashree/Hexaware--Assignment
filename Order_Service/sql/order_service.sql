CREATE DATABASE IF NOT EXISTS order_service;
USE order_service;

DROP VIEW IF EXISTS vw_order_summary;
DROP PROCEDURE IF EXISTS sp_place_order;

DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_orders_product
        FOREIGN KEY (product_id) REFERENCES products(product_id)
);

INSERT INTO products (product_id, product_name, stock) VALUES
(1, 'Keyboard', 100),
(2, 'Mouse', 100),
(3, 'Monitor', 100);

DELIMITER //

CREATE PROCEDURE sp_place_order(
    IN p_product_id INT,
    IN p_quantity INT,
    OUT p_order_id INT,
    OUT p_status VARCHAR(50)
)
BEGIN
    DECLARE available_stock INT DEFAULT 0;

    SET p_order_id = NULL;
    SET p_status = 'FAILED';

    START TRANSACTION;

    SELECT stock INTO available_stock
    FROM products
    WHERE product_id = p_product_id
    FOR UPDATE;

    IF available_stock IS NULL THEN
        SET p_status = 'PRODUCT_NOT_FOUND';
        ROLLBACK;
    ELSEIF p_quantity <= 0 THEN
        SET p_status = 'INVALID_QUANTITY';
        ROLLBACK;
    ELSEIF available_stock < p_quantity THEN
        SET p_status = 'INSUFFICIENT_STOCK';
        ROLLBACK;
    ELSE
        INSERT INTO orders (product_id, quantity, status)
        VALUES (p_product_id, p_quantity, 'PLACED');

        SET p_order_id = LAST_INSERT_ID();

        UPDATE products
        SET stock = stock - p_quantity
        WHERE product_id = p_product_id;

        SET p_status = 'SUCCESS';
        COMMIT;
    END IF;
END//

DELIMITER ;

CREATE VIEW vw_order_summary AS
SELECT
    o.order_id,
    p.product_name,
    o.quantity,
    o.status,
    o.created_at
FROM orders o
JOIN products p ON p.product_id = o.product_id;
