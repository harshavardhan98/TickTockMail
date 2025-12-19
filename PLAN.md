# Disposable Email Service - Implementation Plan

## Overview
A disposable email service that allows users to create temporary email addresses, receive emails at those addresses, and view them through a REST API. Emails and addresses will automatically expire after a configurable time period.

## Architecture

### High-Level Architecture
```
┌─────────────────┐
│   REST API      │  Spring Boot Application
│   (Spring MVC)  │
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
┌───▼───┐ ┌──▼────┐
│  SMTP │ │  DB   │
│ Server│ │(PostgreSQL)│
└───────┘ └───────┘
```

### Components

1. **REST API Service** (Spring Boot)
   - Email address generation and management
   - Email retrieval and listing
   - Health checks and monitoring

2. **SMTP Server** (Apache James or GreenMail)
   - Receives incoming emails
   - Processes and stores emails
   - Validates recipient addresses

3. **Database** (PostgreSQL)
   - Stores email addresses and metadata
   - Stores received emails
   - Tracks expiration times

4. **Scheduler** (Spring Scheduler)
   - Cleanup expired emails and addresses
   - Database maintenance tasks

## Technology Stack

- **Framework**: Spring Boot 4.x
- **Language**: Java 25 (LTS)
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **SMTP Server**: Apache James (embedded) or GreenMail (for testing)
- **Build Tool**: Gradle
- **Testing**: JUnit 5, Mockito, Testcontainers
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Caching**: Spring Cache with Caffeine (optional)
- **Message Queue**: RabbitMQ/Kafka (optional, for scalability)

## Database Schema

### Tables

#### 1. `disposable_addresses`
```sql
- id (BIGINT, PK)
- email_address (VARCHAR, UNIQUE, INDEXED)
- domain (VARCHAR, INDEXED)
- local_part (VARCHAR)
- created_at (TIMESTAMP)
- expires_at (TIMESTAMP, INDEXED)
- is_active (BOOLEAN)
- access_token (VARCHAR, UNIQUE) -- for API access
- email_count (INTEGER, default 0)
```

#### 2. `emails`
```sql
- id (BIGINT, PK)
- disposable_address_id (BIGINT, FK)
- message_id (VARCHAR, UNIQUE)
- from_address (VARCHAR)
- to_address (VARCHAR)
- subject (VARCHAR)
- body_text (TEXT)
- body_html (TEXT)
- received_at (TIMESTAMP, INDEXED)
- expires_at (TIMESTAMP, INDEXED)
- attachments_count (INTEGER)
- size_bytes (BIGINT)
```

#### 3. `email_attachments`
```sql
- id (BIGINT, PK)
- email_id (BIGINT, FK)
- filename (VARCHAR)
- content_type (VARCHAR)
- size_bytes (BIGINT)
- storage_path (VARCHAR) -- path to file storage
- created_at (TIMESTAMP)
```

#### 4. `domains` (for domain management)
```sql
- id (BIGINT, PK)
- domain_name (VARCHAR, UNIQUE)
- is_active (BOOLEAN)
- max_addresses_per_domain (INTEGER)
- created_at (TIMESTAMP)
```

## API Endpoints

### Email Address Management

1. **POST /api/v1/addresses**
   - Create a new disposable email address
   - Request: `{ "domain": "optional", "expires_in_minutes": 60 }`
   - Response: `{ "email": "xxx@domain.com", "access_token": "token", "expires_at": "timestamp" }`

2. **GET /api/v1/addresses/{email}**
   - Get address details
   - Headers: `X-Access-Token: token`
   - Response: Address metadata and email count

3. **DELETE /api/v1/addresses/{email}**
   - Delete an address (soft delete)
   - Headers: `X-Access-Token: token`

4. **GET /api/v1/addresses/{email}/emails**
   - List all emails for an address
   - Headers: `X-Access-Token: token`
   - Query params: `page`, `size`, `sort`
   - Response: Paginated list of emails

### Email Retrieval

