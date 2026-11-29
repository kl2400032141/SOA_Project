# SmartHire – Microservices-Based Recruitment Platform

SmartHire is a microservices-based job recruitment platform developed using **Spring Boot and Spring Cloud**. It provides independent services for authentication, job management, application processing, and recruitment management.

The project follows a distributed architecture where each service handles a specific business responsibility. Docker is used to containerize the microservices for easier deployment and management.

## Features

- **User Authentication:** User registration and login.
- **Job Management:** Create and retrieve job postings.
- **Application Management:** Submit and manage job applications.
- **Recruitment Management:** Manage recruitment-related operations.
- **Service Discovery:** Eureka Server for service registration and discovery.
- **API Gateway:** Centralized entry point for routing client requests.
- **Containerization:** Docker images and containers for individual microservices.

## System Architecture

The project consists of six independent microservices:

| Service | Responsibility | Internal Port | Host Port |
|---|---|---:|---:|
| Eureka Server | Service discovery and registration | 8761 | 8762 |
| API Gateway | Routes incoming client requests | 8085 | 8101 |
| Auth Service | Registration and login | 8081 | 8104 |
| Job Service | Job posting and retrieval | 8082 | 8102 |
| Application Service | Job application management | 8083 | 8100 |
| Recruitment Service | Recruitment management | 8084 | 8103 |

### Architecture Flow

```text
                 Client
                   |
                   v
              API Gateway
                :8085
                   |
       +-----------+-----------+
       |           |           |
       v           v           v
   Auth Service  Job Service  Application
     :8081        :8082        Service
                                 :8083
       |           |             |
       +-----------+-------------+
                   |
                   v
           Recruitment Service
                  :8084

              Eureka Server
                  :8761
          (Service Discovery)
```

## Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 17, Spring Boot |
| Microservices | Spring Cloud |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Authentication | JWT |
| Containerization | Docker, Docker Desktop |
| Build Tool | Maven |
| Development Environment | Eclipse IDE |

## Docker Implementation

Each Spring Boot microservice is packaged into an independent Docker image.

### Dockerfile

The following Dockerfile is used as the base configuration for the services. Change the exposed port according to the service.

```dockerfile
FROM amazoncorretto:17

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Dockerization Workflow

1. Build the Spring Boot application using Maven.
2. Generate the executable JAR file.
3. Create a Dockerfile in the project directory.
4. Build a Docker image.
5. Run the image as a Docker container.
6. Verify the running containers using Docker commands.

### Build Docker Images

Run the following commands from the respective microservice directories:

```bash
docker build -t smarthire-eureka-server .
docker build -t smarthire-api-gateway .
docker build -t smarthire-auth-service .
docker build -t smarthire-job-service .
docker build -t smarthire-application-service .
docker build -t smarthire-recruitment-service .
```

### Run Docker Containers

```bash
docker run -d --name eureka-server -p 8762:8761 smarthire-eureka-server

docker run -d --name api-gateway -p 8101:8085 smarthire-api-gateway

docker run -d --name auth-service -p 8104:8081 smarthire-auth-service

docker run -d --name job-service -p 8102:8082 smarthire-job-service

docker run -d --name application-service -p 8100:8083 smarthire-application-service

docker run -d --name recruitment-service -p 8103:8084 smarthire-recruitment-service
```

### Useful Docker Commands

| Command | Description |
|---|---|
| `docker images` | List available Docker images |
| `docker ps` | View running containers |
| `docker ps -a` | View all containers |
| `docker logs <container-name>` | View container logs |
| `docker stop <container-name>` | Stop a container |
| `docker start <container-name>` | Start an existing container |
| `docker build -t <image-name> .` | Build a Docker image |

## ⚙️ Installation and Setup

### Prerequisites

Install the following tools:

- Java 17
- Maven
- PostgreSQL
- Docker Desktop
- Eclipse IDE

### Step 1: Clone the Repository

```bash
git clone <your-repository-url>
```

### Step 2: Configure the Database

Install and start PostgreSQL.

Configure the database URL, username, and password in the respective Spring Boot `application.properties` files.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

**Docker note:** When PostgreSQL runs directly on your Windows host, a container cannot access it through `localhost`. Use `host.docker.internal` as the database hostname and ensure PostgreSQL accepts the connection.

### Step 3: Build the Services

Navigate to each microservice directory and execute:

```bash
mvn clean package -DskipTests
```

If test compilation dependencies are unavailable, you can use:

```bash
mvn clean package -Dmaven.test.skip=true
```

### Step 4: Build and Run Docker Containers

Build the images and start the containers using the Docker commands provided above.

### Step 5: Verify Containers

```bash
docker ps
```

Check the container status and port mappings.

## Application Access

| Component | URL |
|---|---|
| Eureka Dashboard | http://localhost:8762 |
| API Gateway | http://localhost:8101 |
| Auth Service | http://localhost:8104 |
| Job Service | http://localhost:8102 |
| Application Service | http://localhost:8100 |
| Recruitment Service | http://localhost:8103 |

Actual API endpoints depend on the controller mappings configured in each service.

## Project Objectives

- Understand microservices architecture and distributed application development.
- Implement service discovery using Netflix Eureka.
- Manage service communication through an API Gateway.
- Implement authentication using JWT.
- Containerize Spring Boot applications using Docker.
- Understand independent deployment and management of microservices.

## Future Enhancements

- Docker Compose for managing all services together.
- Centralized configuration management.
- CI/CD pipeline integration.
- Kubernetes deployment and orchestration.
- Monitoring and centralized logging.
- Improved service-to-service communication and fault tolerance.


B.Tech – Computer Science and Engineering

KL University
