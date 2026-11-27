SELECT
    p.passenger_name,
    f.flight_name,
    b.fare

FROM Bookings b

JOIN Passengers p
ON b.passenger_id = p.passenger_id

JOIN Flights f
ON b.flight_id = f.flight_id

WHERE b.fare > (

    SELECT AVG(b2.fare)

    FROM Bookings b2

    WHERE b2.flight_id = b.flight_id

);