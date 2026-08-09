# Bank Management System

A Spring Boot REST API for a banking system, reorganized into the standard Maven/Spring Boot project layout and prepared for Railway deployment.

## Features

- User registration and login
- JWT authentication
- Customer bank accounts
- Deposit and withdraw money
- Transfer between accounts
- Transaction history
- MySQL persistence
- Swagger/OpenAPI documentation
- Spring Boot Actuator health check
- Dockerfile for deployment
- Railway config-as-code
- Docker Compose for local MySQL

## Tech Stack

- Java 21
- Spring Boot 3.5.16
- Spring Security
- Spring Data JPA
- JWT (JJWT)
- MySQL
- Maven
- Docker

## Project Structure

```text
src/main/java/com/qj/bank/
├── BankManagementApplication.java
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── security/
└── service/
```

## Run Locally

```bash
docker compose up -d
mvn spring-boot:run
```

Open:

- Home: `http://localhost:8080/`
- Swagger: `http://localhost:8080/swagger-ui.html`
- Health: `http://localhost:8080/actuator/health`

## Railway

Read `RAILWAY_DEPLOY.md` for the exact deployment steps and environment variables.

## API Flow

- Register: `POST /api/auth/register`
- Login: `POST /api/auth/login`
- Create account: `POST /api/accounts`
- List accounts: `GET /api/accounts`
- Deposit: `POST /api/accounts/{id}/deposit`
- Withdraw: `POST /api/accounts/{id}/withdraw`
- Transfer: `POST /api/accounts/transfer`
- Transactions: `GET /api/accounts/{id}/transactions`

## Author

Qusay Jaz
