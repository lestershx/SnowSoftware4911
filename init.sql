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
    employeeId          INT         NOT NULL UNIQUE AUTO_INCREMENT,
    firstName           VARCHAR(30) NOT NULL,
    lastName            VARCHAR(30) NOT NULL,
    username            VARCHAR(30) NOT NULL UNIQUE,
    password            VARCHAR(30) NOT NULL,
    labourGradeId       INT         NOT NULL,
    sickDays            INT,
    flexDays            FLOAT,
    vacationDays        FLOAT,
    isHumanResource     BOOLEAN,
    isSystemAdmin       BOOLEAN,
    supervisorId        INT         NOT NULL UNIQUE,
    timesheetApproverId INT         NOT NULL UNIQUE,
    publicKey           TEXT        NOT NULL,
    PRIMARY KEY (employeeId)
);

-- CREATE TABLE SUPERVISOR_EMPLOYEE
DROP TABLE IF EXISTS SupervisorEmployee;
CREATE TABLE SupervisorEmployee
(
    supervisorId INT NOT NULL,
    employeeId   INT NOT NULL,
    PRIMARY KEY (supervisorId, employeeId)
);

-- CREATE TABLE TIMESHEET
DROP TABLE IF EXISTS Timesheet;
CREATE TABLE Timesheet
(
    timesheetId    INT                                      NOT NULL UNIQUE AUTO_INCREMENT,
    employeeId     INT                                      NOT NULL,
    createdDate    DATE                                     NOT NULL,
    modifiedDate   DATE,
    endDate        DATE                                     NOT NULL,
    approvalStatus ENUM ('TENTATIVE', 'APPROVED', 'DENIED') NOT NULL,
    overtime       FLOAT,
    flextime       FLOAT,
    totalHours     FLOAT,
    versionId      INT,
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

-- CREATE TABLE BUDGET
DROP TABLE IF EXISTS Budget;
CREATE TABLE Budget
(
    budgetId     INT NOT NULL UNIQUE AUTO_INCREMENT,
    createdDate  DATE,
    modifiedDate DATE,
    createdBy    VARCHAR(50),
    modifiedBy   VARCHAR(50),
    JSPersonDays FLOAT,
    DSPersonDays FLOAT,
    P1PersonDays FLOAT,
    P2PersonDays FLOAT,
    P3PersonDays FLOAT,
    P4PersonDays FLOAT,
    P5PersonDays FLOAT,
    P6PersonDays FLOAT,
    PRIMARY KEY (budgetId)
);

-- CREATE TABLE WORK_PACKAGE_ESTIMATE
DROP TABLE IF EXISTS WorkPackageEstimate;
CREATE TABLE WorkPackageEstimate
(
    workPackageId VARCHAR(30) NOT NULL UNIQUE,
    budgetId      INT         NOT NULL,
    PRIMARY KEY (workPackageId)
);

-- CREATE TABLE WORK_PACKAGE
DROP TABLE IF EXISTS WorkPackage;
CREATE TABLE WorkPackage
(
    workPackageId       VARCHAR(30) NOT NULL UNIQUE,
    createdDate         DATE,
    modifiedDate        DATE,
    createdBy           VARCHAR(50),
    modifiedBy          VARCHAR(50),
    projectId           VARCHAR(30),
    parentWorkPackageId VARCHAR(30),
    PRIMARY KEY (workPackageId)
);

-- CREATE TABLE WORK_PACKAGE_BUDGET
DROP TABLE IF EXISTS WorkPackageBudget;
CREATE TABLE WorkPackageBudget
(
    workPackageId VARCHAR(30) NOT NULL UNIQUE,
    budgetId      INT         NOT NULL,
    PRIMARY KEY (workPackageId)
);


-- Adding foreign keys
ALTER TABLE Employee
    ADD CONSTRAINT fk_employee_labourGradeRate
        FOREIGN KEY (labourGradeId) REFERENCES LabourGradeRate (labourGradeId) ON UPDATE CASCADE;

ALTER TABLE SupervisorEmployee
    ADD CONSTRAINT fk_supervisoremployee_employee1
        FOREIGN KEY (employeeId) REFERENCES Employee (employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_supervisoremployee_employee2
        FOREIGN KEY (supervisorId) REFERENCES Employee (employeeId) ON UPDATE CASCADE;

ALTER TABLE Timesheet
    ADD CONSTRAINT fk_timesheet_employee
        FOREIGN KEY (employeeId) REFERENCES Employee (employeeId) ON UPDATE CASCADE;

ALTER TABLE TimesheetRow
    ADD CONSTRAINT fk_timesheetRow_timesheet
        FOREIGN KEY (timesheetId) REFERENCES Timesheet (timesheetId) ON UPDATE CASCADE ON DELETE CASCADE;

ALTER TABLE ProjectEmployee
    ADD CONSTRAINT fk_projectEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee (employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_projectEmployee_project
        FOREIGN KEY (projectId) REFERENCES Project (projectId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageEmployee
    ADD CONSTRAINT fk_workpackageEmployee_employee
        FOREIGN KEY (employeeId) REFERENCES Employee (employeeId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_workpackageEmployee_workpackage
        FOREIGN KEY (workpackageId) REFERENCES WorkPackage (workPackageId) ON UPDATE CASCADE;

-- Add constraints with ON DELETE and ON UPDATE actions
ALTER TABLE WorkPackage
    ADD CONSTRAINT fk_WorkPackage_Project
        FOREIGN KEY (projectId) REFERENCES Project (projectId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackage_WorkPackage
        FOREIGN KEY (parentWorkPackageId) REFERENCES WorkPackage (workpackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageEstimate
    ADD CONSTRAINT fk_WorkPackageEstimate_Budget
        FOREIGN KEY (budgetId) REFERENCES Budget (budgetId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackageEstimate_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage (workPackageId) ON UPDATE CASCADE;

ALTER TABLE WorkPackageBudget
    ADD CONSTRAINT fk_WorkPackageBudget_Budget
        FOREIGN KEY (budgetId) REFERENCES Budget (budgetId) ON UPDATE CASCADE,
    ADD CONSTRAINT fk_WorkPackageBudget_WorkPackage
        FOREIGN KEY (workPackageId) REFERENCES WorkPackage (workPackageId) ON UPDATE CASCADE;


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
INSERT INTO Employee (firstName, lastName, username, password, labourGradeId,
                      sickDays,
                      flexDays, vacationDays, isHumanResource, isSystemAdmin,
                      supervisorId, timesheetApproverId, publicKey)
VALUES ('Betty', 'Nguyen', 'uwu', 'password', 8, 1, 3.0, 14.3, false, false, 1,
        1,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Jake', 'Walker', 'jake', 'password', 1, 1, 3.0, 11.0, false, false, 2,
        2,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Zackery', 'Aneurin', 'zackery', 'password', 1, 3, 2.0, 12.3, false,
        false, 3, 3,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Cara', 'Walls', 'cara', 'password', 3, 4, 3.6, 13.3, false, false, 4,
        4,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Ayla', 'Moyer', 'ayla', 'password', 4, 2, 3.5, 12.9, false, false, 5,
        5,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Owen', 'Thomas', 'owen', 'password', 5, 3, 3.3, 13.4, false, false, 6,
        6,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Lillian', 'Ray', 'lillian', 'password', 6, 5, 2.3, 13.2, false, false,
        7, 7,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('Richie', 'Houston', 'richie', 'password', 7, 2, 4.9, 10.2, false,
        false, 8, 8,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('SA', 'SA', 'SA', 'password', 1, 1, 5.3, 11.1, false, true, 9, 9,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer'),
       ('HR', 'HR', 'HR', 'password', 1, 1, 5.3, 11.1, true, false, 10, 10,
        'ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAACAQCiuHckCehsleiSWEYTr6LboVlvdsVgk5kG0yAldvK6K1E1hUQbZ0k2FCLoqoXAMtQn5bSOGdHhO/4mjQsvv9TpjyFwEfacYvyZpWTfHMrBiph4YSE6ACkAeT7jzs2rubCyfAUsR38SLaVAIquNENQK8HQzIp81P8VCJp4dizqAnf9mMIfYmmBXxKHXVrpDEYM8Yv5F2d0HCK8OgplRgeaIpKXCeOsFHS07n0hPv7J+FWduJHnnhOgFlPMyvA2/u96QzGLaTVhCjA4amHr/CTRlODQUOIcwEN7Sa65Z1CAkGjmKHtk5K0rMoIs/+AwOBJe8nXaT4H24mfpVZpnVy63ZXo9hHKiqIQOZooK3YRg6z1kZk3yvgW6QymSMA+LwTpjIjbMr4GFNuz9FoQgy9dDNAmTrQmsdo4lYA+asScJ2HfEy3QHjax8V7utzamJ99lIrsn9eUyDfvpotD7EBk2L5bOpmb391c8BcxbL6zptS5nKw+W1u6L+glgJIrKT8V2ErYZXqu3lEqXvPcQaIlwzpzkpz7owZtZYCplaDClq7NgaRVSAvhU/saGwk/70z33Xs/d19xBUCmRBI+tbeKKC9AaRWIGtf4tkihFRsOWaNh0H2Ka2GrrurPuGLEmkYWuDSK3wTgFcFXBR8l0VxohYFCCYrXhblVR8QpgDUWh+1AQ== user@computer');

-- Populating supervisor data
INSERT INTO SupervisorEmployee (supervisorId, employeeId)
VALUES (1, 9),
       (1, 8),
       (1, 7),
       (1, 6),
       (1, 5),
       (1, 4),
       (1, 3),
       (2, 9),
       (2, 8),
       (2, 7),
       (2, 6),
       (2, 5),
       (2, 4),
       (3, 9),
       (3, 8),
       (3, 7),
       (3, 6),
       (3, 5),
       (4, 9),
       (4, 8),
       (4, 7),
       (4, 6);

-- Populating Timesheet data
INSERT INTO Timesheet (timesheetId, employeeId, createdDate, modifiedDate,
                       endDate, approvalStatus, overtime, flextime, totalHours,
                       versionId)
VALUES (1, 1, '2024-02-01', NULL, '2024-02-07', 'APPROVED', 5, 2, 40, 1),
       (2, 2, '2024-02-01', NULL, '2024-02-07', 'APPROVED', 7, 0, 40, 1),
       (3, 3, '2024-02-01', NULL, '2024-02-07', 'APPROVED', 10, 3, 40, 1),
       (4, 4, '2024-02-01', NULL, '2024-02-07', 'TENTATIVE', 1, 4, 55, 1),
       (5, 5, '2024-02-01', NULL, '2024-02-07', 'TENTATIVE', 2, 6, 65, 1),
       (6, 1, '2024-02-08', NULL, '2024-02-15', 'TENTATIVE', 2, 6, 65, 1),
       (7, 1, '2024-02-22', NULL, '2024-02-29', 'DENIED', 5, 2, 40, 1),
       (8, 1, '2024-03-01', NULL, '2024-03-07', 'TENTATIVE', 5, 2, 40, 1);


-- Populating TimesheetRow data
INSERT INTO TimesheetRow (timesheetId, projectId, workPackageId, monHours,
                          tueHours, wedHours, thuHours, friHours, satHours,
                          sunHours, notes)
VALUES
    -- Timesheet for employee 1
    (1, 'A1', 'A1', 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (2, 'B', 'B8', 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 2
    (2, 'C', 'C3', 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (2, 'D', 'D4', 8, 8, 8, 8, 0, 0, 0, 'Regular working hours'),

    -- Timesheet for employee 3
    (3, 'E', 'E5', 8, 8, 8, 8, 8, 0, 0, 'Regular working hours'),
    (3, 'F', 'F6', 8, 8, 8, 8, 0, 0, 0, 'Regular working hours');

-- Populating Project data
INSERT INTO Project (projectId, createdDate, modifiedDate, createdBy,
                     modifiedBy,
                     projectName, projectDescription, projectStatus, budget)
VALUES ('A1', '2021-01-01', '2021-01-01', 'Betty', 'Betty', 'ProjectA1',
        'This is database requirement', 'OPEN', 1000000),
       ('B', '2021-01-01', '2021-01-01', 'Jake', 'Jake', 'ProjectB',
        'React requirement', 'OPEN', 200000000),
       ('C', '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 'ProjectC',
        'JSF requirement', 'CLOSED', 3000000),
       ('D', '2021-01-01', '2021-01-01', 'Richie', 'Richie', 'ProjectD',
        'JSF requirement', 'CLOSED', 300000000),
       ('E', '2021-01-01', NULL, 'test', 'test', 'ProjectE',
        'This is database requirement', 'CLOSED', 1000000),
       ('F', '2021-01-01', NULL, 'test', 'test', 'ProjectF',
        'React requirement', 'OPEN', 200000000),
       ('A2', '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'ProjectA2',
        'This is database requirement', 'OPEN', 20240000),
       ('A3', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA3',
        'This is database requirement', 'CLOSED', 3403000),
       ('A4', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA4',
        'This is database requirement', 'OPEN', 7000400),
       ('A5', '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'ProjectA5',
        'This is database requirement', 'OPEN', 20240000),
       ('A6', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA6',
        'This is database requirement', 'CLOSED', 3403000),
       ('A7', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA7',
        'This is database requirement', 'ARCHIVED', 7000400),
       ('A8', '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'ProjectA8',
        'This is database requirement', 'ARCHIVED', 20240000),
       ('A9', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA9',
        'This is database requirement', 'CLOSED', 3403000),
       ('A10', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA10',
        'This is database requirement', 'OPEN', 7000400),
       ('A11', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA11',
        'This is database requirement', 'ARCHIVED', 3403000),
       ('A12', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA12',
        'This is database requirement', 'CLOSED', 7000400),
       ('A13', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA13',
        'This is database requirement', 'CLOSED', 3403000),
       ('A14', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA14',
        'This is database requirement', 'OPEN', 7000400),
       ('A15', '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'ProjectA15',
        'This is database requirement', 'OPEN', 20240000),
       ('A16', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA16',
        'This is database requirement', 'CLOSED', 3403000),
       ('A17', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA17',
        'This is database requirement', 'ARCHIVED', 7000400),
       ('A18', '2021-08-09', '2021-12-23', 'Betty', 'Betty', 'ProjectA18',
        'This is database requirement', 'ARCHIVED', 20240000),
       ('A19', '2019-02-18', '2019-03-11', 'Betty', 'Betty', 'ProjectA19',
        'This is database requirement', 'CLOSED', 3403000),
       ('A20', '2020-06-18', '2022-11-01', 'Betty', 'Betty', 'ProjectA20',
        'This is database requirement', 'OPEN', 7000400);


-- Populating ProjectEmployee data
INSERT INTO ProjectEmployee (projectId, employeeId, associatedType)
VALUES ('A1', 1, 'CREATED'),
       ('B', 2, 'CREATED'),
       ('C', 3, 'CREATED'),
       ('D', 8, 'CREATED'),
       ('E', 9, 'CREATED'),
       ('F', 9, 'CREATED'),
       ('A1', 2, 'ASSIGNED'),
       ('B', 3, 'ASSIGNED'),
       ('C', 2, 'ASSIGNED'),
       ('D', 3, 'ASSIGNED'),
       ('E', 2, 'ASSIGNED'),
       ('F', 3, 'ASSIGNED'),
       ('A2', 1, 'CREATED'),
       ('A3', 1, 'CREATED'),
       ('A4', 1, 'CREATED'),
       ('A5', 1, 'CREATED'),
       ('A6', 1, 'CREATED'),
       ('A7', 1, 'CREATED'),
       ('A8', 1, 'CREATED'),
       ('A9', 1, 'CREATED'),
       ('A10', 1, 'CREATED'),
       ('A11', 1, 'CREATED'),
       ('A12', 1, 'CREATED'),
       ('A13', 1, 'CREATED'),
       ('A14', 1, 'CREATED'),
       ('A15', 1, 'CREATED'),
       ('A16', 1, 'CREATED'),
       ('A17', 1, 'CREATED'),
       ('A18', 1, 'CREATED'),
       ('A19', 1, 'CREATED'),
       ('A20', 1, 'CREATED');

-- Populating Budget data
INSERT INTO Budget (budgetId, createdDate, modifiedDate, createdBy, modifiedBy,
                    JSPersonDays, DSPersonDays,
                    P1PersonDays, P2PersonDays, P3PersonDays, P4PersonDays,
                    P5PersonDays, P6PersonDays)
VALUES (1, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 100, 100, 100, 100,
        100, 100, 100, 100),
       (2, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (3, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100, 100,
        100, 100, 100, 100),
       (4, '2021-01-01', '2021-01-01', 'Richie', 'Richie', 100, 100, 100, 100,
        100, 100, 100, 100),
       (5, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (6, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (7, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (8, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100, 100,
        100, 100, 100, 100),
       (9, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (10, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100,
        100, 100, 100, 100, 100),
       (11, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (12, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (13, '2021-01-01', '2021-01-01', 'Betty', 'Betty', 100, 100, 100, 100,
        100, 100, 100, 100),
       (14, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (15, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100,
        100, 100, 100, 100, 100),
       (16, '2021-01-01', '2021-01-01', 'Richie', 'Richie', 100, 100, 100, 100,
        100, 100, 100, 100),
       (17, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (18, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (19, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (20, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100,
        100, 100, 100, 100, 100),
       (21, '2021-01-01', '2021-01-01', 'Jake', 'Jake', 100, 100, 100, 100, 100,
        100, 100, 100),
       (22, '2021-01-01', '2021-01-01', 'Zackery', 'Zackery', 100, 100, 100,
        100, 100, 100, 100, 100),
       (23, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100),
       (24, '2021-01-01', '2021-01-01', 'test', 'test', 100, 100, 100, 100, 100,
        100, 100, 100);

-- Populating WorkPackage data
INSERT INTO WorkPackage (workPackageId, createdDate, modifiedDate, createdBy,
                         modifiedBy,
                         projectId, parentWorkPackageId)
VALUES ('A1', '2021-01-01', '2021-01-01', 'Betty', NULL, 'A1', 'A1'),
       ('B1', '2021-01-01', '2021-01-01', NULL, NULL, 'B', 'B1'),
       ('C1', '2021-01-01', '2021-01-01', NULL, NULL, 'C', 'C1'),
       ('D1', '2021-01-01', '2021-01-01', NULL, NULL, 'D', 'D1'),
       ('E1', '2021-01-01', '2021-01-01', NULL, NULL, 'E', 'E1'),
       ('F1', '2021-01-01', '2021-01-01', NULL, NULL, 'F', 'F1'),
       ('A2', '2021-01-01', '2021-01-01', NULL, NULL, 'A1', 'A2'),
       ('B2', '2021-01-01', '2021-01-01', NULL, NULL, 'B', 'B2'),
       ('C2', '2021-01-01', '2021-01-01', NULL, NULL, 'C', 'C2'),
       ('D2', '2021-01-01', '2021-01-01', NULL, NULL, 'D', 'D2'),
       ('E2', '2021-01-01', '2021-01-01', NULL, NULL, 'E', 'E2'),
       ('F2', '2021-01-01', '2021-01-01', NULL, NULL, 'F', 'F2');

-- Populating WorkPackageEmployee data
INSERT INTO WorkPackageEmployee (workPackageId, employeeId, associatedType)
VALUES ('A1', 1, 'MANAGED'),
       ('B1', 2, 'MANAGED'),
       ('C1', 3, 'MANAGED'),
       ('D1', 8, 'MANAGED'),
       ('E1', 9, 'MANAGED'),
       ('F1', 9, 'MANAGED'),
       ('A2', 2, 'ASSIGNED'),
       ('B2', 3, 'ASSIGNED'),
       ('C2', 2, 'ASSIGNED'),
       ('D2', 3, 'ASSIGNED'),
       ('E2', 2, 'ASSIGNED'),
       ('F2', 3, 'ASSIGNED');


-- Populating WorkPackageEstimate data
INSERT INTO WorkPackageEstimate (workPackageId, budgetId)
VALUES ('A1', 1),
       ('B1', 2),
       ('C1', 3),
       ('D1', 4),
       ('E1', 5),
       ('F1', 6),
       ('A2', 7),
       ('B2', 8),
       ('C2', 9),
       ('D2', 10),
       ('E2', 11),
       ('F2', 12);

-- Populating WorkPackageBudget data
INSERT INTO WorkPackageBudget (workPackageId, budgetId)
VALUES ('A1', 13),
       ('B1', 14),
       ('C1', 15),
       ('D1', 16),
       ('E1', 17),
       ('F1', 18),
       ('A2', 19),
       ('B2', 20),
       ('C2', 21),
       ('D2', 22),
       ('E2', 23),
       ('F2', 24);