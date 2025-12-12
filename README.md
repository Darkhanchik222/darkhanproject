# Book Catalog Management System

A comprehensive Java web application for managing a book catalog, built with Spring Boot 3.2+ and Java 17.

## Features

- **Book Management**: Add, view, search, and delete books
- **Availability Tracking**: Toggle book availability status (Available/Borrowed)
- **Full-Text Search**: Search across title, author, and genre
- **Responsive Design**: Bootstrap 5 interface that works on all devices
- **H2 Database**: In-memory database for easy development

## Technology Stack

- **Spring Boot 3.2.0**
- **Java 17**
- **Spring Data JPA**
- **H2 In-Memory Database**
- **Thymeleaf** (Template Engine)
- **Bootstrap 5** (Frontend Framework)
- **Maven** (Build Tool)

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use Maven Wrapper)

## Getting Started

### 1. Build the Project

```bash
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

Or if you have the JAR file:

```bash
java -jar target/books-1.0.0.jar
```

### 3. Access the Application

- **Web Interface**: http://localhost:8080/books/
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:bookdb`
  - Username: `sa`
  - Password: (leave empty)

## Application Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/books/
│   │       ├── BookApplication.java          # Main application class
│   │       ├── entity/
│   │       │   └── Book.java                 # Book entity
│   │       ├── repository/
│   │       │   └── BookRepository.java       # Data access layer
│   │       ├── service/
│   │       │   └── BookService.java          # Business logic layer
│   │       ├── controller/
│   │       │   └── BookController.java       # Web controller
│   │       └── config/
│   │           └── DataInitializer.java      # Sample data initialization
│   └── resources/
│       ├── application.properties            # Application configuration
│       └── templates/
│           └── books.html                    # Thymeleaf template
```

## API Endpoints

- `GET /books/` - Display all books with search form
- `POST /books/add` - Add a new book
- `GET /books/search?query=...` - Search books
- `GET /books/delete/{id}` - Delete a book
- `GET /books/toggle/{id}` - Toggle book availability status

## Sample Data

The application comes pre-populated with sample Russian classic books:
- War and Peace by Leo Tolstoy (1869)
- Crime and Punishment by Fyodor Dostoevsky (1866)
- Eugene Onegin by Alexander Pushkin (1833)
- Dead Souls by Nikolai Gogol (1842)

## Book Entity Fields

- **id**: Auto-generated Long (Primary Key)
- **title**: String (Required)
- **author**: String (Required)
- **genre**: String (Optional)
- **publicationYear**: Integer (Optional)
- **description**: String (Optional, max 1000 characters)
- **availabilityStatus**: Boolean (Default: true)

## Configuration

The application is configured via `application.properties`:
- Server port: 8080
- H2 database: In-memory
- JPA: Auto-DDL enabled
- Thymeleaf: Template caching disabled for development

## Development

The application uses Spring Boot DevTools for hot reloading during development. Changes to Java files will automatically restart the application.

## License

This project is for educational purposes.

