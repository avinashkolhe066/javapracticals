# Spring Hibernate CRUD Application

This project demonstrates a simple CRUD (Create, Read, Update, Delete) application using Spring Framework and Hibernate ORM with annotations for entity mapping and dependency injection.

## Project Structure

```
spring-hibernate-crud
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── example
│       │           └── crud
│       │               ├── Application.java
│       │               ├── config
│       │               │   └── HibernateConfig.java
│       │               ├── controller
│       │               │   └── UserController.java
│       │               ├── entity
│       │               │   └── User.java
│       │               ├── repository
│       │               │   ├── UserRepository.java
│       │               │   └── UserRepositoryImpl.java
│       │               └── service
│       │                   ├── UserService.java
│       │                   └── UserServiceImpl.java
│       └── resources
│           ├── application.properties
│           └── hibernate.cfg.xml
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher
- Apache Maven
- A relational database (e.g., MySQL, PostgreSQL)

### Setup

1. Clone the repository:

   ```
   git clone <repository-url>
   cd spring-hibernate-crud
   ```

2. Update the `application.properties` file in `src/main/resources` with your database connection details.

3. Build the project using Maven:

   ```
   mvn clean install
   ```

### Running the Application

1. Run the application:

   ```
   mvn spring-boot:run
   ```

2. Access the API endpoints using a tool like Postman or cURL.

### API Endpoints

- **Create User**: `POST /users`
- **Get User by ID**: `GET /users/{id}`
- **Update User**: `PUT /users/{id}`
- **Delete User**: `DELETE /users/{id}`
- **Get All Users**: `GET /users`

### License

This project is licensed under the MIT License. See the LICENSE file for details.