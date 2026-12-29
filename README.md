# Stripe Provider Service

Spring Boot microservice from the payment processing project.

## Tech stack
- Java and Spring Boot
- Maven
- REST APIs

## Project structure
Source code is under `src/main/java`; application configuration and database migration scripts (where applicable) are under `src/main/resources`.

## Configuration and secrets
Do not commit real credentials, API keys, webhook secrets, database passwords, or HMAC keys.

Sensitive values in the supplied configuration have been replaced with Spring environment-variable placeholders. Set the required environment variables in your local run configuration or deployment environment before starting the service. Do not put real values in this README or commit them.

## Run
Use the Maven wrapper from this directory:

Windows PowerShell:
```powershell
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

macOS/Linux:
```bash
./mvnw clean test
./mvnw spring-boot:run
```

Review the active Spring profile and required environment variables before running.
