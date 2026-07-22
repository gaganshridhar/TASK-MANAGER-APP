# Task Manager App

A backend Task Management application built using **Java**, **Spring Boot**, **Spring Data JPA**, **Maven**, and **MySQL**.

This project is being developed to demonstrate backend software engineering concepts including REST APIs, layered architecture, authentication, database design, and CRUD operations.

---

## Features (Planned)

- User Registration
- User Login & Authentication
- Create Tasks
- View Tasks
- Update Tasks
- Delete Tasks
- Search Tasks
- Sort Tasks by Deadline
- Sort Tasks by Creation Date
- Mark Tasks as Completed

---

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Maven
- MySQL
- Git & GitHub

---

## Project Structure

```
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
│   │       └── util
│   └── resources
│
└── test
```

---

## Current Progress

### Completed

- Spring Boot project setup
- Maven project configuration
- Entity layer
  - User Entity
  - Task Entity
- Repository layer
  - UserRepository
  - TaskRepository
- DTO layer
  - LoginRequest
  - RegisterRequest
  - TaskRequest
  - TaskResponse
  - AuthResponse

### In Progress

- Service Layer

### Planned

- Controllers
- Authentication
- Exception Handling
- REST API Endpoints
- Testing
- JavaFX Desktop UI
- Deployment

---

## Database Design

### Users

- id
- username
- password

### Tasks

- id
- title
- description
- deadline
- createdAt
- completed
- user_id (Foreign Key)

Relationship:

```
One User
      │
      │
      ▼
Many Tasks
```

---

## Future Improvements

- JWT Authentication
- Password Encryption
- Task Categories
- Task Priorities
- Reminder Notifications
- JavaFX GUI
- Docker Support
- Deployment to Cloud

---

## Status

🚧 This project is currently under active development.