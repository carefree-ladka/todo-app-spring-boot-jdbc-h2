# Todo API

A simple REST API for managing todos built with Spring Boot, JDBC, and H2 database.

## Features

- Create, read, update, and delete todos
- In-memory H2 database
- Pre-loaded sample data
- RESTful endpoints

## Getting Started

### Prerequisites
- Java 11+
- Maven

### Run the Application
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/todos` | Get all todos |
| GET    | `/todos/{id}` | Get todo by ID |
| POST   | `/todos` | Create new todo |
| PUT    | `/todos/{id}` | Update todo |
| DELETE | `/todos/{id}` | Delete todo |

## Example Usage

### Get all todos
```bash
curl http://localhost:8080/todos
```

### Create a new todo
```bash
curl -X POST http://localhost:8080/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","completed":false}'
```

### Update a todo
```bash
curl -X PUT http://localhost:8080/todos/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","completed":true}'
```

### Delete a todo
```bash
curl -X DELETE http://localhost:8080/todos/1
```

## Database

- Uses H2 in-memory database
- Access H2 console at: `http://localhost:8080/h2-console`
- Sample data loaded from `data.sql` on startup

## Tech Stack

- Spring Boot
- Spring JDBC
- H2 Database
- Maven
