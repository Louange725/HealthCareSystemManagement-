# Healthcare Management System API

A Spring Boot REST API starter for hospital and medical appointment management.

## Included
- Patient self-registration and login using JWT.
- BCrypt password hashing.
- Role-based access: ADMIN, DOCTOR, NURSE, RECEPTIONIST, PATIENT.
- Department and doctor endpoints.
- Appointment requests, status changes, and role-protected listing.
- Medical record creation and patient record retrieval.
- Request validation, global error responses, PostgreSQL/JPA, Swagger UI.
- OAuth2 client dependency and Google login configuration placeholders.

## Requirements
- Java 21
- PostgreSQL
- IntelliJ IDEA or another Java IDE
- Maven (the included Maven wrapper can be used on Windows: `mvnw.cmd`)

## Run locally
1. Create a PostgreSQL database:
   ```sql
   CREATE DATABASE healthcare_db;
   ```
2. Open `src/main/resources/application.properties`.
3. Set your PostgreSQL password using `DB_PASSWORD` or replace `change_me`.
4. Use a long random `JWT_SECRET` (at least 32 bytes).
5. Run:
   ```bash
   ./mvnw spring-boot:run
   ```
   On Windows PowerShell:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

## Authentication
- `POST /api/auth/register` creates a PATIENT account only. It never accepts a role from the client.
- `POST /api/auth/login` returns a JWT.
- Send `Authorization: Bearer <token>` to protected endpoints.
- Create initial ADMIN/DOCTOR/NURSE/RECEPTIONIST accounts through a trusted database/admin provisioning process; do not expose public role assignment.

## Main endpoints
| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/departments` | Public |
| POST/PUT/DELETE | `/api/departments` | ADMIN |
| GET | `/api/doctors` | Public |
| POST | `/api/doctors` | ADMIN |
| POST | `/api/appointments` | PATIENT |
| GET | `/api/appointments/mine` | PATIENT |
| GET | `/api/appointments/doctor/mine` | DOCTOR |
| GET | `/api/appointments` | ADMIN, DOCTOR, NURSE, RECEPTIONIST |
| PATCH | `/api/appointments/{id}/status?status=APPROVED` | ADMIN, DOCTOR, RECEPTIONIST |
| POST | `/api/medical-records` | DOCTOR |
| GET | `/api/medical-records/mine` | PATIENT |
| GET | `/api/medical-records/patient/{patientId}` | ADMIN, DOCTOR, NURSE |

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Google OAuth2
Set `GOOGLE_CLIENT_ID` and `GOOGLE_CLIENT_SECRET` environment variables and register
`http://localhost:8080/login/oauth2/code/google` as an authorized redirect URI in Google Cloud.
The current OAuth2 callback is a demonstration endpoint. A production-ready custom OAuth2
success handler that provisions/links users and issues this application's JWT still needs to
be implemented.

## Important project notes
This is a runnable learning baseline, not a certified production healthcare system.
Before real use, add:
- A proper OAuth2 user service and success handler that links accounts safely and issues JWTs.
- Admin-only staff provisioning and secure initial-admin setup.
- Strong resource-level authorization (patient ownership, doctor assignment, nurse scope) for every
  medical record and appointment operation.
- DTO response models to avoid exposing entity relationships/password hashes.
- Pagination/sorting, audit logs, database migrations (Flyway), concurrency-safe appointment
  conflict prevention, and comprehensive integration/security tests.
- HTTPS, secret management, backups, privacy controls, and applicable healthcare compliance review.

Do not use real patient data in development or demonstrations.
