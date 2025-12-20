# Event Booking API

A robust, production-ready REST API for event ticket booking built with Spring Boot. This backend-only application demonstrates enterprise-grade software engineering practices including transactional integrity, role-based security, scheduled background processing, and inventory management with zero overselling guarantees.

## Project Overview

Event Booking API is a stateless REST service that manages event creation, user authentication, and ticket booking with strict inventory controls. The system prioritizes data consistency and transaction safety over premature optimization, implementing proper separation of concerns through a feature-based architecture.

The application handles concurrent booking requests, automatic expiry of pending reservations, and maintains inventory consistency through database-level constraints and transactional operations.

## Key Features

- **Stateless JWT Authentication**: Token-based authentication with configurable expiration
- **Role-Based Authorization**: Granular access control with USER and ADMIN roles
- **Transactional Booking System**: ACID-compliant operations with inventory tracking
- **Automatic Booking Expiry**: Background scheduler restores inventory from expired reservations
- **Concurrent Safety**: Handles multiple simultaneous booking requests without overselling
- **Comprehensive Validation**: Request validation with detailed error responses
- **Audit Trail**: Complete booking lifecycle tracking with status transitions

## System Architecture & Design Decisions

### Package Structure
The application follows a feature-based package organization rather than layer-based, promoting high cohesion and loose coupling:

```
com.event_booking.Event_Booking_API/
├── auth/           # Authentication and JWT handling
├── booking/        # Booking domain logic and lifecycle
├── event/          # Event management and inventory
├── user/           # User domain and role management
├── config/         # Security and infrastructure configuration
└── common/         # Shared DTOs and exceptions
```

### Architectural Principles
- **Transaction Management**: Service-layer transaction boundaries ensure data consistency
- **Stateless Design**: No server-side session storage, enabling horizontal scaling
- **Fail-Safe Operations**: Pessimistic locking prevents race conditions in inventory management
- **Idempotent Background Jobs**: Scheduled tasks can safely retry without side effects
- **Controller Responsibility**: Controllers handle HTTP concerns only, no business logic

## Authentication & Authorization

### JWT Implementation
- Stateless token-based authentication using industry-standard JWT
- Configurable token expiration (default: 24 hours)
- BCrypt password hashing with proper salt generation
- Custom JWT filter integrated with Spring Security

### Role-Based Access Control
- **ADMIN**: Event creation, inventory management, system administration
- **USER**: Event browsing, ticket booking, booking history access
- Method-level security annotations enforce authorization rules
- Principal injection provides secure access to authenticated user context

## Booking & Inventory Workflow

### Inventory Management
- Real-time inventory tracking with remaining ticket counts
- Database-level constraints prevent negative inventory
- Atomic decrement operations during booking creation
- Automatic inventory restoration on booking expiry

### Booking Lifecycle
1. **PENDING**: Initial state with temporary inventory hold
2. **CONFIRMED**: Payment processed, tickets secured
3. **CANCELLED**: User-initiated cancellation with inventory restoration
4. **EXPIRED**: System-initiated expiry after timeout period
5. **COMPLETED**: Post-event finalization

### Concurrency Control
- Optimistic locking for inventory updates
- Transaction isolation prevents dirty reads
- Database constraints as the final safety net
- Proper exception handling for constraint violations

## Background Processing

### Scheduled Expiry System
- Fixed-delay scheduler runs every 60 seconds
- Transactional batch processing of expired bookings
- Automatic inventory restoration for expired reservations
- Comprehensive logging for audit and monitoring

### Design Characteristics
- **Idempotent Operations**: Safe to run multiple times
- **Batch Processing**: Efficient handling of multiple expired bookings
- **Error Isolation**: Individual booking failures don't affect batch
- **Resource Cleanup**: Proper transaction boundaries prevent resource leaks

## Tech Stack

### Core Framework
- **Spring Boot 3.3.5**: Application framework and auto-configuration
- **Java 17**: Modern Java features and performance improvements
- **Maven**: Dependency management and build automation

### Data Layer
- **PostgreSQL**: Primary database for ACID compliance
- **Spring Data JPA**: Repository abstraction with Hibernate
- **HikariCP**: High-performance connection pooling

### Security
- **Spring Security**: Authentication and authorization framework
- **JWT (jjwt 0.11.5)**: Token generation and validation
- **BCrypt**: Password hashing with configurable strength

