# Task Manager App

A Task Management application built using **Java, Spring Boot, Spring Data JPA, Maven, and MySQL**.

This project is being developed to demonstrate software engineering concepts such as REST API development, layered architecture, database design, user management, authentication, and CRUD operations.

## Features

### Planned Features
- User Registration
- User Login
- Create Tasks
- View Tasks
- Update Tasks
- Delete Tasks
- Search Tasks
- Sort Tasks by Deadline
- Sort Tasks by Creation Date
- Mark Tasks as Completed
- User-specific Task Management

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Security (Password Encoding)
- Maven
- MySQL
- Git & GitHub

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

- **Controller:** Handles incoming HTTP requests and returns HTTP responses.
- **Service:** Contains business logic and application operations.
- **Repository:** Handles database access using Spring Data JPA.
- **Entity:** Represents the application's database entities.
- **DTO:** Defines the structure of data transferred between the client and application.

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.gaganshridhar.taskmanager
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       │   └── impl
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
- Service Layer
  - AuthService and AuthServiceImpl
  - TaskService and TaskServiceImpl
- BCrypt password encoding configuration

### In Progress

- Controller Layer
  - AuthController
  - TaskController

### Planned

- Complete REST API implementation
- Input validation
- Exception handling
- Secure user authentication and authorization
- JWT-based authentication
- API testing using Postman
- Unit and integration testing
- JavaFX Desktop UI
- Application deployment

## Database Design

### Users Table

| Column | Description |
|---|---|
| id | Primary Key |
| username | Username of the user |
| password | Encoded user password |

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

Currently under active development. The entity, repository, DTO, and service layers have been implemented. Controller development and API integration are the next steps.
