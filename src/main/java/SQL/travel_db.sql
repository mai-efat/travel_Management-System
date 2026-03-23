CREATE DATABASE  travel_system;
USE travel_system;

CREATE TABLE  Users (
  user_id INT PRIMARY KEY AUTO_INCREMENT,
  name    VARCHAR(100) NOT NULL,
  email   VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE  Flights (
  flight_id   INT PRIMARY KEY AUTO_INCREMENT,
  from_city   VARCHAR(50) NOT NULL,
  to_city     VARCHAR(50) NOT NULL,
  flight_date DATE NOT NULL,
  price       DECIMAL(8,2) NOT NULL
);

CREATE TABLE  Hotels (
  hotel_id   INT PRIMARY KEY AUTO_INCREMENT,
  city       VARCHAR(50) NOT NULL,
  hotel_name VARCHAR(100) NOT NULL
);

CREATE TABLE Rooms (
  room_id         INT PRIMARY KEY AUTO_INCREMENT,
  hotel_id        INT NOT NULL,
  room_type       VARCHAR(50) NOT NULL,
  price_per_night DECIMAL(8,2) NOT NULL,
  FOREIGN KEY (hotel_id) REFERENCES Hotels(hotel_id)
);

CREATE TABLE  Bookings (
  booking_id   INT PRIMARY KEY AUTO_INCREMENT,
  user_id      INT NOT NULL,
  flight_id    INT NULL,
  room_id      INT NULL,
  booking_date DATE NOT NULL,
  status       VARCHAR(20) NOT NULL,
  FOREIGN KEY (user_id) REFERENCES Users(user_id),
  FOREIGN KEY (flight_id) REFERENCES Flights(flight_id),
  FOREIGN KEY (room_id) REFERENCES Rooms(room_id)
);

INSERT INTO Flights (from_city, to_city, flight_date, price) VALUES
('Cairo', 'Dubai', '2026-02-10', 300.00)
ON DUPLICATE KEY UPDATE price=VALUES(price);

INSERT INTO Hotels (city, hotel_name) VALUES
('London', 'Royal London Hotel');

INSERT INTO Rooms (hotel_id, room_type, price_per_night) VALUES
(1, 'Single', 150.00),
(1, 'Suite', 300.00);