### Additional Libraries
- **Lombok**: Boilerplate reduction for cleaner code
- **Jakarta Validation**: Request validation with annotations
- **Spring Boot Actuator**: Production monitoring endpoints

## Database Design

### Entity Relationships
- **Users**: Authentication credentials, role assignment, profile information
- **Events**: Event metadata, inventory tracking, status management
- **Bookings**: Reservation records with lifecycle states and expiry tracking
- **Booking Items**: Line items connecting bookings to specific events with quantities

### Key Design Decisions
- Separate inventory tracking from event entity for better normalization
- Composite booking model supporting multiple events per booking
- Audit timestamps on all entities for compliance and debugging
- Foreign key constraints ensure referential integrity

### Data Integrity
- Database-level constraints prevent invalid state transitions
- Unique constraints on business-critical fields
- Proper indexing on frequently queried columns
- Transaction boundaries aligned with business operations

## API Highlights

### Authentication Endpoints
- `POST /api/auth/register`: User registration with role assignment
- `POST /api/auth/login`: JWT token generation

### Event Management
- `POST /api/events`: Event creation (ADMIN only)
- `GET /api/events`: Public event listing with inventory information

### Booking Operations
- `POST /api/bookings`: Ticket reservation with inventory validation
- `GET /api/bookings`: User booking history with status filtering

### Security Features
- Bearer token authentication on all protected endpoints
- Role-based method security with automatic principal injection
- Comprehensive error responses for security violations

## How to Run the Project Locally

### Prerequisites
- Java 17 or higher
- PostgreSQL 12+ running locally
- Maven 3.6+ for dependency management

### Database Setup
```sql
CREATE DATABASE event_booking_db;
CREATE USER event_booking_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE event_booking_db TO event_booking_user;
```

### Application Configuration
Update `application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/event_booking_db
spring.datasource.username=event_booking_user
spring.datasource.password=your_password
```

### Running the Application
```bash
# Clone the repository
git clone <repository-url>
cd Event-Booking-API

# Install dependencies and run
mvn clean install
mvn spring-boot:run
```

The API will be available at `http://localhost:8080` with automatic schema generation on first run.

## What This Project Demonstrates

### Backend Engineering Skills
- **Transactional System Design**: Proper handling of concurrent operations with ACID guarantees
- **Security Implementation**: Industry-standard authentication and authorization patterns
- **Scheduled Processing**: Background job design for automated business operations
- **Data Modeling**: Normalized database design with proper entity relationships
- **API Design**: RESTful endpoint design with comprehensive error handling

### Software Engineering Practices
- **Clean Architecture**: Feature-based organization with clear separation of concerns
- **Error Handling**: Graceful degradation with meaningful error responses
- **Configuration Management**: Externalized configuration for different environments
- **Testing Strategy**: Structured testing approach with proper test isolation
- **Code Quality**: Consistent coding standards with Lombok for maintainability

### Production Readiness
- **Scalability Considerations**: Stateless design enabling horizontal scaling
- **Monitoring Integration**: Actuator endpoints for health checks and metrics
- **Security Hardening**: Protection against common vulnerabilities
- **Performance Optimization**: Efficient query patterns and connection pooling

## Possible Future Improvements

### Scalability Enhancements
- **Distributed Locking**: Redis-based distributed locks for multi-instance deployments
- **Event Sourcing**: Complete audit trail with event replay capabilities
- **CQRS Implementation**: Separate read and write models for improved performance
- **Caching Layer**: Redis caching for frequently accessed event data

### Feature Additions
- **Payment Integration**: Stripe or PayPal integration for actual payment processing
- **Email Notifications**: Booking confirmations and expiry warnings
- **Reporting Dashboard**: Analytics and reporting for event organizers
- **Event Categories**: Hierarchical categorization with filtering capabilities

### Operational Improvements
- **Containerization**: Docker containers with Docker Compose for local development
- **CI/CD Pipeline**: Automated testing and deployment with GitHub Actions
- **Observability**: Distributed tracing with OpenTelemetry and centralized logging
- **Database Migrations**: Flyway or Liquibase for versioned schema changes

### Advanced Features
- **Rate Limiting**: API throttling to prevent abuse
- **Multi-tenancy**: Support for multiple event organizers
- **Dynamic Pricing**: Time-based or demand-based pricing algorithms
- **Waitlist Management**: Automatic notification when tickets become available
