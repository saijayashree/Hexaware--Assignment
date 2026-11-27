START TRANSACTION;

-- Step 1: Lock the seat row
SELECT seat_status
FROM Seats
WHERE seat_id = 103
FOR UPDATE;

-- Step 3 (Run AFTER executing Step 2 in Session 2): Update and commit
UPDATE Seats
SET seat_status = 'BOOKED'
WHERE seat_id = 103;

COMMIT;




START TRANSACTION;

-- Step 2: Attempt to lock the same seat (waits until Session 1 commits)
SELECT seat_status
FROM Seats
WHERE seat_id = 103
FOR UPDATE;

-- Step 4 (Run AFTER Session 1 commits and shows BOOKED): Cancel booking
ROLLBACK;