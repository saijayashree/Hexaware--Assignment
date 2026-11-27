SELECT
    f.flight_name,
    p.passenger_name,
    b.fare,

    RANK() OVER (
        PARTITION BY b.flight_id
        ORDER BY b.fare DESC
    ) AS fare_rank,

    DENSE_RANK() OVER (
        PARTITION BY b.flight_id
        ORDER BY b.fare DESC
    ) AS dense_fare_rank

FROM Bookings b

JOIN Passengers p
ON b.passenger_id = p.passenger_id

JOIN Flights f
ON b.flight_id = f.flight_id

ORDER BY b.flight_id, b.fare DESC;