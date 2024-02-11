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

-- CREATE TABLE PROJECT
DROP TABLE IF EXISTS Project;
CREATE TABLE Project
(
    projectId INT NOT NULL UNIQUE,
    createdDate DATE,
    modifiedDate DATE,
    createdBy VARCHAR(50),
    modifiedBy VARCHAR(50),
    projectName VARCHAR(50),
    projectDescription VARCHAR(100),
    projectStatus ENUM('open', 'closed'),
    projectManager VARCHAR(50),
    budgetId INT NOT NULL,
    projectEmployeeId INT NOT NULL,
    FOREIGN KEY (budgetId) REFERENCES ProjectBudget(budgetId) ON UPDATE CASCADE,
    FOREIGN KEY (projectEmployeeId) REFERENCES ProjectEmployee(employeeId) ON UPDATE CASCADE,
    PRIMARY KEY(projectId)
);
-- CREATE TABLE PROJECTBUDGET
DROP TABLE IF EXISTS ProjectBudget;
CREATE TABLE ProjectBudget
(
    projectId INT NOT NULL UNIQUE,
    budgetId VARCHAR(30) NOT NULL,
    FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE,
    PRIMARY KEY(projectId)
);

-- CREATE TABLE BUDGET
DROP TABLE IF EXISTS Budget;
CREATE TABLE Budget
(
    budgetId VARCHAR(30) NOT NULL UNIQUE,
    createdDate DATE,
    modifiedDate DATE,
    createdBy VARCHAR(50),
    modifiedBy VARCHAR(50),
    JSPersonDays FLOAT,
    DSPersonDays FLOAT,
    P1PersonDays FLOAT,
    P2PersonDays FLOAT,
    P3PersonDays FLOAT,
    P4PersonDays FLOAT,
    P5PersonDays FLOAT,
    P6PersonDays FLOAT,
    PRIMARY KEY(budgetId)
);