5. **GET /api/v1/emails/{emailId}**
   - Get email details by ID
   - Headers: `X-Access-Token: token`
   - Response: Full email with body and attachments

6. **GET /api/v1/emails/{emailId}/attachments/{attachmentId}**
   - Download attachment
   - Headers: `X-Access-Token: token`

### Utility Endpoints

7. **GET /api/v1/domains**
   - List available domains

8. **GET /actuator/health**
   - Health check endpoint (Spring Boot Actuator)

9. **GET /api/v1/stats**
   - Service statistics (optional, admin)

## Core Features

### 1. Email Address Generation
- Generate random local parts (e.g., `abc123@domain.com`)
- Support multiple domains
- Configurable expiration time (default: 1 hour)
- Generate unique access tokens for API access

### 2. Email Reception
- SMTP server listens on configurable port (default: 25, 587)
- Validate recipient addresses against database
- Parse incoming emails (MIME parsing)
- Extract text/html content
- Handle attachments
- Store emails in database

### 3. Email Storage
- Store email headers, body (text + HTML), attachments
- Index by recipient, received date, expiration
- Support for large emails (streaming)

### 4. Expiration & Cleanup
- Scheduled job to delete expired addresses and emails
- Configurable retention period
- Soft delete option (mark as inactive)

### 5. Security Features
- Rate limiting (prevent abuse)
- Access token validation
- IP-based rate limiting (optional)
- Input validation and sanitization
- SQL injection prevention (JPA)
- XSS prevention in API responses

## Implementation Phases

### Phase 1: Foundation (Week 1)
- [ ] Set up Spring Boot 4.x project structure with Gradle
- [ ] Configure Java 25 toolchain in Gradle
- [ ] Configure database (PostgreSQL)
- [ ] Create entity models (JPA)
- [ ] Set up database migrations (Flyway)
- [ ] Basic REST API structure
- [ ] Unit tests setup

### Phase 2: Core Functionality (Week 2)
- [ ] Email address generation service
- [ ] REST API endpoints for address management
- [ ] SMTP server integration (Apache James/GreenMail)
- [ ] Email reception and parsing
- [ ] Email storage service
- [ ] Basic email retrieval API

### Phase 3: Advanced Features (Week 3)
- [ ] Attachment handling and storage
- [ ] Expiration and cleanup scheduler
- [ ] Access token generation and validation
- [ ] Domain management
- [ ] Pagination for email lists
- [ ] Email search/filtering

### Phase 4: Security & Optimization (Week 4)
- [ ] Rate limiting implementation
- [ ] Security headers and validation
- [ ] Caching layer (optional)
- [ ] Performance optimization
- [ ] Error handling and logging
- [ ] API documentation (Swagger)

### Phase 5: Testing & Deployment (Week 5)
- [ ] Integration tests
- [ ] Load testing
- [ ] Docker containerization
- [ ] Docker Compose setup
- [ ] Deployment documentation
- [ ] Monitoring and health checks

## Configuration

### Application Properties
```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/ticktockmail
spring.datasource.username=postgres
spring.datasource.password=password

# SMTP Server
smtp.port=25
smtp.host=0.0.0.0
smtp.enabled=true

# Email Settings
email.default-expiration-minutes=60
email.max-expiration-minutes=1440
email.cleanup-interval-minutes=15
email.max-size-mb=10

# Domain Settings
domain.default=temp.ticktockmail.com
domain.allowed-domains=temp.ticktockmail.com,test.ticktockmail.com

# Security
security.rate-limit.requests-per-minute=100
security.access-token.length=32
```

## File Structure

