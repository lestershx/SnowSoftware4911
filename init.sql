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
    employeeId INT NOT NULL UNIQUE,
    firstName VARCHAR(30) NOT NULL,
    lastName VARCHAR(30) NOT NULL,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(30) NOT NULL,
    labourGrade ENUM('JS', 'DS', 'P1', 'P2', 'P3', 'P4', 'P5', 'P6') NOT NULL,
    PRIMARY KEY(employeeId)
);

-- CREATE TABLE TIMESHEET
DROP TABLE IF EXISTS Timesheet;
CREATE TABLE Timesheet
(
    timesheetId INT NOT NULL UNIQUE AUTO_INCREMENT,
    employeeId INT NOT NULL,
    createdDate DATE NOT NULL,
    modifiedDate DATE,
    endDate DATE NOT NULL,
    approvalStatus ENUM('pending', 'approved', 'denied') NOT NULL,
    overtime FLOAT,
    flextime FLOAT,
    totalHours FLOAT,
    PRIMARY KEY(timesheetId)
);

-- CREATE TABLE TIMESHEETROW
DROP TABLE IF EXISTS TimesheetRow;
CREATE TABLE TimesheetRow
(
    timesheetRowId INT NOT NULL UNIQUE AUTO_INCREMENT,
    timesheetId INT NOT NULL,
    projectId INT NOT NULL,
    workPackageId INT NOT NULL,
    monHours FLOAT,
    tueHours FLOAT,
    wedHours FLOAT,
    thuHours FLOAT,
    friHours FLOAT,
    satHours FLOAT,
    sunHours FLOAT,
    notes VARCHAR(50),
    PRIMARY KEY (timesheetRowId)
);

-- CREATE TABLE ROLE
DROP TABLE IF EXISTS Role;
CREATE TABLE Role
(
    employeeId INT NOT NULL,
    role ENUM('Employee_Manager', 'Project_Manager', 'System_Admin', 'Human_Resource', 'Responsible_Engineer'),
    PRIMARY KEY (employeeId)
);

-- CREATE TABLE LABOURGRADERATE
DROP TABLE IF EXISTS LabourGradeRate;
CREATE TABLE LabourGradeRate
(
    labourGrade ENUM('JS', 'DS', 'P1', 'P2', 'P3', 'P4', 'P5', 'P6') NOT NULL,
    rate INT NOT NULL,
    PRIMARY KEY (labourGrade)
);

-- CREATE JOINT TABLE PROJECTEMPLOYEE
DROP TABLE IF EXISTS ProjectEmployee;
CREATE TABLE ProjectEmployee
(
    projectId INT NOT NULL,
    employeeId INT NOT NULL,
    PRIMARY KEY (projectId, employeeId)
);

-- Adding foreign keys
ALTER TABLE Employee
    ADD CONSTRAINT fk_employee_labourGradeRate
        FOREIGN KEY (labourGrade) REFERENCES LabourGradeRate(labourGrade);

ALTER TABLE Timesheet
    ADD CONSTRAINT fk_timesheet_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);

ALTER TABLE TimesheetRow
    ADD CONSTRAINT fk_timesheetRow_timesheet
        FOREIGN KEY (timesheetId) REFERENCES Timesheet(timesheetId);

ALTER TABLE Role
    ADD CONSTRAINT fk_role_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);

ALTER TABLE ProjectEmployee
    ADD CONSTRAINT fk_projectEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);

ALTER TABLE ProjectEmployee
    ADD CONSTRAINT fk_projectEmployee_project
        FOREIGN KEY (projectId) REFERENCES Project(projectId);

-- Populating employee data
INSERT INTO Employee VALUES(1, 'Betty', 'Nguyen', 'uwu', 'password', 'JS');
INSERT INTO Employee VALUES(2, 'Jake', 'Walker', 'jake', 'password', 'DS');
INSERT INTO Employee VALUES(3, 'Zackery', 'Aneurin', 'zackery', 'password', 'P1');
INSERT INTO Employee VALUES(4, 'Cara', 'Walls', 'cara', 'password', 'P2');
INSERT INTO Employee VALUES(5, 'Ayla', 'Moyer', 'ayla', 'password', 'P3');
INSERT INTO Employee VALUES(6, 'Owen', 'Thomas', 'owen', 'password', 'P4');
INSERT INTO Employee VALUES(7, 'Lillian', 'Ray', 'lillian', 'password', 'P5');
INSERT INTO Employee VALUES(8, 'Richie', 'Houston', 'richie', 'password', 'P6');
INSERT INTO Employee VALUES(9, 'test', 'test', 'test', 'password', 'P6');

---- Populating Timesheet data
-- waiting for project table
--INSERT INTO Timesheet VALUES();


---- Populating TimesheetRow data
-- waiting for project table
--INSERT INTO TimesheetRow VALUES();

---- Populating Role data
INSERT INTO Role VALUES(5, 'Human_Resource');
INSERT INTO Role VALUES(6, 'Responsible_Engineer');
INSERT INTO Role VALUES(7, 'System_Admin');
INSERT INTO Role VALUES(8, 'Project_Manager');
INSERT INTO Role VALUES(9, 'Employee_Manager');

---- Populating labourGradeRate data
INSERT INTO LabourGradeRate VALUES (80, 97, 115, 147, 179, 266, 266);

---- Populating ProjectEmployee data
--TBD (waiting for the project table)