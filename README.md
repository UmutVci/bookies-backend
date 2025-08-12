# 📚 Book App Backend – Build & Run Guide

## Overview
This repository contains the **backend** of the Book App project, implemented with **Spring Boot**.  
It provides RESTful APIs and uses a PostgreSQL database for data storage.  
The backend can be built with Maven and run either locally or inside Docker.

---

## 1. Clone the Repository
```bash
git clone https://github.com/UmutVci/bookies-backend.git
cd bookies-backend
```

## 2. Build the Backend with Maven
Ensure that Java 17+ and Maven are installed.
Run the following command in the project root:

```
mvn clean install
```

## 3. Run with Docker
The project includes a Dockerfile and a docker-compose.yml to run the backend along with PostgreSQL.

Requirements:
Docker installed locally

Docker Compose installed locally

Start the system:
```
docker-compose up --build
```
This will:

Build the Docker image for the backend

Start the backend container

Start a PostgreSQL container and connect it to the backend

## 4. Database Configuration
The PostgreSQL database will be initialized with:

Database name: bookapp

Username: postgres

Password: postgres

The backend connects to the database via the container name db
(set in the SPRING_DATASOURCE_URL environment variable).

## 5. Accessing the Backend
Once started, the backend will be available at:
```
http://localhost:8080
```

## 6. API Documentation (Swagger UI)
When the backend is running, the Swagger UI for API documentation is available at:
```
http://localhost:8080/swagger-ui.html
```

## 7. Project Documentation
For detailed system architecture, design decisions, and implementation details, please refer to the documentation file:

[Bookies.pdf](https://github.com/user-attachments/files/21736504/Bookies.pdf)