```
.
├── build.gradle.kts
├── settings.gradle.kts
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ticktockmail/
│   │   │       ├── TickTockMailApplication.java
│   │   │       ├── config/
│   │   │       │   ├── SmtpConfig.java
│   │   │       │   ├── SecurityConfig.java
│   │   │       │   └── CacheConfig.java
│   │   │       ├── controller/
│   │   │       │   ├── AddressController.java
│   │   │       │   ├── EmailController.java
│   │   │       │   └── DomainController.java
│   │   │       ├── service/
│   │   │       │   ├── AddressService.java
│   │   │       │   ├── EmailService.java
│   │   │       │   ├── SmtpService.java
│   │   │       │   └── CleanupService.java
│   │   │       ├── repository/
│   │   │       │   ├── DisposableAddressRepository.java
│   │   │       │   ├── EmailRepository.java
│   │   │       │   └── AttachmentRepository.java
│   │   │       ├── model/
│   │   │       │   ├── DisposableAddress.java
│   │   │       │   ├── Email.java
│   │   │       │   └── Attachment.java
│   │   │       ├── dto/
│   │   │       │   ├── CreateAddressRequest.java
│   │   │       │   ├── AddressResponse.java
│   │   │       │   └── EmailResponse.java
│   │   │       ├── exception/
│   │   │       │   ├── AddressNotFoundException.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       └── util/
│   │   │           ├── TokenGenerator.java
│   │   │           └── EmailParser.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/ (Flyway migrations)
│   └── test/
│       └── java/
│           └── com/ticktockmail/
│               ├── service/
│               ├── controller/
│               └── integration/
└── gradlew (Gradle wrapper script)
```

## Dependencies (Gradle)

### build.gradle.kts

```kotlin
plugins {
    java
    id("org.springframework.boot") version "4.0.0"
    id("io.spring.dependency-management") version "1.1.6"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    
    // Database
    runtimeOnly("org.postgresql:postgresql")
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")
    
    // SMTP Server
    implementation("org.apache.james:apache-james-server:latest.release")
    // OR for testing
    testImplementation("com.icegreen:greenmail:2.0.0")
    
    // Email Parsing
    implementation("com.sun.mail:javax.mail:1.6.2")
    implementation("jakarta.mail:jakarta.mail-api:2.1.3")
    
    // API Documentation
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.6.0")
    
    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.testcontainers:postgresql")
    testImplementation("org.testcontainers:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
```

### settings.gradle.kts

```kotlin
rootProject.name = "TickTockMail"
```

## Security Considerations

1. **Access Control**: Use access tokens to prevent unauthorized access
2. **Rate Limiting**: Prevent abuse with rate limiting per IP/token
3. **Input Validation**: Validate all inputs, sanitize email content
4. **SQL Injection**: Use JPA parameterized queries
5. **XSS Prevention**: Sanitize HTML content in email bodies
6. **Resource Limits**: Limit email size, attachment size, total storage
7. **Monitoring**: Log suspicious activities, failed authentication attempts

## Scalability Considerations

1. **Database Indexing**: Index frequently queried fields (email_address, expires_at)
2. **Caching**: Cache frequently accessed addresses
3. **Async Processing**: Process email reception asynchronously
4. **Message Queue**: Use RabbitMQ/Kafka for email processing (future)
5. **Horizontal Scaling**: Stateless API design for load balancing
6. **File Storage**: Consider S3/object storage for attachments (future)

## Monitoring & Observability

1. **Health Checks**: Spring Boot Actuator endpoints
2. **Metrics**: Track email counts, address creation rate, error rates
3. **Logging**: Structured logging with correlation IDs
4. **Alerting**: Set up alerts for high error rates, storage limits

## Deployment

1. **Docker**: Containerize the application
2. **Docker Compose**: Include PostgreSQL and application
3. **Environment Variables**: Externalize configuration
4. **CI/CD**: GitHub Actions/GitLab CI for automated testing and deployment

## Future Enhancements

1. **Web UI**: React/Vue frontend for email viewing
2. **Email Forwarding**: Forward emails to real addresses
3. **Multiple Domains**: Support for custom domains
4. **Email Search**: Full-text search across emails
5. **Webhooks**: Notify external services on new emails
6. **API Keys**: User authentication and API key management
7. **Analytics**: Usage statistics and reporting

## Success Metrics

- Email delivery success rate > 99%
- API response time < 200ms (p95)
- Support for 1000+ concurrent addresses
- Handle 100+ emails per second
- 99.9% uptime

