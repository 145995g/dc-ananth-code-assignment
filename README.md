# Ananth Library API

A RESTful API for managing a digital library with comprehensive CRUD operations for books. Built with Spring Boot, this application demonstrates modern Java development practices, clean architecture, and robust error handling.

## 🚀 Features

- **Complete CRUD Operations**: Create, Read, Update, and Delete books
- **Data Validation**: Comprehensive input validation with meaningful error messages
- **API Documentation**: Interactive Swagger UI documentation
- **Database Integration**: H2 in-memory database with sample data
- **Error Handling**: Global exception handling with consistent error responses
- **API Versioning**: Versioned API endpoints (/api/v1)
- **Security Headers**: Basic security headers for enhanced protection
- **Rate Limiting**: Basic rate limiting to prevent abuse
- **Comprehensive Logging**: Detailed logging for debugging and monitoring
- **Clean Architecture**: Separation of concerns with layered architecture

## 🏗️ Architecture

The application follows a clean, layered architecture:

```
├── Controller Layer (REST API endpoints)
├── Service Layer (Business logic)
├── Repository Layer (Data access)
├── Model Layer (Entities and DTOs)
└── Configuration Layer (Exception handling, etc.)
```

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **SpringDoc OpenAPI** (Swagger documentation)
- **Maven** (Dependency management)
- **Jakarta Validation**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd digicert-library-api
```

### 2. Build the Application
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Endpoints

### Books Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/library-api/v1/books` | Get all books in the library |
| GET | `/library-api/v1/books/{id}` | Get a specific book by ID |
| POST | `/library-api/v1/books` | Create a new book |
| PUT | `/library-api/v1/books/{id}` | Replace an existing book (full update) |
| PATCH | `/library-api/v1/books/{id}` | Partially update fields of a book |
| DELETE | `/library-api/v1/books/{id}` | Delete a book |

### Additional Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/actuator/health` | Application health check |
| GET | `/actuator/info` | Application information |
| GET | `/swagger-ui.html` | Interactive API documentation |

## 📖 API Documentation

Once the application is running, you can access:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **API Docs**: `http://localhost:8080/api-docs`
- **H2 Console**: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:librarydb`)
- **Health Check**: `http://localhost:8080/actuator/health`

## 📝 Sample API Requests

### Create a New Book
```bash
curl -X POST http://localhost:8080/library-api/v1/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Art of Programming",
    "author": "Donald Knuth",
    "isbn": "978-0-321-75104-1",
    "description": "A comprehensive guide to computer programming",
    "publicationYear": 1997,
    "genre": "Technology",
    "pageCount": 650
  }'
```

### Get All Books
```bash
curl http://localhost:8080/library-api/v1/books
```

### Get a Specific Book
```bash
curl http://localhost:8080/library-api/v1/books/1
```

### Update a Book
```bash
curl -X PUT http://localhost:8080/library-api/v1/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Book Title",
    "author": "Updated Author",
    "isbn": "978-0-321-75104-1",
    "description": "Updated description",
    "publicationYear": 2020,
    "genre": "Updated Genre",
    "pageCount": 500,
    "isAvailable": true
  }'
```

### Partially Update a Book
```bash
curl -X PATCH http://localhost:8080/library-api/v1/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Temporarily unavailable",
    "isAvailable": false
  }'
```

### Delete a Book
```bash
curl -X DELETE http://localhost:8080/library-api/v1/books/1
```

## 🗄️ Database Schema

The application uses an H2 in-memory database with the following book schema:

```sql
CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    description VARCHAR(1000),
    publication_year INTEGER,
    genre VARCHAR(100),
    page_count INTEGER,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);
```

## 🧪 Sample Data

The application comes pre-loaded with 15 sample books including:
- Classic literature (The Great Gatsby, To Kill a Mockingbird)
- Science fiction (1984, Dune)
- Fantasy (The Hobbit, Harry Potter)
- Technology books (Clean Code, Design Patterns)
- And more!

## 🔧 Configuration

The application configuration is in `src/main/resources/application.yml`:

- **Port**: 8080
- **Database**: H2 in-memory
- **Logging**: DEBUG level for development with file logging
- **API Documentation**: Enabled with Swagger UI
- **Security**: Basic security headers and rate limiting
- **API Versioning**: All endpoints prefixed with `/api/v1`

## 🚨 Error Handling

The API provides comprehensive error handling:

- **400 Bad Request**: Validation errors with field-specific messages
- **404 Not Found**: Book not found
- **409 Conflict**: Duplicate ISBN
- **429 Too Many Requests**: Rate limit exceeded
- **500 Internal Server Error**: Unexpected errors

All errors include:
- HTTP status code
- Error type
- Descriptive message
- Timestamp

## 📊 Logging

The application includes comprehensive logging:

- **Request/Response Logging**: All HTTP requests and responses with timing
- **Business Logic Logging**: Service layer operations and database interactions
- **Error Logging**: Detailed error information with stack traces
- **File Logging**: Logs written to `logs/library-api.log` with rotation
- **Debug Information**: Detailed debugging information for development

## 🏃‍♂️ Running Tests

```bash
mvn test
```

## 📦 Building for Production

```bash
mvn clean package
java -jar target/library-api-1.0.0.jar
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 👥 Author

Ananth Library Team

---

**Note**: This is a demonstration application built for showcasing Spring Boot best practices and API design principles. The H2 database is in-memory and will reset on each application restart.
