# NexCart – E-Commerce Backend Application

## Overview

NexCart is a backend e-commerce application developed using Java 17 and Spring Boot. It provides RESTful APIs for user authentication, role-based authorization, and cart management.

The application uses Spring Security and JSON Web Tokens (JWT) to secure endpoints and ensure that users can access resources according to their roles and authentication status.

## Technologies Used

- **Programming Language:** Java 17
- **Backend Framework:** Spring Boot 3.5.14
- **Security:** Spring Security, JWT
- **Persistence:** Spring Data JPA, Hibernate
- **Database:** MySQL
- **API Architecture:** RESTful APIs
- **Build Tool:** Maven
- **Version Control:** Git, GitHub
- **IDE:** IntelliJ IDEA

## Features

### 1. User Authentication
- User registration and login.
- JWT-based authentication.
- Bearer token validation using a custom authentication filter.
- User details retrieval through `UserDetailsService`.

### 2. Role-Based Authorization
- Secured application endpoints using Spring Security.
- Role-based access control.
- Authentication context management using `SecurityContextHolder`.

### 3. Cart Management
- Add products to the cart.
- Retrieve cart details.
- Manage cart items.
- Restrict cart access to the authenticated user.

### 4. Database Management
- MySQL integration using Spring Data JPA and Hibernate.
- Entity relationships between users, carts, and products.

## Security Implementation

NexCart uses Spring Security with JWT-based authentication.

The authentication flow includes:

1. A user registers or logs in.
2. The application authenticates the user.
3. A JWT is generated after successful authentication.
4. The client sends the token in the Authorization header as a Bearer token.
5. A custom `OncePerRequestFilter` validates the token.
6. `UserDetailsService` retrieves the user details.
7. `SecurityContextHolder` maintains the authenticated user's security context.

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17)
- Maven
- MySQL
- Git

### Clone the Repository

```bash
git clone https://github.com/karthik23-cell/nexcart-backend.git
```

### Database Configuration

1. Create a MySQL database for the application.
2. Open `src/main/resources/application.properties`.
3. Configure your database connection details:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

Replace the placeholders with your local MySQL database details.

### Run the Application

Navigate to the project directory and execute:

```bash
mvn spring-boot:run
```

The Spring Boot application will start using the configured settings.

## Repository

GitHub: https://github.com/karthik23-cell/nexcart-backend

## Author

**Karthik Nayakuni**

Java Backend Developer
