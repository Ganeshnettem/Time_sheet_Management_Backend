
# Timesheet Backend (Spring Boot)

**Stack**: Spring Boot 3.3, Java 17, JPA, H2 (dev), Springdoc (Swagger).

## Run
```bash
./mvnw spring-boot:run
# or with Java/Maven installed:
mvn spring-boot:run
```
App runs on `http://localhost:8080`  
Swagger UI: `http://localhost:8080/swagger-ui.html`  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:timesheet`)

## REST Endpoints (base `/api`)
- `GET /employees`, `GET /employees/{id}`, `POST /employees`, `PUT /employees/{id}`, `DELETE /employees/{id}`
- `GET /projects`, `POST /projects`, `PUT /projects/{id}`, `DELETE /projects/{id}`
- `GET /tasks`, `POST /tasks`, `PUT /tasks/{id}`, `DELETE /tasks/{id}`
- `GET /time-entries`, `POST /time-entries`, `PUT /time-entries/{id}`, `DELETE /time-entries/{id}`
- `GET /reports/summary?employeeId=1&start=2025-09-01&end=2025-09-07`

## CORS
Allowed origin: `http://localhost:5173` (Vite). Adjust in `application.yml`.

## Next steps
- Switch DB to Postgres/MySQL for prod.
- Add auth (JWT/OAuth2) and role-based access.
- Add pagination & search; constraints (e.g., overlapping entries).
- Replace frontend mock data with API calls.
