# Task Manager API

A RESTful Task Manager application built using Spring Boot. This project allows users to manage their tasks through CRUD operations and demonstrates backend development concepts such as REST APIs, Spring Boot, JPA, Hibernate, and MySQL.

## Current Progress

- ✅ Spring Boot project initialized
- ✅ User entity created
- ✅ Task entity created
- ⏳ Repository layer in progress
- ⏳ Service layer
- ⏳ Controller layer
- ⏳ Database integration
- ⏳ REST API endpoints
- ⏳ Testing with Postman

## Features

- User registration
- Create tasks
- View tasks
- Update tasks
- Delete tasks
- Assign tasks to users
- Store data in MySQL
- RESTful API endpoints

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Git & GitHub

## Project Structure

```
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── entity
│   │   └── config
│   └── resources
```

## Getting Started

### Prerequisites

- Java JDK 25 (or 21)
- Maven
- MySQL
- Git

### Installation

1. Clone the repository

```
git clone https://github.com/gaganshridhar/TASK-MANAGER-APP.git
```

2. Navigate to the project folder

```
cd TaskManager
```

3. Configure the database in `application.properties`.

4. Run the project

```
mvn spring-boot:run
```

## Future Improvements

- JWT Authentication
- Role-based authorization
- Pagination
- Search and filtering
- Swagger/OpenAPI documentation
- Unit and integration tests

## Author

Gagan Shridhar