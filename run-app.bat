@echo off
set MYSQL_DATABASE=
set MYSQL_USER=time
set MYSQL_PASSWORD=sheet
set MYSQL_DATASOURCE=scheduler
mvn clean wildfly:dev
