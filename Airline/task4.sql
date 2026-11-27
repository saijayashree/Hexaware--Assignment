WITH FlightRevenue AS (

    SELECT
        f.flight_name,
        p.passenger_name,
        b.flight_id,
        b.fare

    FROM Bookings b

    JOIN Passengers p
    ON b.passenger_id = p.passenger_id

    JOIN Flights f
    ON b.flight_id = f.flight_id

)

SELECT
    flight_name,
    passenger_name,
    fare,

    SUM(fare) OVER (
        PARTITION BY flight_id
        ORDER BY fare DESC
        ROWS BETWEEN UNBOUNDED PRECEDING
        AND CURRENT ROW
    ) AS running_total

FROM FlightRevenue

ORDER BY flight_id, fare DESC;