DROP DATABASE IF EXISTS snowsoftware;
CREATE DATABASE IF NOT EXISTS snowsoftware;

CREATE USER IF NOT EXISTS 'time'@'localhost' IDENTIFIED BY 'sheet';
CREATE USER IF NOT EXISTS 'time'@'%' IDENTIFIED BY 'sheet';
GRANT ALL ON snowsoftware.* TO 'time'@'localhost';
GRANT ALL ON snowsoftware.* TO 'time'@'%';

USE snowsoftware;

-- CREATE TABLE EMPLOYEE
-- might need auto increment in id but leaving it like this for now to seed data
DROP TABLE IF EXISTS Employee;
CREATE TABLE Employee
(
    employeeId INT NOT NULL UNIQUE,
    firstName VARCHAR(30) NOT NULL,
    lastName VARCHAR(30) NOT NULL,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(30) NOT NULL,
    role ENUM('EMPLOYEE_MANAGER', 'PROJECT_MANAGER', 'SYSTEM_ADMIN', 'HUMAN_RESOURCE', 'RESPONSIBLE_ENGINEER'),
    labourGrade ENUM('P1', 'P2', 'P3', 'P4', 'P5', 'P6', 'JS', 'DS') NOT NULL,
    labourGradeId INT NOT NULL,
    sickDays INT,
    flexDays FLOAT,
    vacationDays FLOAT,
    PRIMARY KEY(employeeId)
);

-- CREATE TABLE SUPERVISOREMPLOYEE
DROP TABLE IF EXISTS SupervisorEmployee;
CREATE TABLE SupervisorEmployee
(
    supervisorId INT NOT NULL,
    employeeId INT NOT NULL,
    PRIMARY KEY (supervisorId, employeeId)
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
    approvalStatus ENUM('TENTATIVE', 'APPROVED', 'DENIED') NOT NULL,
    overtime FLOAT,
    flextime FLOAT,
    totalHours FLOAT,
    versionId INT,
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
    notes VARCHAR(100),
    PRIMARY KEY (timesheetRowId)
);

-- CREATE TABLE LABOURGRADERATE
DROP TABLE IF EXISTS LabourGradeRate;
CREATE TABLE LabourGradeRate
(
    labourGradeId INT NOT NULL,
    labourGrade ENUM('JS', 'DS', 'P1', 'P2', 'P3', 'P4', 'P5', 'P6') NOT NULL,
    rate INT NOT NULL,
    PRIMARY KEY (labourGradeId)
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
    projectId INT NOT NULL UNIQUE AUTO_INCREMENT,
    createdDate DATE,
    modifiedDate DATE,
    createdBy VARCHAR(50),
    modifiedBy VARCHAR(50),
    projectName VARCHAR(50),
    projectDescription VARCHAR(100),
    projectStatus ENUM('OPEN', 'CLOSED', 'ARCHIVED'),
    budget DECIMAL,
    projectEmployeeId INT NOT NULL,
    PRIMARY KEY(projectId)
);

