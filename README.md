# MediConnect - Healthcare RESTful Microservice

MediConnect is a Java 17 + Spring Boot microservice that mimics a health-tech backend platform.

## Stack
- Java 17
- Spring Boot
- Spring Security (JWT + role-based access)
- Spring Data JPA + Hibernate
- MySQL
- Maven
- Docker
- Swagger/OpenAPI

## Key Features
- Doctor and Patient management with full CRUD REST APIs.
- JWT authentication (`/api/auth/register`, `/api/auth/login`) with `ROLE_ADMIN`, `ROLE_DOCTOR`, `ROLE_PATIENT`.
- Appointment booking with race-condition protection using:
  - `@Transactional` booking flow.
  - optimistic locking (`@Version`) on appointment rows.
  - unique DB constraint on doctor + appointment time.
- Patient listing with pagination and filtering (name, gender, age range) using Spring Data JPA Specifications.
- Health record APIs for patient-specific records.
- Swagger UI docs at `/swagger-ui.html`.

## Run Locally
1. Start MySQL:
   - via Docker: `docker compose up -d mysql`
2. Run app:
   - `mvn spring-boot:run`

## Full Docker Run
```bash
mvn clean package -DskipTests
docker compose up --build
```

## API Notes
- All non-auth endpoints require `Authorization: Bearer <token>`.
- Register users with desired role first, then use JWT token for protected resources.
