# Workout Tracker API

A RESTful backend API built with Spring Boot for managing workout plans, tracking exercise progress, and generating fitness reports.

> Project based on the [Fitness Workout Tracker](https://roadmap.sh/projects/fitness-workout-tracker) challenge from roadmap.sh

---

## Tech Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Security + JWT** — authentication and authorization
- **Spring Data JPA + Hibernate** — ORM and database access
- **PostgreSQL** — relational database
- **Flyway** — database migrations and versioning
- **Lombok** — boilerplate reduction

---

## Getting Started

### Prerequisites

- Java 21+
- PostgreSQL running locally
- Maven

### Setup

1. Clone the repository

```bash
git clone https://github.com/abdalla-h-SK/workout-tracker.git
cd workout-tracker
```

2. Create a PostgreSQL database

```sql
CREATE DATABASE workout_tracker;
```

3. Configure your environment in `src/main/resources/application.yml`

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/workout_tracker
    username: your_db_username
    password: your_db_password
```

4. Run the application

```bash
mvn spring-boot:run
```

Flyway will automatically run the migration script on startup and create all tables. The exercise seeder will populate the exercises table on first launch.

---

## Authentication

This API uses **JWT (JSON Web Token)** based authentication.

### How it works

1. The user registers via `POST /api/v1/auth/register` with their name, email and password. The password is hashed using BCrypt before being stored — the plain text password is never persisted.

2. The user logs in via `POST /api/v1/auth/login` with their email and password. If the credentials are valid, the server returns a signed access token and a refresh token.

3. For every subsequent request to a protected endpoint, the client must include the access token in the `Authorization` header:

```
Authorization: Bearer <your_token_here>
```

4. The server intercepts every request through a JWT filter that sits before Spring Security's authentication chain. The filter extracts the token, validates the signature, checks expiry, and loads the user from the database. If everything checks out, the user is authenticated for that request.

5. Tokens are stateless — the server does not store sessions. All the information needed to authenticate the user is encoded inside the token itself, including their email and role.

6. Token revocation is handled through a `token` table in the database. When a user logs out, their token is marked as revoked. The JWT filter checks this table on every request to ensure revoked tokens are rejected even if they haven't expired yet.

7. When the access token expires, the client can call `POST /api/v1/auth/refresh-token` with the refresh token to get a new access token without having to log in again.

Every endpoint except `/api/v1/auth/register`, `/api/v1/auth/login` and `/api/v1/auth/refresh-token` requires a valid JWT. Users can only access their own data — ownership is enforced at the service layer on every operation.

---

## Project Structure

```
com.tracker.workout_tracker
├── exercise        — exercise entity, seeder, service, controller
├── workout         — workout plan entity, service, controller
├── log             — workout log entity, service, controller
├── report          — report service and controller
└── exception       — global exception handler and error response DTO
```

---

## API Overview

### Auth
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/v1/auth/register` | Create a new account | No |
| POST | `/api/v1/auth/login` | Log in and receive JWT | No |
| POST | `/api/v1/auth/refresh-token` | Get a new access token using refresh token | No |

### Exercises
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/api/exercises` | List all exercises (filter by category or muscle group) | Yes |
| GET | `/api/exercises/{id}` | Get a single exercise | Yes |

### Workout Plans
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/workouts` | Create a workout plan | Yes |
| GET | `/api/workouts` | List your workout plans (filter by status, paginated) | Yes |
| GET | `/api/workouts/{id}` | Get a workout plan | Yes |
| PUT | `/api/workouts/{id}` | Update a workout plan | Yes |
| PATCH | `/api/workouts/{id}/status` | Update plan status only | Yes |
| DELETE | `/api/workouts/{id}` | Delete a workout plan | Yes |

### Workout Logs
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/workouts/{id}/log` | Log a completed workout session | Yes |
| GET | `/api/workouts/{id}/logs` | Get all logs for a specific plan | Yes |
| GET | `/api/workouts/logs` | Get all your completed logs (paginated) | Yes |

### Reports
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/api/reports/progress` | Progress report for a specific exercise over time | Yes |
| GET | `/api/reports/summary` | Overall summary — total workouts, volume, streaks | Yes |

---

## Key Design Decisions

**Feature-based package structure** — each feature (exercise, workout, log, report) owns its entity, repository, service, and controller in one place rather than grouping by layer. Easier to navigate and scale.

**Two-phase workout model** — a `WorkoutPlan` represents what you intend to do. A `WorkoutLog` represents what you actually did. This separation is what makes progress reports meaningful — you can track planned vs actual performance over time.

**JPA Auditing** — `createdBy` and `lastModifiedBy` fields are populated automatically from the security context via `AuditorAware`. No need to manually pass the user into every service method for ownership tracking.

**Flyway over Hibernate DDL** — Hibernate is set to `validate` mode only. Flyway owns the schema through versioned migration scripts. This ensures database changes are tracked, repeatable, and safe in any environment.

**Indexes** — composite indexes on `(created_by, status)` and `(created_by, completed_at)` are added to directly serve the most common filtered queries without full table scans.

---

## Testing with Postman

Recommended order to avoid dependency issues:

1. `POST /api/v1/auth/register` — create your account
2. `POST /api/v1/auth/login` — get your JWT access token
3. Add the token to Postman's `Authorization` header as `Bearer <token>`
4. `GET /api/exercises` — verify the seeder ran and grab some exercise IDs
5. `POST /api/workouts` — create a workout plan using those IDs
6. `POST /api/workouts/{id}/log` — log a completed session
7. `GET /api/reports/summary` — verify the report with a date range

---

## Project URL

[https://roadmap.sh/projects/fitness-workout-tracker](https://roadmap.sh/projects/fitness-workout-tracker)

---

## License

MIT