-- CREATE TABLE BUDGET
DROP TABLE IF EXISTS Budget;
CREATE TABLE Budget
(
    budgetId INT NOT NULL UNIQUE AUTO_INCREMENT,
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
    budgetId INT NOT NULL,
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
    estimatedBudgetId INT,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORKPACKAGEBUDGET
DROP TABLE IF EXISTS WorkPackageBudget;
CREATE TABLE WorkPackageBudget
(
    workPackageId INT NOT NULL UNIQUE,
    budgetId INT NOT NULL,
    PRIMARY KEY(workPackageId)
);


-- Adding foreign keys
ALTER TABLE Employee
    ADD CONSTRAINT fk_employee_labourGradeRate
        FOREIGN KEY (labourGradeId) REFERENCES LabourGradeRate(labourGradeId) ON UPDATE CASCADE;

ALTER TABLE SupervisorEmployee
    ADD CONSTRAINT fk_supervisoremployee_employee1
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_supervisoremployee_employee2
        FOREIGN KEY (supervisorId) REFERENCES Employee(employeeId) ON UPDATE CASCADE;

ALTER TABLE Timesheet
    ADD CONSTRAINT fk_timesheet_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE;

ALTER TABLE TimesheetRow
    ADD CONSTRAINT fk_timesheetRow_timesheet
        FOREIGN KEY (timesheetId) REFERENCES Timesheet(timesheetId) ON UPDATE CASCADE;

ALTER TABLE ProjectEmployee
    ADD CONSTRAINT fk_projectEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_projectEmployee_project
        FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE;

ALTER TABLE WorkPackage
    ADD CONSTRAINT fk_WorkPackage_Project
        FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackage_WorkPackage
        FOREIGN KEY (parentWorkPackageId) REFERENCES WorkPackage(workpackageId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackage_Budget
        FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackage_WorkPackageEstimate
        FOREIGN KEY (estimatedBudgetId) REFERENCES WorkPackageEstimate(workPackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageEstimate
    ADD CONSTRAINT fk_WorkPackageEstimate_Budget
        FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageBudget
    ADD CONSTRAINT fk_WorkPackageBudget_Budget
        FOREIGN KEY (budgetId) REFERENCES Budget(budgetId) ON UPDATE CASCADE;


-- Populating labourGradeRate data
INSERT INTO LabourGradeRate (labourGradeId, labourGrade, rate)
VALUES
    (1, 'JS', 80),
    (2, 'DS', 97),
    (3, 'P1', 115),
    (4, 'P2', 147),
    (5, 'P3', 179),
    (6, 'P4', 210),
    (7, 'P5', 266),
    (8, 'P6', 266);

-- Populating employee data
INSERT INTO Employee (employeeId, firstName, lastName, username, password, role,
                      labourGrade, labourGradeId, sickDays, flexDays, vacationDays)
VALUES
    (1, 'Betty', 'Nguyen', 'uwu', 'password', null, 'DS', 8, 1, 3.0, 14.3),
    (2, 'Jake', 'Walker', 'jake', 'password', null, 'P1', 1, 1, 3.0, 11.0),
    (3, 'Zackery', 'Aneurin', 'zackery', 'password', null, 'P2', 1, 3, 2.0, 12.3),
    (4, 'Cara', 'Walls', 'cara', 'password', null, 'P3', 3, 4, 3.6, 13.3),
    (5, 'Ayla', 'Moyer', 'ayla', 'password', 'HUMAN_RESOURCE', 'P4', 4, 2, 3.5, 12.9),
    (6, 'Owen', 'Thomas', 'owen', 'password', 'RESPONSIBLE_ENGINEER', 'P5', 5, 3, 3.3, 13.4),
    (7, 'Lillian', 'Ray', 'lillian', 'password', 'SYSTEM_ADMIN', 'P6', 6, 5, 2.3, 13.2),
    (8, 'Richie', 'Houston', 'richie', 'password', 'EMPLOYEE_MANAGER', 'JS', 7, 2, 4.9, 10.2),
    (9, 'test', 'test', 'test', 'password','PROJECT_MANAGER', 'P1',  1, 1, 5.3, 11.1);

-- Populating supervisor data
INSERT INTO SupervisorEmployee (supervisorId, employeeId) VALUES
    (1, 9),(1, 8),(1, 7),(1, 6),(1, 5),(1, 4), (1, 3),
    (2, 9),(2, 8),(2, 7),(2, 6),(2, 5),(2, 4),
    (3, 9),(3, 8),(3, 7),(3, 6),(3, 5),
    (4, 9),(4, 8),(4, 7),(4, 6);

-- Populating Timesheet data
INSERT INTO Timesheet (timesheetId, employeeId, createdDate, modifiedDate,
                       endDate, approvalStatus, overtime, flextime, totalHours, versionId)
VALUES
   (1, 1, '2024-02-01', NULL, '2024-02-07', 'approved', 5, 2, 40, 1),
   (2, 2, '2024-02-01', NULL, '2024-02-07', 'approved', 7, 0, 40, 1),
   (3, 3, '2024-02-01', NULL, '2024-02-07', 'approved', 10, 3, 40, 1),
   (4, 4, '2024-02-01', NULL, '2024-02-07', 'TENTATIVE', 1, 4, 55, 1),
   (5, 5, '2024-02-01', NULL, '2024-02-07', 'TENTATIVE', 2, 6, 65, 1);

-- Populating TimesheetRow data
INSERT INTO TimesheetRow (timesheetRowId, timesheetId, projectId, workPackageId, monHours,
                          tueHours, wedHours, thuHours, friHours, satHours, sunHours, notes)
VALUES
    -- Timesheet for employee 1
    (1, 1, 1, 1, 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (2, 2, 2, 8, 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 2
    (3, 2, 3, 3, 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (4, 2, 4, 4, 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 3
    (5, 3, 5, 5, 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (6, 3, 6, 6, 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 4 (pending)
    (7, 4, 7, 7, 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 5 (pending)
    (8, 5, 8, 8, 8, 8, 8, 8, 8, 0, 0, 'Regular working hours');

-- Populating Project data
INSERT INTO Project (projectId, createdDate, modifiedDate, createdBy, modifiedBy,
                     projectName, projectDescription, projectStatus, budget, projectEmployeeId)
VALUES
    (1, '2021-01-01', '2021-01-12', 'Betty', 'Betty', 'Project1', 'This is database requirement', 'open', 33010230, 1),
    (2, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 'Project 2', 'React requirement', 'open', 200000000, 2),
    (3, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 'Project 3', 'JSF requirement', 'closed', 3000000, 3),
    (4, '2021-01-01', '2021-01-01', 'Richie', 'Richie', 'Project 4', 'JSF requirement', 'closed', 300000000, 3),
    (5, '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'Project5', 'This is database requirement', 'open', 20240000, 1),
    (6, '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'Project6', 'This is database requirement', 'closed', 3403000, 1),
    (7, '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'Project7', 'This is database requirement', 'open', 7000400, 1),
    (8, '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'Project8', 'This is database requirement', 'open', 20240000, 1),
    (9, '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'Project9', 'This is database requirement', 'closed', 3403000, 1),
    (10, '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'Project10', 'This is database requirement', 'open', 7000400, 1),
    (11, '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'Project11', 'This is database requirement', 'open', 20240000, 1),
    (12, '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'Project12', 'This is database requirement', 'closed', 3403000, 1),
    (13, '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'Project13', 'This is database requirement', 'open', 7000400, 1),
    (14, '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'Project14', 'This is database requirement', 'closed', 3403000, 1),
    (15, '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'Project15', 'This is database requirement', 'open', 7000400, 1);

-- Populating ProjectEmployee data
INSERT INTO ProjectEmployee (projectId, employeeId)
VALUES
    (1, 1), -- Employee 1 assigned to Project 1
    (5, 1),
    (6, 1),
    (7, 1),
    (8, 1),
    (9, 1),
    (10, 1),
    (11, 1),
    (12, 1),
    (13, 1),
    (14, 1),
    (15, 1),
    (1, 2), -- Employee 2 assigned to Project 1
    (2, 3), -- Employee 3 assigned to Project 2
    (2, 4), -- Employee 4 assigned to Project 2
    (3, 5), -- Employee 5 assigned to Project 3
    (3, 6), -- Employee 6 assigned to Project 3
    (4, 7), -- Employee 7 assigned to Project 4
    (4, 8); -- Employee 8 assigned to Project 4

-- Populating Budget data
INSERT INTO Budget (budgetId, createdDate, modifiedDate, createdBy, modifiedBy, JSPersonDays, DSPersonDays,
                    P1PersonDays, P2PersonDays, P3PersonDays, P4PersonDays, P5PersonDays, P6PersonDays)
VALUES
    (1, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 100, 100, 100, 100, 100, 100, 100, 100),
    (2, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100, 100, 100, 100),
    (3, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100, 100, 100, 100, 100, 100);

-- Populating WorkPackageEstimate data
INSERT INTO WorkPackageEstimate (workPackageId, budgetId)
VALUES
    (1, 1),
    (2, 2),
    (3, 3);

-- Populating WorkPackage data
INSERT INTO WorkPackage (workPackageId, createdDate, modifiedDate, createdBy, modifiedBy,
                         responsibleEngineerId, projectId, parentWorkPackageId,
                         budgetId, estimatedBudgetId)
VALUES
    (1, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 5, 1, NULL, 1, 1),
    (2, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 5, 1, 1, 1, 1),
    (3, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 5, 1, 2, 1, 1),
    (4, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 6, 2, NULL, 2, 2),
    (5, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 6, 2, 4, 2, 2),
    (6, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 6, 2, 5, 2, 2),
    (7, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 7, 3, NULL, 3, 3),
    (8, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 7, 3, 7, 3, 3),
    (9, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 7, 3, 8, 3, 3);

-- Populating WorkPackageBudget data
INSERT INTO WorkPackageBudget (workPackageId, budgetId)
VALUES
    (1, 1),
    (2, 1),
    (3, 1),
    (4, 2),
    (5, 2),
    (6, 2),
    (7, 3),
    (8, 3),
    (9, 3);