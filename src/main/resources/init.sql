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
    employeeId          INT         NOT NULL UNIQUE,
    firstName           VARCHAR(30) NOT NULL,
    lastName            VARCHAR(30) NOT NULL,
    username            VARCHAR(30) NOT NULL UNIQUE,
    password            VARCHAR(100) NOT NULL,
    labourGradeId       INT         NOT NULL,
    flexDays            FLOAT,
    vacationDays        FLOAT,
    isHumanResource     BOOLEAN,
    isSystemAdmin       BOOLEAN,
    isArchived          BOOLEAN,
    supervisorId INT,
    encryptedPrivateKey TEXT,
    salt                TEXT,
    PRIMARY KEY (employeeId)
);

-- CREATE TABLE TIMESHEET_APPROVER_EMPLOYEE
DROP TABLE IF EXISTS TimesheetApproverEmployee;
CREATE TABLE TimesheetApproverEmployee
(
    timesheetApproverEmployeeId INT NOT NULL,
    employeeId INT NOT NULL,
    PRIMARY KEY (timesheetApproverEmployeeId, employeeId)
);

-- CREATE TABLE TIMESHEET
DROP TABLE IF EXISTS Timesheet;
CREATE TABLE Timesheet
(
    timesheetId     INT                                      NOT NULL UNIQUE AUTO_INCREMENT,
    employeeId      INT                                      NOT NULL,
    createdDate     DATE                                     NOT NULL,
    modifiedDate    DATE,
    endDate         DATE                                     NOT NULL,
    approvalStatus  ENUM ('TENTATIVE', 'APPROVED', 'DENIED') NOT NULL,
    overtime        FLOAT,
    flextime        FLOAT,
    totalHours      FLOAT,
    versionId       INT,
    electronicSignature   TEXT,
    PRIMARY KEY (timesheetId)
);

-- CREATE TABLE TIMESHEET_ROW
DROP TABLE IF EXISTS TimesheetRow;
CREATE TABLE TimesheetRow
(
    timesheetRowId INT         NOT NULL UNIQUE AUTO_INCREMENT,
    timesheetId    INT         NOT NULL,
    projectId      VARCHAR(30) NOT NULL,
    workPackageId  VARCHAR(30) NOT NULL,
    monHours       FLOAT,
    tueHours       FLOAT,
    wedHours       FLOAT,
    thuHours       FLOAT,
    friHours       FLOAT,
    satHours       FLOAT,
    sunHours       FLOAT,
    notes          VARCHAR(100),
    PRIMARY KEY (timesheetRowId)
);

-- CREATE TABLE LABOUR_GRADE_RATE
DROP TABLE IF EXISTS LabourGradeRate;
CREATE TABLE LabourGradeRate
(
    labourGradeId INT                                                   NOT NULL,
    labourGrade   ENUM ('JS', 'DS', 'P1', 'P2', 'P3', 'P4', 'P5', 'P6') NOT NULL,
    rate          INT                                                   NOT NULL,
    PRIMARY KEY (labourGradeId)
);

-- CREATE JOINT TABLE PROJECT_EMPLOYEE
DROP TABLE IF EXISTS ProjectEmployee;
CREATE TABLE ProjectEmployee
(
    projectId      VARCHAR(30) NOT NULL,
    employeeId     INT         NOT NULL,
    associatedType VARCHAR(8)  NOT NULL,
    PRIMARY KEY (projectId, employeeId)
);
-- associatedType can be ASSIGNED or CREATED

-- CREATE JOINT TABLE WORK_PACKAGE_EMPLOYEE
DROP TABLE IF EXISTS WorkPackageEmployee;
CREATE TABLE WorkPackageEmployee
(
    workPackageId  VARCHAR(30) NOT NULL,
    employeeId     INT         NOT NULL,
    associatedType VARCHAR(8)  NOT NULL,
    PRIMARY KEY (workPackageId, employeeId)
);
-- associatedType can be ASSIGNED or MANAGED

