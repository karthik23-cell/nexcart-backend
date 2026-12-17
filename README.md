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


## API Endpoints

Base URL: `http://localhost:8080`

### 1. Authentication APIs

| Method | Endpoint | Description | Authentication |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new user | Not required |
| POST | `/api/auth/login` | Authenticate user and generate JWT | Not required |

### 2. Product APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/products/add` | Add a new product | ADMIN |
| GET | `/api/products` | Retrieve all products | Public/Authenticated, based on security configuration |
| GET | `/api/products/{id}` | Retrieve product by ID | Public/Authenticated, based on security configuration |
| GET | `/api/products/search?keyword={keyword}` | Search products by keyword | Public/Authenticated, based on security configuration |
| GET | `/api/products/category/{category}` | Retrieve products by category | Public/Authenticated, based on security configuration |
| PUT | `/api/products/{id}` | Update product details | ADMIN |
| DELETE | `/api/products/{id}` | Delete a product | ADMIN |

### 3. Cart APIs

All cart endpoints require authentication. The authenticated user's identity is obtained from the JWT.

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/cart/add?productId={productId}` | Add a product to the cart |
| GET | `/api/cart/view` | Retrieve the authenticated user's cart |
| PUT | `/api/cart/update?cartId={cartId}&quantity={quantity}` | Update cart item quantity |
| DELETE | `/api/cart/remove?cartId={cartId}` | Remove an item from the cart |
| DELETE | `/api/cart/clear` | Clear the authenticated user's cart |

### Authentication Header

For secured endpoints, include the JWT in the request header:

`Authorization: Bearer <your_jwt_token>`

**Note:** Product endpoint access depends on the application's Spring Security configuration. ADMIN-only operations are protected using `@PreAuthorize`.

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
