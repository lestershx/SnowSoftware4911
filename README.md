# Project Name

Brief description of your project.

## Table of Contents

- [Project Name](#project-name)
    - [Table of Contents](#table-of-contents)
    - [Introduction](#introduction)
    - [Features](#features)
    - [Installation](#installation)
    - [Usage](#usage)
    - [Contributing](#contributing)
    - [License](#license)

## Introduction

Explain what your project does and why it is useful.

## Features

List the key features of your project.

- Feature 1
- Feature 2
- ...

## Installation

Instructions on how to deploy project on Kubernetes using OKD.

Could potentially include other options for deployment.

```bash
$ git clone https://github.com/your-username/your-project.git
$ cd your-project
$ npm install  # or any other dependency installation command
```
## Docker Compose Instructions
If you are prompted to log in to Docker Hub, go to https://hub.docker.com and create an account.
Then run the following command and enter in your credentials.
```
docker login
```

To run multiple containers, we need to use docker compose:
```
docker-compose up -d
```

Copy the id tag of the MySQL image and run docker exec with it to access the database. You can copy the id
from the clipboard in the Docker GUI.

Now run the following command but with the id replaced:
```
docker exec -it 3a260a9104d64f18581b95d19f5b480650ffae9b8a9b97b6ddd6888ff8173c4a mysql -p
```

This will start MySQL. Check to see if the database was populated if not source the init.sql file using
```
source docker-entrypoint-initdb.d/init.sql
```

To see the web application deployed go to https://localhost:8080/4911snowsoftware/

To push an image to the registry:
First build the image and then push it.
```
docker build -t btynn/snowsoftware:latest .
docker build -t btynn/snowsoftware:mysql .
docker push btynn/snowsoftware:latest
docker push btynn/snowsoftware:mysql
```
The registry is named btynn, the image is named snowsoftware, and the tag is latest.

Note: 
- To be able to push please provide me with your username. I will need to add you as a collaborator.
- If you run into any issues with running the image, make sure that you have cleaned your docker by deleting images and volumes
- You can use the command: ```docker volume prune``` to do so



Steps for setting up and running the Docker containers (MySQL server and WildFly server):
--------------------------------------------------------------------------

1. If necessary, delete all existing containers associated with the Snow Software project and run the command:

```docker volume prune```

2. Change directory to the root of the 4911snowsoftware GitLab project. You need to be in this directory so that Docker commands can read the Dockerfile and docker-compose.yml.

3. Build the WildFly Docker image:

The Dockerfile will build an image of the Wildfly application. The image needs to be built before running services with Docker Compose. Make sure you are in the root of project directory where the Dockerfile is located and run the following command:

```docker build -t btynn/snowsoftware:latest .```

4. Use Docker Compose to start the MySQL and WildFly services. You need to make sure that the docker-compose.yml file is in the same directory where you run the following command (the docker-compose.yml file is in the root of the project folder):

```docker-compose up -d```

5. The services should now be running. You can check that the services are running using the following command:

```docker ps```

6. Ensure you can access the running Wildfly application in a browser. Go to http://localhost:8080/4911snowsoftware. You should see a webpage that says "Hello World".


Logging into the container running MySql
----------------------------------------

1. First make sure that the MySQL container is running and find the ID of the MySQL container. Run the command:

```docker ps```

The docker ps command will list your running containers. Copy the ID associated with the MySQL container.

2. To login to the MySQL container, use the following command (make sure to replace <MYSQL CONTAINER ID> with the container ID you copied from step 1):

```docker exec -it <MYSQL CONTAINER ID> mysql -p```

Enter the password. The password is "root" (without the quotes).

3. If you are logged in successfully, you should see your prompt change to:

```mysql>```

4. Run the command:

```show databases;```

You should see a database called snowsoftware

5. Check if the database is populated by using these commands:

```use snowsoftware;```

```show tables;```

(You should see a list of tables, for example, Employee, LabourGradeRate, ProjectEmployee, Role, Timesheet, TimesheetRow, etc.)

*The database should be populated automatically, but if it was not, or if there are changes to the database and you want to update them with the init.sql file, run the following command while logged into the MySQL container:

```source docker-entrypoint-initdb.d/init.sql```
