CREATE DATABASE train_db;
USE train_db;

Create TABLE tickets (
ticket_id INT AUTO_INCREMENT PRIMARY KEY,
passenger_name VARCHAR(100) NOT NULL,
destination VARCHAR(100) NOT NULL,
ticket_class VARCHAR(50) NOT NULL,
base_price DOUBLE NOT NULL
);

SELECT * FROM tickets;

