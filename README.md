# Expense Tracker API

A secure, full-stack expense tracking application built with Spring Boot, featuring JWT-based authentication and a clean REST API architecture. Includes a lightweight HTML/CSS/JS frontend for managing personal expenses.

## Features

- **Secure Authentication** — User registration and login with BCrypt password hashing
- **JWT-based Authorization** — Stateless authentication using JSON Web Tokens
- **Expense Management** — Full CRUD operations (Create, Read, Update, Delete) for expenses
- **Ownership Enforcement** — Users can only access and modify their own expenses
- **Clean Error Handling** — Consistent, structured JSON error responses via global exception handling
- **Multi-Environment Support** — Profile-based configuration for local development (MySQL) and production (PostgreSQL)
- **CORS Configured** — Ready to connect with a separately hosted frontend

## Tech Stack

**Backend**
- Java 21
- Spring Boot 4.1.0
- Spring Security 6 (JWT authentication)
- Spring Data JPA / Hibernate
- MySQL (local development)
- PostgreSQL (production)
- Lombok
- Maven

**Frontend**
- HTML5 / CSS3
- Vanilla JavaScript (Fetch API)

## Architecture

com.project1.demo
├── config/ # Security and CORS configuration
├── controller/ # REST API endpoints
├── dto/ # Request/response data transfer objects
├── entity/ # JPA entities (database models)
├── exception/ # Custom exceptions and global exception handler
├── repositories/ # Spring Data JPA repositories
├── security/ # JWT utilities and authentication filter
└── service/ # Business logic layer


The application follows a standard layered architecture:

Controller → Service → Repository → Database
↓
DTOs (never expose entities directly)


## Authentication Flow

1. User registers via `/api/auth/register` — password is hashed with BCrypt before storage
2. User logs in via `/api/auth/login` — credentials are verified, a JWT is issued
3. Client includes the JWT in the `Authorization: Bearer <token>` header on all subsequent requests
4. A custom filter (`JwtAuthFilter`) validates the token on every request and populates the Spring Security context
5. Protected endpoints use the authenticated user's identity to enforce ownership rules

## API Endpoints

### Auth (public)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Log in and receive a JWT |

### Expenses (requires JWT)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/expenses` | Get all expenses for the logged-in user |
| POST | `/api/expenses` | Create a new expense |
| PUT | `/api/expenses/{id}` | Update an existing expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |

All expense endpoints require an `Authorization: Bearer <token>` header.

## Getting Started

### Prerequisites

- Java 21
- Maven
- MySQL (for local development)

### Setup

1. Clone the repository
```bash
   git clone https://github.com/jasmndll/Expense-Tracker.git
   cd Expense-Tracker
```

2. Create the local database
```sql
   CREATE DATABASE expense_tracker;
```

3. Configure your local environment — copy the example properties files and fill in your own values:
```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   cp src/main/resources/application-dev.properties.example src/main/resources/application-dev.properties
```
   Update `application-dev.properties` with your MySQL username and password.

4. Build and run
```bash
   mvn clean install
   mvn spring-boot:run
```

   The API will be available at `http://localhost:8080`

### Running the Frontend

The frontend is a static HTML/CSS/JS app located in a separate folder. Serve it with any static file server (e.g., VS Code's Live Server extension) and ensure the backend is running — CORS is pre-configured for `http://localhost:5500`.

## Environment Variables (Production)

| Variable | Description |
|----------|--------------|
| `JWT_SECRET` | Secret key used to sign JWTs |
| `DATABASE_URL` | PostgreSQL connection URL |
| `DATABASE_USERNAME` | Database username |
| `DATABASE_PASSWORD` | Database password |

## Security Notes

- Passwords are never stored in plain text — hashed using BCrypt
- JWTs are stateless; no server-side session storage
- All expense endpoints enforce per-user ownership checks
- Secrets are excluded from version control via `.gitignore`

## Learning Context

This project was built as a hands-on exercise to understand Inversion of Control, Dependency Injection, REST API design principles, and JWT-based authentication in a real, working Spring Boot application.
