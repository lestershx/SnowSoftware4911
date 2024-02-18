#!/bin/bash

# start docker
#docker-compose up -d

# start the app
MYSQL_DATABASE=snowsoftware MYSQL_USER=time MYSQL_PASSWORD=sheet MYSQL_DATASOURCE=snowsoftware mvn clean wildfly:dev
