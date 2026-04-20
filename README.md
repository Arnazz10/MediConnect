# MediConnect - Healthcare RESTful Microservice

MediConnect is a backend microservice that simulates a healthcare platform where doctors and patients can be managed, appointments can be booked safely, and health records can be stored with role-based access.

It is built with Java 17 and Spring Boot using production-style backend patterns: layered architecture, JWT authentication, transactional integrity, JPA specifications, and containerized deployment.

---

## Tech Stack

- **Language & Build**: Java 17, Maven
- **Framework**: Spring Boot
- **Security**: Spring Security, JWT (stateless auth), role-based authorization
- **Data Layer**: Spring Data JPA, Hibernate, MySQL
- **API Documentation**: Swagger/OpenAPI (`springdoc-openapi`)
- **Containerization**: Docker, Docker Compose

---

## Architecture

The service follows a clean layered architecture:

```mermaid
flowchart TD
    C[Client Apps<br/>Postman / Frontend] --> A[REST Controllers]
    A --> S[Service Layer<br/>Business Logic]
    S --> R[Repository Layer<br/>Spring Data JPA]
    R --> D[(MySQL Database)]

    A --> SEC[Spring Security Filter Chain]
    SEC --> JWT[JWT Validation]
    JWT --> A

    S --> CC[Concurrency Control<br/>@Transactional + @Version + Unique Constraint]
    S --> SPEC[Dynamic Filters<br/>JPA Specifications + Pagination]
```

1. **Controller Layer** (`controller`)
   - Exposes REST endpoints.
   - Handles request/response contracts.
   - Applies endpoint-level role access checks.

2. **Service Layer** (`service`)
   - Encapsulates business logic.
   - Handles booking rules, validation flow, and orchestration.
   - Uses transactional boundaries for consistency.

3. **Repository Layer** (`repository`)
   - Handles data access via Spring Data JPA repositories.
   - Uses `JpaSpecificationExecutor` for dynamic patient filtering.

4. **Domain/Entity Layer** (`entity`)
   - Models core healthcare data:
     - `Doctor`
     - `Patient`
     - `Appointment`
     - `HealthRecord`
     - `UserAccount`

5. **Security Layer** (`security`, `config`)
   - JWT generation/validation.
   - Authentication filter and security chain.
   - Role-driven API authorization (`ADMIN`, `DOCTOR`, `PATIENT`).

---

## Core Features

### 1) Authentication & Authorization
- Register/Login APIs:
  - `POST /api/auth/register`
  - `POST /api/auth/login`
- JWT token-based authentication for all protected endpoints.
- Role-based access control:
  - `ROLE_ADMIN`
  - `ROLE_DOCTOR`
  - `ROLE_PATIENT`

### 2) Doctor Management (CRUD)
- Create, read, update, and delete doctors.
- Admin-controlled mutating operations.

### 3) Patient Management (CRUD + Search)
- Full patient CRUD APIs.
- Pagination and filtering by:
  - name
  - gender
  - min age / max age
- Powered by Spring Data JPA Specifications.

### 4) Appointment Booking with Concurrency Safety
- Appointment booking endpoint with conflict prevention.
- Uses:
  - `@Transactional` booking flow
  - optimistic locking via `@Version`
  - DB-level unique constraint on `(doctor_id, appointment_time)`
- Prevents double-booking under concurrent requests.

### 5) Health Records
- Create health records for patients.
- Fetch records by patient id.
- Access controlled through roles.

### 6) API Documentation
- Swagger UI available at:
  - `/swagger-ui.html`
- OpenAPI docs:
  - `/api-docs`
  - `/v3/api-docs`

---

## Project Structure

```text
src/main/java/com/mediconnect
|- config
|- controller
|- dto
|- entity
|- repository
|- security
|- service
|- specification
```

---

## How to Run

### Prerequisites
- Java 17
- Maven
- Docker + Docker Compose (recommended for MySQL)

### Option A: Run with local app + Docker MySQL

1. Start MySQL:
   ```bash
   docker compose up -d mysql
   ```
2. Run Spring Boot app:
   ```bash
   mvn spring-boot:run
   ```

### Option B: Run full stack via Docker

```bash
mvn clean package -DskipTests
docker compose up --build
```

---

## Configuration

Application uses environment-driven config from `application.yml`.

Important variables:

- `DB_HOST` (default: `localhost`)
- `DB_PORT` (default: `3306`)
- `DB_NAME` (default: `mediconnect`)
- `DB_USER` (default: `root`)
- `DB_PASS` (default: `root`)
- `JWT_SECRET`
- `JWT_EXPIRATION_MS` (default: `86400000`)
- `SERVER_PORT` (default: `8080`)

---

## How to Use the APIs

1. Register a user with desired role.
2. Login and get JWT token.
3. Pass token in header:
   ```text
   Authorization: Bearer <token>
   ```
4. Access protected endpoints based on role permissions.

---

## Example API Flow

1. Register admin/doctor/patient user.
2. Login and copy JWT.
3. Create doctor records (admin).
4. Create patient records (admin/doctor).
5. Book appointment (patient/admin).
6. Create and view health records (doctor/admin/patient according to access).

---

## Why This Project Matters

MediConnect demonstrates practical backend engineering skills relevant to real health-tech systems:

- secure authentication and authorization
- robust REST API design
- transactional consistency and concurrency handling
- scalable data querying with specifications and pagination
- clean architecture and maintainable code organization
- deployment-ready container setup

---

## Future Enhancements

- Refresh token support
- Audit logging
- Appointment cancellation/reschedule policies
- Unit and integration tests for business flows
- CI/CD pipeline with automated checks
