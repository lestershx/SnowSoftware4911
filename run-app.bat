@echo off
set MYSQL_DATABASE=snowsoftware
set MYSQL_USER=time
set MYSQL_PASSWORD=sheet
set MYSQL_DATASOURCE=snowsoftware
mvn clean wildfly:dev
