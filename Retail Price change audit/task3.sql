-- Part A: Single-row update
UPDATE Products
SET product_price = 550
WHERE product_id = 102;

SELECT * FROM Products WHERE product_id = 102;
SELECT * FROM Price_Audit WHERE product_id = 102;

-- Part B: Multi-row update
UPDATE Products
SET product_price = product_price + 100
WHERE product_id IN (102, 103, 104);

SELECT * FROM Products WHERE product_id IN (102, 103, 104);
SELECT * FROM Price_Audit ORDER BY audit_id;

-- Part C: Multi-row rejection (Rejected because 100 < cost price)
UPDATE Products
SET product_price = 100
WHERE product_id IN (102, 103);