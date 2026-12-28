# Task Manager App

A Task Management REST API built using **Java, Spring Boot, Spring Data JPA, Maven, and MySQL**.

The project focuses on applying software engineering concepts such as REST API development, layered architecture, database design, user management, exception handling, and CRUD operations.

## Features

### Implemented

- User Registration
- User Login with BCrypt password verification
- Create Tasks
- View All Tasks
- View Individual Tasks
- Update Tasks
- Delete Tasks
- Search Tasks by Title
- Sort Tasks by Deadline
- Sort Tasks by Creation Date
- User-specific Task Management
- Centralized Exception Handling
- Structured JSON Error Responses

### Planned

- Mark Tasks as Completed
- Input Validation
- JWT-based Authentication
- Secure User Authentication and Authorization
- Unit and Integration Testing
- JavaFX Desktop Interface
- Application Deployment

## Technologies Used

- **Language:** Java
- **Framework:** Spring Boot
- **ORM:** Spring Data JPA
- **Database:** MySQL
- **Build Tool:** Maven
- **Security:** Spring Security and BCrypt Password Encoding
- **API Development:** REST
- **API Testing:** Postman (planned)
- **Version Control:** Git and GitHub

## Project Architecture

The application follows a layered architecture:

```text
             Client
               |
               v
       Controller Layer
               |
               v
         Service Layer
               |
               v
       Repository Layer
               |
               v
         MySQL Database
```

Each layer has a specific responsibility:

- **Controller Layer:** Handles incoming HTTP requests, communicates with the service layer, and returns HTTP responses.
- **Service Layer:** Contains business logic and handles application operations.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Defines the application's database entities and relationships.
- **DTO Layer:** Defines the structure of data transferred between the client and application.
- **Exception Layer:** Handles application exceptions centrally and provides consistent JSON error responses.

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.gaganshridhar.taskmanager
│   │       ├── config
│   │       ├── controller
│   │       │   ├── AuthController
│   │       │   └── TaskController
│   │       ├── dto
│   │       │   ├── LoginRequest
│   │       │   ├── RegisterRequest
│   │       │   ├── TaskRequest
│   │       │   ├── TaskResponse
│   │       │   ├── AuthResponse
│   │       │   └── ErrorResponse
│   │       ├── entity
│   │       │   ├── User
│   │       │   └── Task
│   │       ├── exception
│   │       │   ├── ResourceNotFoundException
│   │       │   ├── DuplicateUsernameException
│   │       │   ├── InvalidCredentialsException
│   │       │   └── GlobalExceptionHandler
│   │       ├── repository
│   │       │   ├── UserRepository
│   │       │   └── TaskRepository
│   │       ├── security
│   │       ├── service
│   │       │   ├── AuthService
│   │       │   ├── TaskService
│   │       │   └── impl
│   │       │       ├── AuthServiceImpl
│   │       │       └── TaskServiceImpl
│   │       └── util
│   └── resources
│       └── application.properties
│
└── test
```

## Current Progress

### Completed

- Spring Boot project setup
- Maven project configuration
- Entity Layer
  - User Entity
  - Task Entity
- Repository Layer
  - UserRepository
  - TaskRepository
- DTO Layer
  - LoginRequest
  - RegisterRequest
  - TaskRequest
  - TaskResponse
  - AuthResponse
  - ErrorResponse
- Service Layer
  - AuthService and AuthServiceImpl
  - TaskService and TaskServiceImpl
- BCrypt password encoding configuration
- Controller Layer
  - AuthController
  - TaskController
- Centralized Exception Handling
  - Custom exception classes
  - GlobalExceptionHandler using `@RestControllerAdvice`
  - Structured JSON error responses
  - HTTP status handling for common application exceptions

### In Progress

- REST API integration and testing using Postman
- Input validation
- Improving authentication and authorization

### Planned

- JWT-based authentication
- Secure user-specific access using authenticated user identity
- Unit and integration testing
- Mark Tasks as Completed functionality
- JavaFX Desktop UI
- Application deployment

## REST API Endpoints

### Authentication

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Authenticate a user |

### Task Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/tasks` | Create a task |
| GET | `/tasks` | Retrieve all tasks for a user |
| GET | `/tasks/{id}` | Retrieve a specific task |
| PUT | `/tasks/{id}` | Update a task |
| DELETE | `/tasks/{id}` | Delete a task |
| GET | `/tasks/search` | Search tasks by title |
| GET | `/tasks/sort/deadline` | Sort tasks by deadline |
| GET | `/tasks/sort/newest` | Sort tasks by creation date |

**Note:** Task endpoints currently accept `userId` as a request parameter. This is a temporary implementation and will be replaced with authenticated user identity as part of the planned security improvements.

## Exception Handling

The application implements centralized exception handling using Spring's `@RestControllerAdvice` and `@ExceptionHandler` annotations.

Custom exceptions include:

- `ResourceNotFoundException`
- `DuplicateUsernameException`
- `InvalidCredentialsException`

These exceptions are converted into structured JSON responses through the `ErrorResponse` DTO.

Current HTTP status mappings:

| Exception | HTTP Status |
|---|---|
| ResourceNotFoundException | 404 Not Found |
| DuplicateUsernameException | 409 Conflict |
| InvalidCredentialsException | 401 Unauthorized |

## Database Design

### Users Table

| Column | Description |
|---|---|
| id | Primary Key |
| username | Username of the user |
| password | BCrypt-encoded user password |

### Tasks Table

| Column | Description |
|---|---|
| id | Primary Key |
| title | Task title |
| description | Task description |
| deadline | Task deadline |
| createdAt | Task creation date and time |
| completed | Task completion status |
| user_id | Foreign Key referencing Users |

### Database Relationship

One user can have multiple tasks.

```text
       Users
         |
         | 1
         |
         | N
       Tasks
```

The `user_id` foreign key establishes the relationship between a task and its owner.

## Future Improvements

- JWT Authentication
- Role-based Authorization
- Task Categories
- Task Priorities
- Reminder Notifications
- JavaFX Desktop GUI
- Docker Support
- Cloud Deployment

## Project Status

The project is currently under active development.

The entity, repository, DTO, service, and controller layers have been implemented. Centralized exception handling has also been added.

The next phase involves testing the REST API endpoints, implementing input validation, and strengthening authentication and authorization.