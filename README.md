# TickTockMail - Disposable Email Service

A disposable email service built with Spring Boot 4.x, Java 25, and PostgreSQL.

## Features

- Create temporary disposable email addresses
- Receive emails at disposable addresses
- View emails via REST API
- Automatic expiration and cleanup
- Access token-based security

## Prerequisites

- Java 25 (LTS)
- PostgreSQL 12+
- Gradle 8.0+

## Setup

1. Clone the repository
2. Create a PostgreSQL database:
   ```sql
   CREATE DATABASE ticktockmail;
   ```

3. Update `src/main/resources/application.yml` with your database credentials

4. Run the application:
   ```bash
   ./gradlew bootRun
   ```

## API Documentation

Once the application is running, access the Swagger UI at:
- http://localhost:8080/swagger-ui.html

## Project Structure

```
src/
├── main/
│   ├── java/com/ticktockmail/
│   │   ├── controller/     # REST controllers
│   │   ├── service/        # Business logic (Phase 2)
│   │   ├── repository/     # Data access layer
│   │   ├── model/          # JPA entities
│   │   ├── dto/            # Data transfer objects
│   │   └── exception/      # Exception handling
│   └── resources/
│       ├── application.yml # Configuration
│       └── db/migration/  # Flyway migrations
└── test/                   # Test files
```

## Development Status

### Phase 1: Foundation ✅
- [x] Spring Boot 4.x project setup with Gradle
- [x] Java 25 toolchain configuration
- [x] Database configuration (PostgreSQL)
- [x] Entity models (JPA)
- [x] Database migrations (Flyway)
- [x] Basic REST API structure
- [x] Unit tests setup

### Phase 2: Core Functionality (In Progress)
- [ ] Email address generation service
- [ ] REST API endpoints implementation
- [ ] SMTP server integration
- [ ] Email reception and parsing
- [ ] Email storage service

## License

MIT

