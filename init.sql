DROP DATABASE IF EXISTS snowsoftware_db;
CREATE DATABASE IF NOT EXISTS snowsoftware_db;

CREATE USER IF NOT EXISTS 'time'@'localhost' IDENTIFIED BY 'sheet';
CREATE USER IF NOT EXISTS 'time'@'%' IDENTIFIED BY 'sheet';
GRANT ALL ON snowsoftware_db.* TO 'time'@'localhost';
GRANT ALL ON snowsoftware_db.* TO 'time'@'%';

USE snowsoftware_db;

-- CREATE TABLE EMPLOYEE
DROP TABLE IF EXISTS Employee;
CREATE TABLE Employee
(
    employeeId int NOT NULL UNIQUE,
    firstName VARCHAR(30) NOT NULL,
    lastName VARCHAR(30) NOT NULL,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(30) NOT NULL,
    PRIMARY KEY(employeeId)
);

INSERT INTO Employee VALUES(1, 'Betty', 'Nguyen', 'uwu', 'password');
