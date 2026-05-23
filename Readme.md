# Git hub repo: https://github.com/shanklesh/shanklesh-family-league.git

# Family League Backend System

./mvnw spring-boot:run

# swagger: http://localhost:8080/swagger-ui.html

## Business Requirements & Technical Design

**Version 1.0**

---

# 1. Project Overview

## 1.1 Purpose

The purpose of the Family League platform is to provide a backend system where family members and friends can:

- Predict outcomes of sports leagues and matches
- Compete with each other through points and leaderboards
- Participate across multiple leagues and seasons
- Receive notifications and alerts
- Track rankings and historical performance

This platform focuses only on the Backend Service Layer.
Frontend/UI applications are outside the current scope.

---

# 2. Platform Vision

The platform should support:

- Multiple leagues
- Multiple seasons per league
- Match-level predictions
- League-level predictions
- Async leaderboard calculation
- Secure role-based APIs
- Email notifications
- Audit tracking
- Soft delete support
- Prediction locking mechanism

---

# 3. Recommended Tech Stack

## 3.1 Backend

- Java 21
- Spring Boot 3.x

## 3.2 Database

- PostgreSQL

### Why PostgreSQL?

Recommended over MySQL because:

- Better JSON support
- Better concurrency handling
- Strong transactional integrity
- Advanced indexing support
- Better support for analytical queries
- Excellent compatibility with Spring Boot & Hibernate

---

## 3.3 Security

- Spring Security
- JWT Authentication
- RBAC (Role Based Access Control)

---

## 3.4 ORM & Persistence

- Spring Data JPA
- Hibernate ORM

---

## 3.5 Migrations

- Flyway

---

## 3.6 Async Processing

- Spring Async
- RabbitMQ (optional future enhancement)

---

## 3.7 Email

- Spring Mail
- SMTP Integration

---

## 3.8 Documentation

- Swagger/OpenAPI
- Postman Collection

---

# 4. High Level Architecture

```text
                +----------------------+
                |   Client / Frontend  |
                +----------+-----------+
                           |
                           v
                +----------------------+
                |   API Gateway Layer  |
                +----------+-----------+
                           |
                           v
                +----------------------+
                | Spring Boot Backend  |
                +----------------------+
                 |    |      |      |
                 |    |      |      |
                 v    v      v      v
           Auth  League  Match  Prediction
           RBAC  Module  Module Module

                 |             |
                 +------+------+
                        |
                        v
               +----------------+
               | PostgreSQL DB  |
               +----------------+

                        |
                        v
               +----------------+
               | Email Service  |
               +----------------+
```

---

# 5. Core Modules

## 5.1 Authentication Module

### Responsibilities

- Login
- JWT generation
- Token validation
- Role handling
- Password encryption

### Roles

- ADMIN
- USER

---

## 5.2 User Module

### Features

- Register user
- Update profile
- Upload avatar
- Manage account status
- View prediction history

---

## 5.3 League Module

### Features

- Create league
- Create season
- Create teams
- Create schedule
- Close league
- Publish results

---

## 5.4 Match Module

### Features

- Match scheduling
- Match lock timing
- Toss result
- Match result
- Player of the match result

---

## 5.5 Prediction Module

### Features

- Match predictions
- League predictions
- Prediction locking
- Visibility restrictions

---

## 5.6 Leaderboard Module

### Features

- Point calculations
- Ranking generation
- Async recalculation
- Season rankings

---

## 5.7 Notification Module

### Features

- Email reminders
- Bulk communication
- Admin alerts
- Match reminders

---

## 5.8 Audit Module

### Features

- Track all updates
- Capture old/new values
- Capture timestamps
- Capture performed-by user

---

# 6. Recommended Project Structure

```text
family-league-backend/
│
├── src/main/java/com/familyleague
│
├── config/
│   ├── SecurityConfig
│   ├── SwaggerConfig
│   ├── AsyncConfig
│   └── MailConfig
│
├── auth/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│   └── security/
│
├── user/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│   └── mapper/
│
├── league/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│   └── mapper/
│
├── match/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│   └── mapper/
│
├── prediction/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│   └── mapper/
│
├── leaderboard/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   └── entity/
│
├── notification/
│   ├── service/
│   ├── email/
│   ├── scheduler/
│   └── template/
│
├── audit/
│   ├── entity/
│   ├── listener/
│   └── service/
│
├── common/
│   ├── exception/
│   ├── util/
│   ├── constants/
│   ├── response/
│   └── validator/
│
└── resources/
    ├── application.yml
    ├── db/migration/
    └── templates/
```

---

# 7. Database Design

## 7.1 Core Entities

### User

```text
id
name
email
password
avatar_name
avatar_image
role
status
created_at
updated_at
deleted
```

---

### League

```text
id
name
description
status
created_at
updated_at
deleted
```

---

### Season

```text
id
league_id
name
start_date
end_date
status
prediction_lock_time
created_at
updated_at
deleted
```

---

### Team

```text
id
name
short_name
logo
created_at
updated_at
deleted
```

---

### Player

```text
id
team_id
name
role
created_at
updated_at
deleted
```

---

### Match

```text
id
season_id
team_a_id
team_b_id
start_time
lock_time
venue
status
winner_team_id
toss_winner_team_id
player_of_match_id
created_at
updated_at
deleted
```

---

### Match Prediction

```text
id
user_id
match_id
winner_team_id
toss_winner_team_id
player_of_match_id
points_earned
created_at
updated_at
```

---

### League Prediction

