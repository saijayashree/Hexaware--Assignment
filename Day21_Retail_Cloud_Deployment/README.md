# Day 21 – Set 1: Retail Application Deployment on Cloud

This sample uses **AWS as the primary architecture** and maps each component to Azure. It includes an architecture diagram, service comparison, service-model notes, a multi-stage Dockerfile and a local Docker Compose setup.

## Scenario from the assignment
A retailer hosts a Java order-management application and MySQL 8.4 LTS database in the cloud, with a peak load of 5,000 concurrent users during sales events.

## Architecture
See `ARCHITECTURE.md`. The cloud design uses an Application Load Balancer, scalable application containers, managed MySQL, object storage and monitoring. For a production design, size and load-test the application tier and database for the expected peak.

## Run locally
Requirements: Docker Desktop with Docker Compose.

From this folder:
```bash
docker compose up --build
```

Check the application:
- `http://localhost:8080/` – app response
- `http://localhost:8080/health/db` – checks the MySQL connection

Stop:
```bash
docker compose down
```

Remove the local database volume too (this deletes the local sample database data):
```bash
docker compose down -v
```

## Files
- `ARCHITECTURE.md` – architecture diagram, AWS/Azure mapping and service model.
- `Dockerfile` – multi-stage build; runtime runs as a non-root user.
- `docker-compose.yml` – starts Java app and MySQL 8.4 locally.
- `app/` – small Spring Boot application with a database health endpoint.

The local Compose setup demonstrates connectivity. It is not a production deployment and does not provision AWS or Azure resources.

## Refund Validation Feature

### Purpose
This feature validates refund requests before processing.

### Validation Rules
1. Refund amount must be greater than zero.
2. Refund amount must not exceed the original payment.
3. Invalid refund requests are rejected.
4. Valid refund requests are accepted.

### Testing
Refund validation is tested using valid, invalid,
and zero refund test cases.