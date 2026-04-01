# 🛒 E-Commerce REST API

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.13-brightgreen?style=flat-square&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=flat-square&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat-square&logo=docker)
![JWT](https://img.shields.io/badge/JWT-Auth-black?style=flat-square&logo=jsonwebtokens)
![Swagger](https://img.shields.io/badge/Swagger-UI-85EA2D?style=flat-square&logo=swagger)

A fully functional **E-Commerce REST API** built with Spring Boot 3, featuring JWT authentication, role-based access control, shopping cart management, order processing with email notifications, and Docker deployment.

---

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Security](#security)
- [Testing](#testing)
- [Docker](#docker)

---

## ✨ Features

- **JWT Authentication** — Secure register/login with BCrypt password encoding
- **Role-Based Access Control** — USER and ADMIN roles with Spring Security
- **Product Management** — Full CRUD with pagination, search, and category filtering
- **Shopping Cart** — Add, remove, update items with real-time stock validation
- **Order Processing** — Checkout from cart, automatic stock update, order history
- **Email Notifications** — Automatic email on order confirmation and status update via Mailtrap
- **Global Exception Handling** — Consistent error responses across all endpoints
- **API Documentation** — Swagger UI with Bearer token support
- **Docker Support** — One-command deployment with Docker Compose

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Programming language |
| Spring Boot | 3.5.13 | Application framework |
| Spring Security | 6 | Authentication & authorization |
| Spring Data JPA | 3.x | Database ORM |
| PostgreSQL | 15 | Relational database |
| JWT (jjwt) | 0.11.5 | Token-based authentication |
| JavaMailSender | — | Email notifications |
| Springdoc OpenAPI | 2.2.0 | Swagger UI documentation |
| Lombok | latest | Boilerplate code reduction |
| JUnit 5 + Mockito | — | Unit testing |
| Docker + Compose | — | Containerization |

---

## 📁 Project Structure

```
ecommerce-api/
├── src/
│   └── main/
│       ├── java/com/myFullstack/ecommerce_api/
│       │   ├── config/
│       │   │   ├── SecurityConfig.java        # Spring Security + JWT filter chain
│       │   │   └── SwaggerConfig.java         # OpenAPI configuration with Bearer auth
│       │   ├── controller/
│       │   │   ├── AuthController.java        # POST /api/auth/register & /login
│       │   │   ├── ProductController.java     # CRUD products + pagination + filters
│       │   │   ├── CartController.java        # Add, view, remove cart items
│       │   │   └── OrderController.java       # Checkout, order history, status update
│       │   ├── dto/
│       │   │   ├── request/
│       │   │   │   ├── RegisterRequest.java   # name, email, password with @Valid
│       │   │   │   ├── LoginRequest.java      # email, password
│       │   │   │   └── ProductRequest.java    # name, price, stock, category
│       │   │   └── response/
│       │   │       ├── AuthResponse.java      # token, name, email, role
│       │   │       ├── ProductResponse.java   # product data for client
│       │   │       ├── CartItemResponse.java  # single cart line with subtotal
│       │   │       ├── CartResponse.java      # full cart with total amount
│       │   │       └── OrderResponse.java     # order data with items list
│       │   ├── entity/
│       │   │   ├── User.java                  # @Entity — users table
│       │   │   ├── Product.java               # @Entity — products table
│       │   │   ├── CartItem.java              # @Entity — cart_items table
│       │   │   └── Order.java                 # @Entity — orders + OrderItem @Embeddable
│       │   ├── enums/
│       │   │   ├── Role.java                  # USER, ADMIN
│       │   │   └── OrderStatus.java           # PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
│       │   ├── exception/
│       │   │   ├── GlobalExceptionHandler.java      # @RestControllerAdvice
│       │   │   ├── ResourceNotFoundException.java   # 404 errors
│       │   │   └── InsufficientStockException.java  # 400 stock errors
│       │   ├── repository/
│       │   │   ├── UserRepository.java        # findByEmail, existsByEmail
│       │   │   ├── ProductRepository.java     # findByCategory, findByNameContaining
│       │   │   ├── CartItemRepository.java    # findByUser, findByUserAndProduct
│       │   │   └── OrderRepository.java       # findByUserOrderByCreatedAtDesc
│       │   ├── security/
│       │   │   ├── JwtHelper.java             # generate, validate, extract token
│       │   │   ├── JwtAuthFilter.java         # intercept every request, validate JWT
│       │   │   └── UserDetailsServiceImpl.java # load user by email for Spring Security
│       │   ├── service/
│       │   │   ├── AuthService.java           # interface
│       │   │   ├── ProductService.java        # interface
│       │   │   ├── CartService.java           # interface
│       │   │   ├── OrderService.java          # interface
│       │   │   ├── EmailService.java          # interface
│       │   │   └── impl/
│       │   │       ├── AuthServiceImpl.java   # register + login logic
│       │   │       ├── ProductServiceImpl.java # CRUD + pagination logic
│       │   │       ├── CartServiceImpl.java   # cart management logic
│       │   │       ├── OrderServiceImpl.java  # checkout + stock + email logic
│       │   │       └── EmailServiceImpl.java  # JavaMailSender implementation
│       │   └── EcommerceApplication.java
│       └── resources/
│           ├── application.properties
│           └── application-docker.properties
├── src/test/
│   └── java/com/myFullstack/ecommerce_api/
│       ├── controller/
│       │   └── ProductControllerTest.java
│       └── service/
│           ├── AuthServiceImplTest.java
│           └── OrderServiceImplTest.java
├── docker-compose.yml
├── Dockerfile
└── pom.xml
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL 16 (or Docker)
- Mailtrap account (free) for email testing

### Option 1 — Run with Docker (recommended)

```bash
# Clone the project
git clone https://github.com/chaimaa123-info/ecommerce-api.git
cd ecommerce-api

# Start the application + PostgreSQL
docker-compose up --build

# API is available at:
# http://localhost:8080
# Swagger UI: http://localhost:8080/swagger-ui.html
```

### Option 2 — Run locally

**1. Create the PostgreSQL database**
```sql
CREATE DATABASE ecommercedb;
```

**2. Configure `application.properties`**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_api
spring.datasource.username=your_username
spring.datasource.password=your_password

jwt.secret=your_jwt_secret_key
jwt.expiration=86400000

spring.mail.host=sandbox.smtp.mailtrap.io
spring.mail.port=587
spring.mail.username=your_mailtrap_username
spring.mail.password=your_mailtrap_password
```

**3. Run the application**
```bash
mvn spring-boot:run
```

**4. Access Swagger UI**
```
http://localhost:8080/swagger-ui.html
```

---

## 📡 API Endpoints

### 🔐 Authentication — `/api/auth`

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/auth/register` | ❌ Public | Create a new account |
| POST | `/api/auth/login` | ❌ Public | Login and receive JWT token |

**Register request body:**
```json
{
  "name": "Sara",
  "email": "sara@gmail.com",
  "password": "123456"
}
```

**Login response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "name": "Sara",
  "email": "sara@gmail.com",
  "role": "USER"
}
```

> Copy the token and add it in Postman: **Authorization → Bearer Token → paste token**

---

### 📦 Products — `/api/products`

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/api/products` | ❌ Public | Get all products with pagination |
| GET | `/api/products/{id}` | ❌ Public | Get product by ID |
| POST | `/api/products/admin` | ✅ ADMIN | Create a new product |
| PUT | `/api/products/admin/{id}` | ✅ ADMIN | Update a product |
| DELETE | `/api/products/admin/{id}` | ✅ ADMIN | Delete a product |

**Pagination & Filters:**
```
GET /api/products?category=Electronics&search=laptop&page=0&size=10&sortBy=price
```

**Create product request body (ADMIN):**
```json
{
  "name": "Laptop Pro",
  "description": "High performance laptop",
  "price": 1299.0,
  "stock": 15,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop.jpg"
}
```

---

### 🛒 Cart — `/api/cart`

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/cart/add?productId=1&quantity=2` | ✅ USER | Add product to cart |
| GET | `/api/cart` | ✅ USER | View current cart |
| DELETE | `/api/cart/{itemId}` | ✅ USER | Remove item from cart |
| DELETE | `/api/cart/clear` | ✅ USER | Clear entire cart |

**Cart response:**
```json
{
  "items": [
    {
      "cartItemId": 1,
      "productId": 1,
      "productName": "Laptop Pro",
      "price": 1299.0,
      "quantity": 2,
      "subtotal": 2598.0
    }
  ],
  "total": 2598.0
}
```

---

### 📋 Orders — `/api/orders`

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/orders/checkout` | ✅ USER | Create order from cart |
| GET | `/api/orders/my-orders` | ✅ USER | Get all my orders |
| GET | `/api/orders/{id}` | ✅ USER | Get order by ID |
| PATCH | `/api/orders/admin/{id}/status?status=SHIPPED` | ✅ ADMIN | Update order status |

**Checkout response:**
```json
{
  "id": 1,
  "status": "PENDING",
  "totalAmount": 2598.0,
  "createdAt": "2024-01-15T10:30:00",
  "items": [
    {
      "productId": 1,
      "productName": "Laptop Pro",
      "quantity": 2,
      "price": 1299.0
    }
  ]
}
```

**Order Status values:**
```
PENDING → CONFIRMED → SHIPPED → DELIVERED
                              ↘ CANCELLED
```

---

## 🔒 Security

This project uses **JWT (JSON Web Token)** for stateless authentication.

### How it works

```
1. Client sends POST /api/auth/login with credentials
2. Server validates and returns a JWT token (valid 24h)
3. Client includes token in every request:
   Authorization: Bearer eyJhbGci...
4. JwtAuthFilter intercepts every request and validates the token
5. Spring Security checks roles for protected endpoints
```

### Protected Endpoints

- `USER` role — Cart and Order endpoints (requires login)
- `ADMIN` role — Create/Edit/Delete products, Update order status

### Passwords

All passwords are encoded with **BCrypt** before storage. Plain text passwords are never stored in the database.

---

## 🧪 Testing

The project includes unit tests for the service layer and controller layer.

```bash
# Run all tests
mvn test
```

### Test Coverage

| Test Class | What is tested |
|---|---|
| `AuthServiceImplTest` | Register success, duplicate email exception |
| `OrderServiceImplTest` | Checkout success, empty cart exception, insufficient stock exception |
| `ProductControllerTest` | GET all products, GET product by ID |

### Example Test

```java
@Test
void createOrder_ShouldDecreaseStock_AndSendEmail() {
    // Given
    User user = User.builder().email("test@test.com").name("Test").build();
    Product product = Product.builder().name("Laptop").price(999.0).stock(10).build();
    CartItem cartItem = CartItem.builder().user(user).product(product).quantity(2).build();

    // When
    OrderResponse response = orderService.createOrderFromCart("test@test.com");

    // Then
    assertEquals(1998.0, response.getTotalAmount());
    verify(productRepository).save(argThat(p -> p.getStock() == 8));
    verify(emailService).sendOrderConfirmation(any(), any(), any());
}
```

---

## 🐳 Docker

The project is fully containerized with Docker Compose.

### Services

```yaml
services:
  postgres:    # PostgreSQL 15 database
  app:         # Spring Boot application
```

### Commands

```bash
# Start everything
docker-compose up --build

# Start in background
docker-compose up -d --build

# Stop everything
docker-compose down

# View logs
docker-compose logs -f app

# Reset database
docker-compose down -v
```

### Environment Variables

| Variable | Default | Description |
|---|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://postgres:5432/ecommercedb` | Database URL |
| `SPRING_DATASOURCE_USERNAME` | `postgres` | Database user |
| `SPRING_DATASOURCE_PASSWORD` | `postgres` | Database password |
| `SPRING_PROFILES_ACTIVE` | `docker` | Active profile |

---

## 📧 Email Notifications

Emails are sent automatically in two situations:

1. **Order Confirmation** — when a user completes checkout
2. **Status Update** — when an admin changes the order status

For development, emails are captured by **Mailtrap** (no real emails sent).

To configure Mailtrap:
1. Create a free account at [mailtrap.io](https://mailtrap.io)
2. Go to **Sandboxes → My Inbox → Integration tab**
3. Copy your SMTP credentials into `application.properties`

---

## 🗄 Database Schema

```
users
├── id (PK)
├── name
├── email (UNIQUE)
├── password (BCrypt)
└── role (USER/ADMIN)

products
├── id (PK)
├── name
├── description
├── price
├── stock
├── category
└── image_url

cart_items
├── id (PK)
├── user_id (FK → users)
├── product_id (FK → products)
└── quantity

orders
├── id (PK)
├── user_id (FK → users)
├── status (PENDING/CONFIRMED/SHIPPED/DELIVERED/CANCELLED)
├── total_amount
└── created_at

order_items
├── order_id (FK → orders)
├── product_id
├── product_name
├── quantity
└── price
```

---

## 👤 Author

**Your Name**
- GitHub: [@your-username](https://github.com/chaimaa123-info)
- LinkedIn: [your-linkedin](https://linkedin.com/in/Chaimaa Hajib)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).