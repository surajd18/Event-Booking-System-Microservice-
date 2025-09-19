# Docker Deployment Guide for Microservices Project

This document provides step-by-step instructions to build and run all microservices, API Gateway, and Service Registry using **Docker**.

---

## 1. Prerequisites
- Install [Docker](https://docs.docker.com/get-docker/)  
- Install [Maven](https://maven.apache.org/) (if you want to build locally)  
- Ensure ports **8761** (Eureka) and **8765** (API Gateway) are available  

---

## 2. Build Spring Boot Applications
Before building Docker images, package all services into `.jar` files.

```bash
./mvnw clean package -DskipTests
```

This command compiles and packages the project while skipping tests.

---

## 3. Create Docker Network
All services will communicate through a common Docker network:

```bash
docker network create spring-net
```

---

## 4. Service Registry (Eureka Server)
### Build Image:
```bash
docker build -t service-registry .
```

### Run Container:
```bash
docker run -d --name service-registry --network spring-net -p 8761:8761 service-registry
```

📌 **Runs on:** [http://localhost:8761](http://localhost:8761)  

---

## 5. User Service
### Build Image:
```bash
docker build -t user-service .
```

### Run Container:
```bash
docker run -d --name user-service --network spring-net -e SPRING_PROFILES_ACTIVE=docker user-service
```

---

## 6. Event Service
### Build Image:
```bash
docker build -t event-service .
```

### Run Container:
```bash
docker run -d --name event-service --network spring-net -e SPRING_PROFILES_ACTIVE=docker event-service
```

---

## 7. Payment Service
### Build Image:
```bash
docker build -t payment-service .
```

### Run Container:
```bash
docker run -d --name payment-service --network spring-net -e SPRING_PROFILES_ACTIVE=docker payment-service
```

---

## 8. Booking Service
### Build Image:
```bash
docker build -t booking-service .
```

### Run Container:
```bash
docker run -d --name booking-service --network spring-net -e SPRING_PROFILES_ACTIVE=docker booking-service
```

---

## 9. API Gateway
### Build Image:
```bash
docker build -t api-gateway .
```

### Run Container:
```bash
docker run -d --name api-gateway --network spring-net -p 8765:8765 -e SPRING_PROFILES_ACTIVE=docker api-gateway
```

📌 **Runs on:** [http://localhost:8765](http://localhost:8765)  

---

## 10. Container Management
- Check running containers:
  ```bash
  docker ps
  ```

- Stop a container:
  ```bash
  docker stop <container_name>
  ```

- Remove a container:
  ```bash
  docker rm <container_name>
  ```

- Remove all containers and images (⚠️ caution):
  ```bash
  docker system prune -a
  ```

---

✅ Now, all services are up and running inside Docker containers, communicating through **spring-net** network with Eureka Service Registry and API Gateway.
