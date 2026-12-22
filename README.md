# Contact API

A REST API for managing contacts (create, read, update, delete), built with Spring Boot and Spring Data JPA.

## Features
- Create, list, update and delete contacts
- Search contacts by name or email
- Input validation and clear error responses
- Persistent storage with PostgreSQL

## Tech Stack

- Java 17+
- Spring Boot 4.1.3
- Spring Data JPA (Hibernate)
- PostgreSql
- Maven (via Maven Wrapper)

## Prerequisites

- JDK 17 or later
- MySQL 8+ running locally (or Docker

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-user>/<your-repo>.git
   cd <your-repo>
   ```
2. Create the database:
   ```sql
   CREATE DATABASE contacts;
   ```
3. Configure `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/contacts
   spring.datasource.username=your_user
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```
4. Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```

The API is available at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint          | Description           |
|--------|-------------------|-----------------------|
| GET    | `/contacts`       | List all contacts     |
| GET    | `/contacts/{id}`  | Get one contact       |
| POST   | `/contacts`       | Create a contact      |
| PUT    | `/contacts/{id}`  | Update a contact      |
| DELETE | `/contacts/{id}`  | Delete a contact      |

### Example: create a contact

Request:
```bash
curl -X POST http://localhost:8080/contacts \
  -H "Content-Type: application/json" \
  -d '{"name": "Ana Silva", "email": "ana@example.com", "phone": "+351912345678"}'
```

Response (`201 Created`):
```json
{
  "id": 1,
  "name": "Ana Silva",
  "email": "ana@example.com",
  "phone": "+351912345678"
}
```

## Running Tests

```bash
./mvnw test
```

## Project Structure

```
src/main/java/.../
├── controller/   # REST endpoints
├── service/      # Business logic
├── repository/   # JPA repositories
└── model/        # Entities and DTOs
```
