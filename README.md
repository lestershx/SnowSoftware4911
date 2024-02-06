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

Provide instructions on how to install and set up your project.

```bash
$ git clone https://github.com/your-username/your-project.git
$ cd your-project
$ npm install  # or any other dependency installation command
```
## Docker Instructions
If you are prompted to log in to Docker Hub, go to https://hub.docker.com and create an account.
Then run the following command and enter in your credentials.
```
docker login
```

To pull the latest version of the web application image to your local development environment, run the command:
```
docker pull btynn/snowsoftware:latest
```

If you have not created a container, you can use the following command to create one and run the web application:
```
docker run -p 8080:8080 --name=4911-container btynn/snowsoftware:latest
```
Note: the name of the container is 4911-container, but you can name it as anything. This will run on the port specified
which is port 8080. You can also change the port for example 8000:8080.
If you already have a container, you can just run it without the named part and the port. Alternatively, 
press the play button on the Docker GUI.

To push an image to the registry:
```
docker push btynn/snowsoftware:latest
```
The registry is named btynn, the image is named snowsoftware, and the tag is latest.

When the image is running, navigate to http://localhost:8080/4911snowsoftware to see the deployed web application.

## MySQL with Docker

Pull the MySQL image from the registry:
```
docker pull btynn/snowsoftware:mysql
```

To run the MySQL image:
```
docker run -p 3306:3306 --name=snowsoftware-db -e MYSQL_ROOT_PASSWORD=root -d btynn/snowsoftware:db
```
It will return you an id that looks something like this:
```
3a260a9104d64f18581b95d19f5b480650ffae9b8a9b97b6ddd6888ff8173c4a
```
Now run the following command but with the id replaced:
```
docker exec -it 3a260a9104d64f18581b95d19f5b480650ffae9b8a9b97b6ddd6888ff8173c4a mysql -p
```
This will allow you to log in to the database.

Credentials:
MYSQL ROOT PASSWORD: root
USER: time
PASSWORD: sheet
DATABASE NAME: snowsoftware_db

I've already included the credentials in the init.sql as well as the Dockerfile.

To run multiple containers, we need to use docker compose:
```
docker-compose up -d
```

Copy the id tag of the MySQL image and run docker exec with it to access the database
and go to localhost to see the latest image of the web application.
