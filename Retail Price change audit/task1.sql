DELIMITER //

CREATE TRIGGER trg_price_audit
AFTER UPDATE ON Products
FOR EACH ROW

BEGIN

    IF OLD.product_price <> NEW.product_price THEN

        INSERT INTO Price_Audit
        (product_id, old_price, new_price, changed_by, changed_at)

        VALUES
        (
            OLD.product_id,
            OLD.product_price,
            NEW.product_price,
            CURRENT_USER(),
            NOW()
        );

    END IF;

END //

DELIMITER ;

-- Test the trigger
UPDATE Products
SET product_price = 55000
WHERE product_id = 101;

-- Check the audit table
SELECT * FROM Price_Audit;