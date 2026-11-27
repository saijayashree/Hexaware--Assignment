
CREATE DATABASE AirlineDB;

USE AirlineDB;

CREATE TABLE Flights (
    flight_id INT PRIMARY KEY,
    flight_name VARCHAR(50)
);

CREATE TABLE Seats (
    seat_id INT PRIMARY KEY,
    flight_id INT,
    seat_number VARCHAR(10),
    seat_status VARCHAR(20) DEFAULT 'AVAILABLE',
    FOREIGN KEY (flight_id) REFERENCES Flights(flight_id),
    UNIQUE (flight_id, seat_number)
);

CREATE TABLE Passengers (
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(50)
);

CREATE TABLE Bookings (
    booking_id INT PRIMARY KEY,
    passenger_id INT,
    flight_id INT,
    seat_id INT,
    fare DECIMAL(10,2),
    booking_date DATE,
    FOREIGN KEY (passenger_id) REFERENCES Passengers(passenger_id),
    FOREIGN KEY (flight_id) REFERENCES Flights(flight_id),
    FOREIGN KEY (seat_id) REFERENCES Seats(seat_id),
    UNIQUE (seat_id)
);


INSERT INTO Flights VALUES
(1, 'Chennai Express'),
(2, 'Mumbai Express');

INSERT INTO Seats VALUES
(101, 1, 'A1', 'AVAILABLE'),
(102, 1, 'A2', 'AVAILABLE'),
(103, 1, 'A3', 'AVAILABLE'),
(104, 2, 'B1', 'AVAILABLE'),
(105, 2, 'B2', 'AVAILABLE');

INSERT INTO Passengers VALUES
(1, 'Arun'),
(2, 'Priya'),
(3, 'Kumar'),
(4, 'Divya'),
(5, 'Ravi');

INSERT INTO Bookings VALUES
(1, 1, 1, 101, 5000, '2026-11-20'),
(2, 2, 1, 102, 5000, '2026-11-20'),
(3, 3, 1, 103, 7000, '2026-11-21'),
(4, 4, 2, 104, 4000, '2026-11-21'),
(5, 5, 2, 105, 6000, '2026-11-22');

