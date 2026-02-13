CREATE DATABASE bloodbank;
USE bloodbank;

CREATE TABLE donor (
    donor_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    blood_group VARCHAR(5),
    phone VARCHAR(15),
    city VARCHAR(50),
    last_donation DATE
);

CREATE TABLE admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO admin(username, password)
VALUES ('admin', 'admin123');

CREATE TABLE blood_stock (
    blood_group VARCHAR(5) PRIMARY KEY,
    quantity INT
);

INSERT INTO blood_stock VALUES
('A+',10),('A-',5),('B+',8),('B-',4),
('AB+',3),('AB-',2),('O+',14),('O-',6);
