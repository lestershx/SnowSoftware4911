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
