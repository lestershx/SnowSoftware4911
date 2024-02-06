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
    timesheetId INT NOT NULL UNIQUE,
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
    projectName VARCHAR(50) NOT NULL,
    projectManagerId INT NOT NULL,
    PRIMARY KEY(projectId),
    createdDate DATE NOT NULL,
    modifiedDate DATE,
    createdBy VARCHAR(50) NOT NULL,
    modifiedBy VARCHAR(50),
    projectDescription VARCHAR(100) NOT NULL,
    projectStatus ENUM('open', 'closed') NOT NULL,
    projectManager VARCHAR(50) NOT NULL,
    FOREIGN KEY (budgetId) REFERENCES ProkectBudget(projectId) ON UPDATE CASCADE,
    FOREIGN KEY (projectEmployeeId) REFERENCES ProjectEmployee(employeeId) ON UPDATE CASCADE,
    PRIMARY KEY(projectId)
);
-- CREATE TABLE PROJECTBUDGET
DROP TABLE IF EXISTS ProjectBudget;
CREATE TABLE ProjectBudget
(
    projectId INT NOT NULL UNIQUE,
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    PRIMARY KEY(budgetId)
);

-- CREATE TABLE BUDGET
DROP TABLE IF EXISTS Budget;
CREATE TABLE Budget
(
    budgetId VARCHAR(50) NOT NULL UNIQUE,
    createdDate DATE NOT NULL,
    modifiedDate DATE,
    createdBy VARCHAR(50) NOT NULL,
    modifiedBy VARCHAR(50),
    JSPersonDays FLOAT NOT NULL,
    DSPersonDays FLOAT NOT NULL,
    P1PersonDays FLOAT NOT NULL,
    P2PersonDays FLOAT NOT NULL,
    P3PersonDays FLOAT NOT NULL,
    P4PersonDays FLOAT NOT NULL,
    P5PersonDays FLOAT NOT NULL,
    P6PersonDays FLOAT NOT NULL,
    PRIMARY KEY(budgetId)
);

-- CREATE TABLE WORKPACKAGEESTIMATE
DROP TABLE IF EXISTS WorkPackageEstimate;
CREATE TABLE WorkPackageEstimate
(
    workPackageId INT NOT NULL UNIQUE,
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORKPACKAGE
DROP TABLE IF EXISTS WorkPackage;
CREATE TABLE WorkPackage
(
    workPackageId INT NOT NULL UNIQUE,
    createdDate DATE NOT NULL,
    modifiedDate DATE,
    createdBy VARCHAR(50) NOT NULL,
    modifiedBy VARCHAR(50),
    responsibleEngineerId INT NOT NULL,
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
    FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    PRIMARY KEY(workPackageId)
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


INSERT INTO Employee VALUES(1, 'Betty', 'Nguyen', 'uwu', 'password', 'JS');