-- CREATE TABLE WORKPACKAGEESTIMATE
DROP TABLE IF EXISTS WorkPackageEstimate;
CREATE TABLE WorkPackageEstimate
(
    workPackageId INT NOT NULL UNIQUE,
    budgetId VARCHAR(50) NOT NULL,
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORKPACKAGE
DROP TABLE IF EXISTS WorkPackage;
CREATE TABLE WorkPackage
(
    workPackageId INT NOT NULL UNIQUE,
    createdDate DATE,
    modifiedDate DATE,
    createdBy VARCHAR(50),
    modifiedBy VARCHAR(50),
    responsibleEngineerId INT,
    projectId INT,
    parentWorkPackageId INT,
    budgetId INT,
    estimateBudgetId INT ,
    FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE,
    FOREIGN KEY (parentWorkPackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE,
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    FOREIGN KEY (estimateBudgetId) REFERENCES WorkPackageEstimate(workPackageId) ON UPDATE CASCADE,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORKPACKAGEBUDGET
DROP TABLE IF EXISTS WorkPackageBudget;
CREATE TABLE WorkPackageBudget
(
    workPackageId INT NOT NULL UNIQUE,
    budgetId INT NOT NULL,
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    PRIMARY KEY(workPackageId)
);


-- -- Adding foreign keys
-- ALTER TABLE Employee
--     ADD CONSTRAINT fk_employee_labourGradeRate
--         FOREIGN KEY (labourGrade) REFERENCES LabourGradeRate(labourGrade);
--
-- ALTER TABLE Timesheet
--     ADD CONSTRAINT fk_timesheet_employee
--         FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);
--
-- ALTER TABLE TimesheetRow
--     ADD CONSTRAINT fk_timesheetRow_timesheet
--         FOREIGN KEY (timesheetId) REFERENCES Timesheet(timesheetId);
--
-- ALTER TABLE Role
--     ADD CONSTRAINT fk_role_employee
--         FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);
--
-- ALTER TABLE ProjectEmployee
--     ADD CONSTRAINT fk_projectEmployee_employee
--         FOREIGN KEY (employeeId) REFERENCES Employee(employeeId);
--
-- ALTER TABLE ProjectEmployee
--     ADD CONSTRAINT fk_projectEmployee_project
--         FOREIGN KEY (projectId) REFERENCES Project(projectId);
--
-- -- Populating employee data
-- INSERT INTO Employee VALUES(1, 'Betty', 'Nguyen', 'uwu', 'password', 'JS');
-- INSERT INTO Employee VALUES(2, 'Jake', 'Walker', 'jake', 'password', 'DS');
-- INSERT INTO Employee VALUES(3, 'Zackery', 'Aneurin', 'zackery', 'password', 'P1');
-- INSERT INTO Employee VALUES(4, 'Cara', 'Walls', 'cara', 'password', 'P2');
-- INSERT INTO Employee VALUES(5, 'Ayla', 'Moyer', 'ayla', 'password', 'P3');
-- INSERT INTO Employee VALUES(6, 'Owen', 'Thomas', 'owen', 'password', 'P4');
-- INSERT INTO Employee VALUES(7, 'Lillian', 'Ray', 'lillian', 'password', 'P5');
-- INSERT INTO Employee VALUES(8, 'Richie', 'Houston', 'richie', 'password', 'P6');
-- INSERT INTO Employee VALUES(9, 'test', 'test', 'test', 'password', 'P6');
--
-- ---- Populating Timesheet data
-- -- waiting for project table
-- --INSERT INTO Timesheet VALUES();
--
--
-- ---- Populating TimesheetRow data
-- -- waiting for project table
-- --INSERT INTO TimesheetRow VALUES();
--
-- ---- Populating Role data
-- INSERT INTO Role VALUES(5, 'Human_Resource');
-- INSERT INTO Role VALUES(6, 'Responsible_Engineer');
-- INSERT INTO Role VALUES(7, 'System_Admin');
-- INSERT INTO Role VALUES(8, 'Project_Manager');
-- INSERT INTO Role VALUES(9, 'Employee_Manager');
--
-- ---- Populating labourGradeRate data
-- INSERT INTO LabourGradeRate VALUES (80, 97, 115, 147, 179, 266, 266);
--
-- ---- Populating ProjectEmployee data
-- --TBD (waiting for the project table)
--
-- ---- Populating Project data
-- INSERT INTO Project VALUES(1, '2021-01-01', '2021-01-01', 'Jimmy', 'Jimmy', 'Project 1', 'This is database requirement', 'open', 'Jimmy', 1, 1);
-- INSERT INTO Project VALUES(2, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 'Project 2', 'React requirement', 'open', 'Jake', 2, 2);
-- INSERT INTO Project VALUES(3, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 'Project 3', 'JSF requirement', 'open', 'Zackery', 3, 3);
--
-- ---- Populating ProjectBudget data
-- INSERT INTO ProjectBudget VALUES(1, '10000000');
-- INSERT INTO ProjectBudget VALUES(2, '35000000');
-- INSERT INTO ProjectBudget VALUES(3, '26000000');
--
-- ---- Populating Budget data
-- INSERT INTO Budget VALUES('10000000', '2021-01-01', '2021-01-01', 'Jimmy', 'Jimmy', 100, 100, 100, 100, 100, 100, 100, 100);
-- INSERT INTO Budget VALUES('35000000', '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100, 100, 100, 100);
-- INSERT INTO Budget VALUES('26000000', '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100, 100, 100, 100, 100, 100);
--
-- ---- Populating WorkPackageEstimate data
-- INSERT INTO WorkPackageEstimate VALUES(1, '10000000');
-- INSERT INTO WorkPackageEstimate VALUES(2, '35000000');
-- INSERT INTO WorkPackageEstimate VALUES(3, '26000000');
--
-- ---- Populating WorkPackage data
-- INSERT INTO WorkPackage VALUES(1, '2021-01-01', '2021-01-01', 'Jimmy', 'Jimmy', 5, 1, 1, 1, 1);
-- INSERT INTO WorkPackage VALUES(2, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 6, 2, 2, 2, 2);
-- INSERT INTO WorkPackage VALUES(3, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 7, 3, 3, 3, 3);
--
-- ---- Populating WorkPackageBudget data
-- INSERT INTO WorkPackageBudget VALUES(1, 1);
-- INSERT INTO WorkPackageBudget VALUES(2, 2);

