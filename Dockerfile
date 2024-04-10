# Use the official MySQL image as the base
FROM mysql:latest AS builder

# Add custom configurations for MySQL
COPY ./my-custom-config.cnf /etc/mysql/conf.d/

# Add sql script to create and populate the database
COPY src/main/resources/init.sql /docker-entrypoint-initdb.d/

# Use official wildfly image
FROM quay.io/wildfly/wildfly-runtime-jdk17:latest

# Copy application files to JBoss home directory with specified ownership
COPY --chown=jboss:root target/server $JBOSS_HOME

COPY ./standalone.xml /opt/wildfly/standalone/configuration/standalone.xml

# Set environment variables for MySQL
ENV DATASOURCE_NAME snowsoftware
ENV MYSQL_ROOT_PASSWORD=root
ENV MYSQL_DATABASE=snowsoftware
ENV MYSQL_USER=time
ENV MYSQL_PASSWORD=sheet

EXPOSE 3306 8080 9990

# Set permissions
RUN chmod -R ug+rwX $JBOSS_HOME