-- CREATE TABLE PROJECT
DROP TABLE IF EXISTS Project;
CREATE TABLE Project
(
    projectId          VARCHAR(30) NOT NULL UNIQUE,
    createdDate        DATE,
    modifiedDate       DATE,
    createdBy          VARCHAR(50),
    modifiedBy         VARCHAR(50),
    projectName        VARCHAR(50),
    projectDescription VARCHAR(100),
    projectStatus      ENUM ('OPEN', 'CLOSED', 'ARCHIVED'),
    budget             DECIMAL,
    PRIMARY KEY (projectId)
);

-- CREATE TABLE PersonDay
DROP TABLE IF EXISTS PersonDay;
CREATE TABLE PersonDay
(
    personDayId INT NOT NULL UNIQUE AUTO_INCREMENT,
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
    PRIMARY KEY(personDayId)
);

-- CREATE TABLE WORK_PACKAGE_ESTIMATE
DROP TABLE IF EXISTS WorkPackageEstimate;
CREATE TABLE WorkPackageEstimate
(
    workPackageId VARCHAR(30) NOT NULL,
    personDayId INT NOT NULL,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORK_PACKAGE
DROP TABLE IF EXISTS WorkPackage;
CREATE TABLE WorkPackage
(
    workPackageId VARCHAR(30) NOT NULL UNIQUE,
    workPackageDescription VARCHAR(50),
    createdDate DATE,
    modifiedDate DATE,
    createdBy VARCHAR(50),
    modifiedBy VARCHAR(50),
    projectId VARCHAR(30),
    parentWorkPackageId VARCHAR(30),
    wpStatus ENUM ('OPEN', 'CLOSED'),
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORK_PACKAGE_BUDGET
DROP TABLE IF EXISTS WorkPackageBudget;
CREATE TABLE WorkPackageBudget
(
    workPackageId VARCHAR(30) NOT NULL UNIQUE,
    personDayId INT NOT NULL,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORK_PACKAGE_INITIAL_ESTIMATE
DROP TABLE IF EXISTS WorkPackageInitialEstimate;
CREATE TABLE WorkPackageInitialEstimate
(
    workPackageId VARCHAR(30) NOT NULL UNIQUE,
    personDayId INT NOT NULL,
    PRIMARY KEY(workPackageId)
);

-- CREATE TABLE WORK_PACKAGE_ESTIMATE
DROP TABLE IF EXISTS WorkPackageEstimate;
CREATE TABLE WorkPackageEstimate
(
    workPackageId VARCHAR(30) NOT NULL,
    personDayId INT NOT NULL,
    PRIMARY KEY(workPackageId, personDayId)
);

-- CREATE TABLE PUBLIC_KEY_INFO --
DROP TABLE IF EXISTS PublicKeyInfo;
CREATE TABLE PublicKeyInfo
(
    employeeId INT NOT NULL,
    publicKey  TEXT NOT NULL,
    timestamp  TIMESTAMP NOT NULL,
    PRIMARY KEY (employeeId),
    CONSTRAINT fk_employee
        FOREIGN KEY (employeeId)
            REFERENCES Employee(employeeId)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);

-- CREATE TABLE WORK_PACKAGE_STATUS_REPORT
DROP TABLE IF EXISTS WorkPackageStatusReport;
CREATE TABLE WorkPackageStatusReport
(
    workPackageStatusReportId INT NOT NULL UNIQUE AUTO_INCREMENT,
    workPackageId VARCHAR(30) NOT NULL,
    reportStartDate DATE,
    reportEndDate DATE,
    responsibleEngineerId VARCHAR(70),
    workAccomplishedDescription VARCHAR(300),
    workPlannedDescription VARCHAR(300),
    currentProblemDescription VARCHAR(300),
    futureProblemDescription VARCHAR(300),
    PRIMARY KEY (workPackageStatusReportId)
);

-- Adding foreign keys
ALTER TABLE Employee
    ADD CONSTRAINT fk_employee_labourGradeRate
        FOREIGN KEY (labourGradeId) REFERENCES LabourGradeRate(labourGradeId) ON UPDATE CASCADE;

ALTER TABLE TimesheetApproverEmployee
    ADD CONSTRAINT fk_timesheetApproverEmployee_employee
        FOREIGN KEY (timesheetApproverEmployeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_timesheetApproverEmployee_employee_2
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE ON DELETE CASCADE;

ALTER TABLE Timesheet
    ADD CONSTRAINT fk_timesheet_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE ON DELETE CASCADE;

ALTER TABLE TimesheetRow
    ADD CONSTRAINT fk_timesheetRow_timesheet
        FOREIGN KEY (timesheetId) REFERENCES Timesheet(timesheetId) ON UPDATE CASCADE;

ALTER TABLE ProjectEmployee
    ADD CONSTRAINT fk_projectEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE ON DELETE CASCADE,
    ADD CONSTRAINT fk_projectEmployee_project
        FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageEmployee
    ADD CONSTRAINT fk_workpackageEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee(employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_workpackageEmployee_workpackage
        FOREIGN KEY (workpackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE;

-- Add constraints with ON DELETE and ON UPDATE actions
ALTER TABLE WorkPackage
    ADD CONSTRAINT fk_WorkPackage_Project
        FOREIGN KEY (projectId) REFERENCES Project(projectId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackage_WorkPackage
        FOREIGN KEY (parentWorkPackageId) REFERENCES WorkPackage(workpackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageEstimate
    ADD CONSTRAINT fk_WorkPackageEstimate_Budget
        FOREIGN KEY (personDayId) REFERENCES PersonDay(personDayId) ON UPDATE CASCADE,
ADD CONSTRAINT fk_WorkPackageEstimate_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageInitialEstimate
    ADD CONSTRAINT fk_WorkPackageInitialEstimate_PersonDay
        FOREIGN KEY (personDayId) REFERENCES PersonDay(personDayId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackageInitialEstimate_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageBudget
    ADD CONSTRAINT fk_WorkPackageBudget_PersonDay
        FOREIGN KEY (personDayId) REFERENCES PersonDay(personDayId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackageBudget_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageStatusReport
    ADD CONSTRAINT fk_WorkPackageStatusReport_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage(workPackageId) ON UPDATE CASCADE;

-- Populating labourGradeRate data
INSERT INTO LabourGradeRate (labourGradeId, labourGrade, rate)
VALUES (1, 'JS', 80),
       (2, 'DS', 97),
       (3, 'P1', 115),
       (4, 'P2', 147),
       (5, 'P3', 179),
       (6, 'P4', 210),
       (7, 'P5', 266),
       (8, 'P6', 266);

-- Populating employee data
INSERT INTO Employee (employeeId, firstName, lastName, username, password, labourGradeId,
                      flexDays, vacationDays, isHumanResource, isSystemAdmin, isArchived,
                      supervisorId, encryptedPrivateKey, salt)
VALUES
    (1, 'Betty', 'Nguyen', 'supervisor', 'password', 7, 1.5, 2.3, false, false, false,
     NULL, NULL, NULL),
    (2, 'Jake', 'Walker', 'jake', 'password', 1, 3.0, 11.0, false, false, false,
     NULL, NULL, NULL),
    (3, 'Zackery', 'Aneurin', 'zackery', 'password', 1, 2.0, 12.3, false, false, false, NULL, NULL, NULL),
    (4, 'Cara', 'Walls', 'cara', 'password', 3, 3.6, 13.3, false, false, false, NULL, NULL, NULL),
    (5, 'Ayla', 'Moyer', 'ayla', 'password', 4, 3.5, 12.9, false, false, false, NULL, NULL, NULL),
    (6, 'Owen', 'Thomas', 'owen', 'password', 5, 3.3, 13.4, false, false, false, NULL, NULL, NULL),
    (7, 'Lillian', 'Ray', 'lillian', 'password', 6, 2.3, 13.2, false, false, false, NULL, NULL, NULL),
    (8, 'Richie', 'Houston', 'richie', 'password', 7, 4.9, 10.2, false, false, false, NULL, NULL, NULL),
    (9, 'SA', 'SA', 'SA', 'password', 1, 5.3, 11.1, false, true, false, NULL, NULL, NULL),
    (10, 'HR', 'HR', 'HR', 'test', 1, 5.3, 11.1, true, false, false, NULL, NULL, NULL),
    (11, 'HR2', 'HR2', 'HR2', 'password', 1, 3.3, 4.4, true, false, false, NULL, NULL, NULL),
    (12, 'archiveTest', 'archived_employee', 'archiveTest', 'password', 1, 3.3, 4.4, false, false, true, NULL, NULL, NULL);

-- Setting all employee's supervisor to be 'HR'
UPDATE Employee
SET supervisorId = 10;

-- Setting first 4 employee's supervisor to be 'Betty'
UPDATE Employee
SET supervisorId = 1
WHERE employeeId > 1 AND employeeId < 5;

-- Populating timesheet approver data
INSERT INTO TimesheetApproverEmployee (timesheetApproverEmployeeId, employeeId)
VALUES
    (10, 1), (1, 2), (1, 3), (1, 4), (10, 5), (10, 6),
    (10, 7), (10, 8), (10, 9), (10, 10), (10, 11);

-- Populating Timesheet data
INSERT INTO Timesheet (timesheetId, employeeId, createdDate, modifiedDate,
                       endDate, approvalStatus, overtime, flextime, totalHours, versionId)
VALUES
    (1, 1, '2024-02-01', NULL, '2024-02-09', 'APPROVED', 0, 0, 40, 1),
    (2, 2, '2024-02-01', NULL, '2024-02-09', 'APPROVED', 7, 1, 48, 1),
    (3, 3, '2024-02-01', NULL, '2024-02-09', 'TENTATIVE', 10, 22, 72, 1),
    (4, 4, '2024-02-01', NULL, '2024-02-09', 'TENTATIVE', 0, 0, 0, 1),
    (5, 5, '2024-02-01', NULL, '2024-02-09', 'TENTATIVE', 0, 0, 0, 1),
    (6, 1, '2024-02-08', NULL, '2024-02-16', 'TENTATIVE', 0, 0, 0, 1),
    (7, 1, '2024-02-22', NULL, '2024-03-01', 'DENIED', 0, 0, 0, 1),

    (8, 2, '2024-03-01', NULL, '2024-03-15', 'TENTATIVE', 0, 0, 0, 1),
    (9, 2, '2024-03-01', NULL, '2024-03-22', 'TENTATIVE', 0, 0, 0, 1),
    (10, 2, '2024-03-01', NULL, '2024-03-29', 'TENTATIVE', 0, 0, 0, 1),
    (11, 2, '2024-03-01', NULL, '2024-04-05', 'TENTATIVE', 0, 0, 0, 1),

    (12, 3, '2024-03-01', NULL, '2024-03-15', 'TENTATIVE', 0, 0, 0, 1),
    (13, 3, '2024-03-01', NULL, '2024-03-22', 'TENTATIVE', 0, 0, 0, 1),
    (14, 3, '2024-03-01', NULL, '2024-03-29', 'TENTATIVE', 0, 0, 0, 1),
    (15, 3, '2024-03-01', NULL, '2024-04-05', 'TENTATIVE', 0, 0, 0, 1),

    (16, 4, '2024-03-01', NULL, '2024-03-15', 'TENTATIVE', 0, 0, 0, 1),
    (17, 4, '2024-03-01', NULL, '2024-03-22', 'TENTATIVE', 0, 0, 0, 1),
    (18, 4, '2024-03-01', NULL, '2024-03-29', 'TENTATIVE', 0, 0, 0, 1),
    (19, 4, '2024-03-01', NULL, '2024-04-05', 'TENTATIVE', 0, 0, 0, 1);


-- Populating TimesheetRow data
INSERT INTO TimesheetRow (timesheetId, projectId, workPackageId, monHours,
                          tueHours, wedHours, thuHours, friHours, satHours, sunHours, notes)
VALUES
    -- Timesheet for employee 1
    (1, '111', '111.01', 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (2, '112', '112.01', 8, 8, 8, 0, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 2
    (2, '140', '140.01', 0, 0, 0, 8, 8, 0, 0, 'Regular working hours'),
    (2, '192', '192.02', 0, 0, 0, 0, 4, 4, 0, 'Regular working hours'),

    (8, '111', '111.0201', 0, 3, 0, 0, 4, 4, 0, 'Regular working hours'),
    (9, '111', '111.0201', 0, 0, 2, 0, 2, 4, 0, 'Regular working hours'),
    (10, '111', '111.0201', 0, 4, 0, 0, 6, 4, 0, 'Regular working hours'),
    (11, '111', '111.0201', 5, 0, 2, 0, 2, 2, 0, 'Regular working hours'),

    -- Timesheet for employee 3
    (3, '322', '322.01', 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (3, '378', '378.01', 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    (12, '111', '111.0202', 0, 1, 0, 0, 1, 1, 0, 'Regular working hours'),
    (12, '111', '111.0201', 0, 7, 8, 8, 8, 8, 0, 'Regular working hours'),
    (13, '111', '111.0202', 0, 0, 2, 0, 2, 2, 0, 'Regular working hours'),
    (13, '111', '111.0201', 0, 0, 8, 0, 8, 8, 0, 'Regular working hours'),
    (14, '111', '111.0202', 0, 4, 0, 0, 3, 4, 0, 'Regular working hours'),
    (14, '111', '111.0201', 0, 8, 8, 8, 8, 8, 0, 'Regular working hours'),
    (15, '111', '111.0202', 2, 0, 8, 0, 2, 2, 0, 'Regular working hours'),
    (15, '111', '111.0201', 2, 8, 8, 8, 8, 8, 0, 'Regular working hours'),

        -- Timesheet for employee 4
    (16, '111', '111.0201', 8, 8, 8, 8, 8, 8, 0, 'Regular working hours'),
    (16, '111', '111.0202', 3, 1, 0, 2, 2, 7, 0, 'Regular working hours'),
    (17, '111', '111.0201', 0, 6, 8, 5, 8, 8, 0, 'Regular working hours'),
    (17, '111', '111.03', 0, 3, 2, 5, 6, 2, 0, 'Regular working hours'),
    (18, '111', '111.0201', 0, 8, 8, 5, 3, 8, 0, 'Regular working hours'),
    (18, '111', '111.03', 1, 1, 1, 1, 3, 1, 0, 'Regular working hours'),
    (19, '111', '111.0201', 2, 8, 8, 5, 8, 8, 0, 'Regular working hours'),
    (19, '111', '111.023', 1, 1, 1, 1, 2, 1, 0, 'Regular working hours');

-- Populating Project data
INSERT INTO Project (projectId, createdDate, modifiedDate, createdBy, modifiedBy,
                     projectName, projectDescription, projectStatus, budget)
VALUES
    ('111', '2021-01-01', '2021-01-01', 'Betty Nguyen', 'Betty Nguyen', 'UWU Tech', 'uwufufu mvp', 'OPEN', 1000000),
    ('112', '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 'ProjectB', 'React requirement', 'OPEN', 200000000),
    ('140', '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 'ProjectC', 'JSF requirement', 'CLOSED', 3000000),
    ('322', '2021-01-01', '2021-01-01', 'Richie Houston', 'Richie Houston', 'ProjectD', 'JSF requirement', 'CLOSED', 300000000),
    ('192', '2021-01-01', NULL, 'SA SA', 'SA SA', 'ProjectE', 'This is database requirement', 'CLOSED', 1000000),
    ('378', '2021-01-01', NULL, 'SA SA', 'SA SA', 'ProjectF', 'React requirement', 'OPEN', 200000000),
    ('359', '2021-08-09', '2021-12-23', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA2', 'This is database requirement', 'OPEN', 20240000),
    ('267', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA3', 'This is database requirement', 'CLOSED', 3403000),
    ('189', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA4', 'This is database requirement', 'OPEN', 7000400),
    ('550', '2021-08-09', '2021-12-23', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA5', 'This is database requirement', 'OPEN', 20240000),
    ('612', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA6', 'This is database requirement', 'CLOSED', 3403000),
    ('753', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA7', 'This is database requirement', 'ARCHIVED', 7000400),
    ('234', '2021-08-09', '2021-12-23', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA8', 'This is database requirement', 'ARCHIVED', 20240000),
    ('429', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA9', 'This is database requirement', 'CLOSED', 3403000),
    ('1040', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA10', 'This is database requirement', 'OPEN', 7000400),
    ('114', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA11', 'This is database requirement', 'ARCHIVED', 3403000),
    ('512', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA12', 'This is database requirement', 'CLOSED', 7000400),
    ('513', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA13', 'This is database requirement', 'CLOSED', 3403000),
    ('514', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA14', 'This is database requirement', 'OPEN', 7000400),
    ('515', '2021-08-09', '2021-12-23', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA15', 'This is database requirement', 'OPEN', 20240000),
    ('516', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA16', 'This is database requirement', 'CLOSED', 3403000),
    ('517', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA17', 'This is database requirement', 'ARCHIVED', 7000400),
    ('518', '2021-08-09', '2021-12-23', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA18', 'This is database requirement', 'ARCHIVED', 20240000),
    ('519', '2019-02-18', '2019-03-11', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA19', 'This is database requirement', 'CLOSED', 3403000),
    ('520', '2020-06-18', '2022-11-01', 'Betty Nguyen', 'Betty Nguyen', 'ProjectA20', 'This is database requirement', 'OPEN', 7000400),
    ('010', '2020-01-01', NULL, 'SA SA', 'SA SA', 'Time-off', 'This project is dedicated to the allocation of time-off for a TimesheetRow', 'OPEN', NULL);


-- Populating ProjectEmployee data
INSERT INTO ProjectEmployee (projectId, employeeId, associatedType)
VALUES
    ('111', 1, 'CREATED'),
    ('112', 2, 'CREATED'),
    ('140', 3, 'CREATED'),
    ('322', 8, 'CREATED'),
    ('192', 9, 'CREATED'),
    ('378', 9, 'CREATED'),
    ('112', 3, 'ASSIGNED'),
    ('140', 2, 'ASSIGNED'),
    ('322', 3, 'ASSIGNED'),
    ('192', 2, 'ASSIGNED'),
    ('378', 3, 'ASSIGNED'),
    ('359', 1, 'CREATED'),
    ('267', 1, 'CREATED'),
    ('189', 1, 'CREATED'),
    ('550', 1, 'CREATED'),
    ('612', 1, 'CREATED'),
    ('753', 1, 'CREATED'),
    ('234', 1, 'CREATED'),
    ('429', 1, 'CREATED'),
    ('1040', 1, 'CREATED'),
    ('114', 1, 'CREATED'),
    ('512', 1, 'CREATED'),
    ('513', 1, 'CREATED'),
    ('514', 1, 'CREATED'),
    ('515', 1, 'CREATED'),
    ('516', 1, 'CREATED'),
    ('517', 1, 'CREATED'),
    ('518', 1, 'CREATED'),
    ('519', 1, 'CREATED'),
    ('520', 1, 'CREATED');

-- Populating Budget data
INSERT INTO PersonDay (personDayId, createdDate, modifiedDate, createdBy, modifiedBy, JSPersonDays, DSPersonDays,
                       P1PersonDays, P2PersonDays, P3PersonDays, P4PersonDays, P5PersonDays, P6PersonDays)
VALUES
    (1, '2021-01-01', '2021-01-01', 'Betty Nguyen', 'Betty Nguyen', 100, 100, 100, 100, 100, 100, 100, 100),
    (2, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (3, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (4, '2021-01-01', '2021-01-01', 'Richie Houston', 'Richie Houston', 100, 100, 100, 100, 100, 100, 100, 100),
    (5, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (6, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (7, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (8, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (9, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (10, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (11, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (12, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (13, '2021-01-01', '2021-01-01', 'Betty Nguyen', 'Betty Nguyen', 100, 100, 100, 100, 100, 100, 100, 100),
    (14, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (15, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (16, '2021-01-01', '2021-01-01', 'Richie Houston', 'Richie Houston', 100, 100, 100, 100, 100, 100, 100, 100),
    (17, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (18, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (19, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (20, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (21, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (22, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (23, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (24, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (25, '2021-01-01', '2021-01-01', 'Betty Nguyen', 'Betty Nguyen', 100, 100, 100, 100, 100, 100, 100, 100),
    (26, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (27, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (28, '2021-01-01', '2021-01-01', 'Richie Houston', 'Richie Houston', 100, 100, 100, 100, 100, 100, 100, 100),
    (29, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (30, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (31, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (32, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (33, '2021-01-01', '2021-01-01', 'Jake Walker', 'Jake Walker', 100, 100, 100, 100, 100, 100, 100, 100),
    (34, '2021-01-01', '2021-01-01', 'Zackery Aneurin', 'Zackery Aneurin', 100, 100, 100, 100, 100, 100, 100, 100),
    (35, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (36, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (37, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (38, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (39, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (40, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (41, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (42, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (43, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (44, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (45, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (46, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (47, '2021-01-01', '2021-01-01', 'SA SA', 'SA SA', 100, 100, 100, 100, 100, 100, 100, 100),
    (48, '2024-03-01', '2024-03-01', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 50, 0),
    (49, '2024-03-06', '2024-03-06', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 40, 0),
    (50, '2024-03-13', '2024-03-13', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 30, 0),
    (51, '2024-03-20', '2024-03-20', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 20, 0),
    (52, '2024-03-27', '2024-03-27', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 15, 0),
    (53, '2024-03-01', '2024-03-01', 'Betty Nguyen', 'Betty Nguyen', 0, 0, 0, 0, 0, 0, 55, 0),
    (54, '2024-03-01', '2024-03-01', 'Betty Nguyen', 'Betty Nguyen', 0, 0, 0, 0, 0, 0, 40, 0),
    (55, '2024-04-04', '2024-04-04', 'Jake Walker', 'Jake Walker', 0, 0, 0, 0, 0, 0, 5, 0),
    (56, '2024-03-01', '2024-03-01', 'Betty Nguyen', 'Betty Nguyen', 0, 0, 0, 5, 0, 0, 10, 0),
    (57, '2024-03-01', '2024-03-01', 'Betty Nguyen', 'Betty Nguyen', 0, 0, 0, 5, 0, 0, 10, 0);

-- Populating WorkPackage data
INSERT INTO WorkPackage (workPackageId, workPackageDescription, createdDate, modifiedDate, createdBy, modifiedBy,
                         projectId, parentWorkPackageId, wpStatus)
VALUES
    ('111.01', 'Requirements capture', '2024-03-01', '2021-01-01', 'Betty Nguyen', NULL, '111', NULL, 'OPEN'),
    ('111.02', 'Design and ideation', '2024-03-01', '2021-01-01', 'Betty Nguyen', NULL, '111', NULL, 'OPEN'),
    ('111.0201', 'Wireframing', '2024-03-01', '2021-01-01', 'Betty Nguyen', NULL, '111', '111.02', 'OPEN'),
    ('111.0202', 'User surveys and testing', '2024-03-02', '2021-01-01', 'Betty Nguyen', NULL, '111', '111.02', 'OPEN'),
    ('111.03', 'User surveys and testing', '2021-01-01', '2021-01-01', 'Betty Nguyen', NULL, '111', NULL, 'OPEN'),
    ('112.01', 'Description of work pacakge 112.01', '2021-01-01', '2021-01-01', NULL, NULL, '112', NULL, 'OPEN'),
    ('140.01', 'Description of work pacakge C1', '2021-01-01', '2021-01-01', NULL, NULL, '140', NULL, 'OPEN'),
    ('322.01', 'Description of work pacakge D1', '2021-01-01', '2021-01-01', NULL, NULL, '322', NULL, 'OPEN'),
    ('192.01', 'Description of work pacakge E1', '2021-01-01', '2021-01-01', NULL, NULL, '192', NULL, 'OPEN'),
    ('378.01', 'Dscription of work pacakge F1', '2021-01-01', '2021-01-01', NULL, NULL, '378', NULL, 'OPEN'),
    ('359.01', 'Description of work pacakge A2', '2021-01-01', '2021-01-01', NULL, NULL, '359', NULL, 'OPEN'),
    ('112.02', 'Description of work pacakge 112.02', '2021-01-01', '2021-01-01', NULL, NULL, '112', NULL, 'OPEN'),
    ('140.02', 'Description of work pacakge C2', '2021-01-01', '2021-01-01', NULL, NULL, '140', NULL, 'OPEN'),
    ('322.02', 'Description of work pacakge D2', '2021-01-01', '2021-01-01', NULL, NULL, '322', NULL, 'OPEN'),
    ('192.02', 'Description of work pacakge E2', '2021-01-01', '2021-01-01', NULL, NULL, '192', NULL, 'OPEN'),
    ('378.02', 'Description of work pacakge F2', '2021-01-01', '2021-01-01', NULL, NULL, '378', NULL, 'OPEN'),
    ('267.01', 'Description of work pacakge A3', '2021-01-01', '2021-01-01', NULL, NULL, '267', NULL, 'OPEN'),
    ('189.01', 'Description of work pacakge A4', '2021-01-01', '2021-01-01', NULL, NULL, '189', NULL, 'OPEN'),
    ('550.01', 'Description of work pacakge A5', '2021-01-01', '2021-01-01', NULL, NULL, '550', NULL, 'OPEN'),
    ('550.0101', 'Description of work pacakge A55', '2021-01-01', '2021-01-01', NULL, NULL, '550', '550.01', 'OPEN'),
    ('FLEX', 'Flex time-off', '2020-01-01', NULL, NULL, NULL, '010', 'FLEX', 'OPEN'),
    ('STAT', 'Stat holiday time-off', '2020-01-01', NULL, NULL, NULL, '010', 'STAT', 'OPEN'),
    ('VACN', 'Vacation time-off', '2020-01-01', NULL, NULL, NULL, '010', 'VACN', 'OPEN'),
    ('SICK', 'Sick time-off', '2020-01-01', NULL, NULL, NULL, '010', 'SICK', 'OPEN');

-- Populating WorkPackageEmployee data
INSERT INTO WorkPackageEmployee (workPackageId, employeeId, associatedType)
VALUES
    ('111.01', 1, 'MANAGED'),
    ('112.01', 2, 'MANAGED'),
    ('140.01', 3, 'MANAGED'),
    ('322.01', 8, 'MANAGED'),
    ('192.01', 9, 'MANAGED'),
    ('378.01', 9, 'MANAGED'),
    ('359.01', 2, 'ASSIGNED'),
    ('112.02', 3, 'ASSIGNED'),
    ('140.01', 2, 'ASSIGNED'),
    ('322.01', 3, 'ASSIGNED'),
    ('192.02', 2, 'ASSIGNED'),
    ('378.02', 3, 'ASSIGNED'),
    ('267.01', 1, 'ASSIGNED'),
    ('189.01', 1, 'ASSIGNED'),
    ('550.01', 1, 'ASSIGNED'),
    ('550.0101', 1, 'ASSIGNED');



-- Populating WorkPackageEstimate data
INSERT INTO WorkPackageEstimate (workPackageId, personDayId)
VALUES
    ('111.01', 1),
    ('112.01', 2),
    ('140.01', 3),
    ('322.01', 4),
    ('192.01', 5),
    ('378.01', 6),
    ('359.01', 7),
    ('112.02', 8),
    ('140.02', 9),
    ('322.02', 10),
    ('192.02', 11),
    ('378.02', 12),
    ('267.01', 37),
    ('189.01', 38),
    ('550.01', 39),
    ('550.0101', 46),
    ('111.0201', 49),
    ('111.0201', 51),
    ('111.0201', 52),
    ('111.0201', 55);


-- Populating WorkPackageBudget data
INSERT INTO WorkPackageBudget (workPackageId, personDayId)
VALUES
    ('111.01', 13),
    ('112.01', 14),
    ('140.01', 15),
    ('322.01', 16),
    ('192.01', 17),
    ('378.01', 18),
    ('359.01', 19),
    ('112.02', 20),
    ('140.02', 21),
    ('322.02', 22),
    ('192.02', 23),
    ('378.02', 24),
    ('267.01', 40),
    ('189.01', 41),
    ('550.01', 42),
    ('111.0201', 53),
    ('111.0202', 54),
    ('550.0101', 47),
    ('111.03', 56),
    ('111.02', 57);


-- Populating WorkPackageInitialEstimate data
INSERT INTO WorkPackageInitialEstimate (workPackageId, personDayId)
VALUES
    ('111.01', 25),
    ('112.01', 26),
    ('140.01', 27),
    ('322.01', 28),
    ('192.01', 29),
    ('378.01', 30),
    ('359.01', 31),
    ('112.02', 32),
    ('140.02', 33),
    ('322.02', 34),
    ('192.02', 35),
    ('378.02', 36),
    ('267.01', 43),
    ('189.01', 44),
    ('550.01', 45),
    ('111.0201', 48);