```text
id
user_id
season_id
rank_1_team_id
rank_2_team_id
rank_3_team_id
...
rank_n_team_id
points_earned
created_at
updated_at
```

---

### Leaderboard

```text
id
season_id
user_id
total_points
rank
updated_at
```

---

### Email Log

```text
id
recipient
subject
body
status
sent_at
event_type
error_message
```

---

### Audit Log

```text
id
entity_name
entity_id
action
old_value
new_value
performed_by
timestamp
```

---

# 8. RBAC Design

| Role | Permissions |
|---|---|
| ADMIN | Full system access |
| USER | Predictions and viewing |

---

# 9. API Structure

## 9.1 Auth APIs

```http
POST /api/v1/auth/register
POST /api/v1/auth/login
POST /api/v1/auth/refresh
```

---

## 9.2 User APIs

```http
GET /api/v1/users/me
PUT /api/v1/users/profile
GET /api/v1/users/{id}
```

---

## 9.3 League APIs

```http
POST /api/v1/admin/leagues
POST /api/v1/admin/seasons
GET /api/v1/leagues
GET /api/v1/seasons/{id}
PUT /api/v1/admin/leagues/{id}/close
```

---

## 9.4 Match APIs

```http
POST /api/v1/admin/matches
GET /api/v1/matches
GET /api/v1/matches/{id}
PUT /api/v1/admin/matches/{id}/result
```

---

## 9.5 Prediction APIs

```http
POST /api/v1/predictions/match
POST /api/v1/predictions/league

GET /api/v1/predictions/my
GET /api/v1/predictions/match/{matchId}
```

---

## 9.6 Leaderboard APIs

```http
GET /api/v1/leaderboards/season/{seasonId}
GET /api/v1/leaderboards/match/{matchId}
```

---

# 10. Prediction Rules

## Match Predictions

Users can predict:

- Match winner
- Toss winner
- Player of the match

---

## Lock Rules

| Prediction Type | Lock Time |
|---|---|
| Match Prediction | 1 hour before match |
| League Prediction | 4 hours before first match |

---

## Visibility Rules

| State | Visibility |
|---|---|
| Before lock | Hidden |
| After lock | Visible |

---

# 11. Result Processing

## Workflow

```text
Admin publishes result
        ↓
System validates result
        ↓
Async job recalculates points
        ↓
Leaderboard updated
        ↓
Emails triggered
```

---

# 12. Scoring System

## Match Prediction

| Prediction | Points |
|---|---|
| Match Winner | 1 |
| Toss Winner | 1 |
| Player of Match | 1 |

---

## League Prediction

| Prediction | Points |
|---|---|
| Correct Team Position | 1 |

---

# 13. Scheduler Jobs

## Required Scheduled Jobs

| Job | Purpose |
|---|---|
| Prediction Reminder | Notify users before lock |
| Match Lock Job | Lock predictions |
| League Lock Job | Lock league predictions |
| Leaderboard Recalc | Async processing |
| Email Retry Job | Retry failed emails |

---

# 14. Security Requirements

## Mandatory

- HTTPS
- JWT Authentication
- Password Encryption
- Role Based Access
- Validation
- Rate Limiting
- SQL Injection Protection
- XSS Protection
- CSRF Protection (if web session exists)

---

# 15. Validation Rules

## Examples

| Field | Validation |
|---|---|
| Email | Valid email |
| Password | Min 8 chars |
| Match Time | Future date |
| Prediction | Before lock only |

---

# 16. Audit Requirements

Every update must capture:

- Who changed it
- Old value
- New value
- Timestamp
- IP Address (optional)

---

# 17. Soft Delete Strategy

## Rule

No record should be permanently deleted.

Instead:

```text
deleted = true
deleted_at = timestamp
```

---

# 18. Async Processing

## Async Tasks

- Leaderboard calculations
- Email sending
- Notification processing
- Bulk communication

---

# 19. Email Notifications

## User Emails

- Prediction reminders
- Match starting reminders
- Leaderboard updates

---

## Admin Emails

- Result update reminders
- Failed processing alerts
- League closure alerts

---

# 20. Suggested Enhancements (Future)

## Phase 2

- WebSocket live leaderboard
- Push notifications
- AI prediction insights
- Mobile app
- Social sharing

---

# 21. Recommended Dependencies

## Maven Dependencies

```xml
spring-boot-starter-web
spring-boot-starter-security
spring-boot-starter-data-jpa
spring-boot-starter-validation
spring-boot-starter-mail
spring-boot-starter-actuator
postgresql
jjwt
flyway-core
lombok
mapstruct
springdoc-openapi
```

---

# 22. Recommended Design Patterns

| Pattern | Usage |
|---|---|
| Controller-Service-Repository | Core structure |
| DTO Pattern | API layer |
| Builder Pattern | Entity creation |
| Strategy Pattern | Scoring logic |
| Observer Pattern | Notifications |
| Factory Pattern | Email creation |

---

# 23. Non Functional Requirements

| Requirement | Expectation |
|---|---|
| Availability | High |
| Scalability | Moderate |
| Security | High |
| Performance | Async heavy tasks |
| Maintainability | Modular architecture |

---

# 24. Deployment Recommendation

## Recommended Setup

```text
Nginx
   ↓
Spring Boot App
   ↓
PostgreSQL
```

---

# 25. Final Recommendation

The best approach is:

- Modular Monolith Architecture initially
- Clear domain separation
- Async processing for heavy operations
- PostgreSQL + Flyway
- JWT based security
- Clean layered architecture

This allows:

- Faster development
- Easier maintenance
- Future microservice migration support

