# Match Odds REST API

## Tech Stack
- Java 17
- Spring Boot 3
- PostgreSQL
- JPA / Hibernate
- Docker
- Swagger (OpenAPI)

## Architecture
Clean Architecture:
- domain
- application
- infrastructure
- presentation

## Run with Docker

mvn clean package

docker-compose up --build

API: http://localhost:8080

Swagger: http://localhost:8080/swagger-ui.html

## API Endpoints

For Matches:

POST /api/matches

GET /api/matches

GET /api/matches/{id}

DELETE /api/matches/{id}

For Match Odds:

POST /api/odds

GET /api/odds

GET /api/odds/{id}

DELETE /api/odds/{id}

## Database
PostgreSQL running in Docker container.

## Validation
Jakarta Validation used for input validation.

## Error Handling
GlobalExceptionHandler returns structured JSON errors.
