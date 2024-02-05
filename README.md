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
If you are prompt to login to Docker Hub, go to https://hub.docker.com and create an account.
Then run the following command and enter in your credentials.
```
docker login
```

To pull the latest version of the web application image in your local development environment, run the command:
```
docker pull btynn/snowsoftware:latest
```

If you have not created a container, you can use the following command to create one and run the web application:
```
docker run -p 8080:8080 --name=4911-container btyyn/snowsoftware:latest
```
Note: the name of the container is 4911-container but you can name as it anything. This will run on the port specified
which is port 8080. You can also change the port for example 8000:8080.
If you already have a container you cacn just run it with out the named part. Alternatively press the play button on
the Docker GUI.

To push an image to the registry:
```
docker push btynn/snowsoftware:latest
```
The registry is named btynn, the image is named snowsoftware, and the tag is latest.

When the image is running, navigate to localhost:8080/4911snowsoftware to see the web application.