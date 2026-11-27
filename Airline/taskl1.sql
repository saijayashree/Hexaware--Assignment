START TRANSACTION;

-- Lock the selected seat (using available seat 102)
SELECT seat_status
FROM Seats
WHERE seat_id = 102
FOR UPDATE;

-- Insert the booking record
INSERT INTO Bookings
(booking_id, passenger_id, flight_id, seat_id, fare, booking_date)
VALUES
(6, 1, 1, 102, 5000, CURDATE());

-- Update the seat status to BOOKED
UPDATE Seats
SET seat_status = 'BOOKED'
WHERE seat_id = 102
AND seat_status = 'AVAILABLE';

COMMIT;

-- Verify results
SELECT * FROM Bookings;
SELECT * FROM Seats;