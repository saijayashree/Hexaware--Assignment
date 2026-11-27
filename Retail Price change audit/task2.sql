DELIMITER //

CREATE TRIGGER trg_check_price
BEFORE UPDATE ON Products
FOR EACH ROW

BEGIN

    IF NEW.product_price < NEW.cost_price THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Selling price cannot be below cost price';

    END IF;

END //

DELIMITER ;

-- Test 1: Valid price (Succeeds)
UPDATE Products
SET product_price = 60000
WHERE product_id = 101;

-- Test 2: Invalid price (Rejected with Error 1644)
UPDATE Products
SET product_price = 30000
WHERE product_id = 101;