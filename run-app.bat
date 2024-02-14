@echo off
set MYSQL_DATABASE=snowsoftware_db
set MYSQL_USER=time
set MYSQL_PASSWORD=sheet
set MYSQL_DATASOURCE=snowsoftware_db
mvn clean wildfly:dev
