# Online Shopping Microservices

Java 21 and Spring Boot microservices project for a college B.Tech final-year
assignment.

## Project Description

This project implements an online shopping workflow using independent business
services. A client sends requests to the API Gateway. Eureka registers and
discovers services. OpenFeign allows Order Service to call User, Product, and
Payment services. RabbitMQ carries an order-created event for demonstration.
Each business service uses its own MySQL database.

The project is an educational implementation. It does not include authentication,
authorization, real card processing, or production distributed transactions.

## Problem Statement

A single application becomes difficult to maintain when user management,
product inventory, order processing, and payment handling are combined. This
project separates those responsibilities into microservices and demonstrates
service discovery, API routing, database separation, inter-service calls, and
message-based event handling.

## Objectives

- Build independent Spring Boot services.
- Route external requests through an API Gateway.
- Register services with Eureka.
- Use MySQL database-per-service separation.
- Validate and manage products, users, orders, and simulated payments.
- Use OpenFeign for service-to-service calls.
- Publish and consume an order-created event using RabbitMQ.
- Provide reproducible database, Postman, setup, and demonstration artifacts.

## Technologies Used

- Java 21
- Spring Boot 3.4.5
- Spring Cloud 2024.0.2
- Spring Cloud Gateway
- Netflix Eureka
- OpenFeign
- Resilience4j
- Spring Data JPA and Hibernate
- MySQL 8
- RabbitMQ
- Maven
- Docker and Docker Compose
- Postman

## Microservices Description

| Component | Port | Responsibility | Database |
|---|---:|---|---|
| API Gateway | 8080 | Routes `/api/products/**`, `/api/users/**`, `/api/orders/**`, and `/api/payments/**` | None |
| Eureka Server | 8761 | Service registration and discovery | None |
| Product Service | 8081 | Product CRUD and stock adjustment | `productdb` |
| User Service | 8082 | User CRUD and email uniqueness check | `userdb` |
| Order Service | 8083 | Validates user/product, reserves stock, calculates total, creates payment, publishes event | `orderdb` |
| Payment Service | 8084 | Stores simulated payment records and consumes order events | `paymentdb` |

The Order Service flow is:

1. Get the user through the User Service.
2. Get the product through the Product Service.
3. Validate quantity and calculate the total.
4. Reduce stock through the Product Service.
5. Save the order.
6. Publish the order-created event to RabbitMQ.
7. Call the Payment Service synchronously.
8. Set the order status to `PAID` or `PAYMENT_FAILED`.

## Architecture Diagram

The diagram contains only components present in the project.

![Microservices Architecture](architecture/microservices-architecture.png)

Mermaid source: [microservices-architecture.mmd](architecture/microservices-architecture.mmd)

## Project Folder Structure

```text
online-shopping-microservices/
├── api-gateway/
├── discovery-server/
├── product-service/
├── user-service/
├── order-service/
├── payment-service/
├── database/
│   ├── init/01-create-databases.sql
│   ├── schema.sql
│   └── sample-data.sql
├── postman/
│   ├── Online-Shopping-Microservices.postman_collection.json
│   └── screenshots/README.md
├── architecture/
│   ├── microservices-architecture.mmd
│   └── microservices-architecture.png
├── screenshots/README.md
├── demo/demonstration-link.md
├── docker-compose.yml
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```

Each business service contains its own `pom.xml`, Java source code,
`application.properties`, and Dockerfile.

## Database Schema

The SQL scripts are in [database/schema.sql](database/schema.sql). They create:

- `productdb.products`
- `userdb.users`
- `orderdb.orders`
- `paymentdb.payments`

### Table Details

| Database | Table | Important Columns |
|---|---|---|
| `productdb` | `products` | `id`, `name`, `description`, `price`, `quantity` |
| `userdb` | `users` | `id`, `name`, `email`, `phone` |
| `orderdb` | `orders` | `id`, `user_id`, `product_id`, `quantity`, `total_amount`, `status`, `created_at` |
| `paymentdb` | `payments` | `id`, `order_id`, `user_id`, `amount`, `status`, `created_at` |

`users.email` has a unique constraint. `orders.user_id` and `orders.product_id`
are logical cross-service references, but database foreign keys are not created
because each service owns a separate database. `payments.order_id` and
`payments.user_id` are also logical references.

The JPA services use `spring.jpa.hibernate.ddl-auto=update`. The SQL script is
provided for manual setup and assignment evidence. [sample-data.sql](database/sample-data.sql)
adds one product and one user only. Orders and payments should be created through
the APIs.

## API Endpoints

Use `http://localhost:8080` through the Gateway. Direct service URLs can be used
for debugging.

| Method | Endpoint | Success Response |
|---|---|---|
| POST | `/api/products` | `201` with created product |
| GET | `/api/products` | `200` with product list |
| GET | `/api/products/{id}` | `200` with product |
| PUT | `/api/products/{id}` | `200` with updated product |
| PATCH | `/api/products/{id}/stock?delta=-2` | `200` with updated product |
| DELETE | `/api/products/{id}` | `204` |
| POST | `/api/users` | `201` with created user |
| GET | `/api/users` | `200` with user list |
| GET | `/api/users/{id}` | `200` with user |
| PUT | `/api/users/{id}` | `200` with updated user |
| DELETE | `/api/users/{id}` | `204` |
| POST | `/api/orders` | `201` with created order |
| GET | `/api/orders` | `200` with order list |
| GET | `/api/orders/{id}` | `200` with order |
| PUT | `/api/orders/{id}/status?value=SHIPPED` | `200` with updated order |
| POST | `/api/payments` | `201` with created payment |
| GET | `/api/payments/{id}` | `200` with payment |

Valid order statuses are `CREATED`, `PAID`, `PAYMENT_FAILED`, `CANCELLED`,
`SHIPPED`, and `DELIVERED`.

### Request Examples

Create product:

```json
{"name":"Laptop","description":"Dell Inspiron Laptop","price":55000,"quantity":10}
```

Create user:

```json
{"name":"Asha Rao","email":"asha@example.com","phone":"9876543210"}
```

Create order:

```json
{"userId":1,"productId":1,"quantity":2}
```

Create payment:

```json
{"orderId":1,"userId":1,"amount":110000}
```

## Prerequisites

- JDK 21
- Maven 3.9 or later
- MySQL 8.x
- RabbitMQ 3.x, or Docker Desktop
- Postman
- Git

Check tools:

```bash
java -version
mvn -version
mysql --version
```

## Installation and Setup

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd online-shopping-microservices
```

### 2. Build the project

```bash
mvn clean package
```

### 3. Configure local credentials

Copy `.env.example` to `.env` for Docker Compose and replace placeholders.
For local Maven execution, set `DB_USER`, `DB_PASSWORD`, `DB_URL`, and
`EUREKA_URL`. Set `RABBITMQ_HOST`, `RABBITMQ_USER`, and `RABBITMQ_PASSWORD`
for RabbitMQ.

Do not commit `.env` or real passwords.

## MySQL Configuration

Create databases and tables manually:

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/sample-data.sql
```

The service properties use:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/<database>}
spring.datasource.username=${DB_USER:change_me}
spring.datasource.password=${DB_PASSWORD:change_me}
```

The database names are `productdb`, `userdb`, `orderdb`, and `paymentdb`.

## Steps to Run the Application

### Option A: Docker Compose

```bash
cp .env.example .env
docker compose up --build
```

The Compose file starts MySQL, RabbitMQ, Eureka, all business services, and the
Gateway. Stop it with:

```bash
docker compose down
```

### Option B: Run with Maven

Start MySQL and RabbitMQ first. Then open separate terminals:

```bash
mvn -f discovery-server/pom.xml spring-boot:run
mvn -f product-service/pom.xml spring-boot:run
mvn -f user-service/pom.xml spring-boot:run
mvn -f payment-service/pom.xml spring-boot:run
mvn -f order-service/pom.xml spring-boot:run
mvn -f api-gateway/pom.xml spring-boot:run
```

Start Eureka first. Start Product, User, Payment, and Order services before the
Gateway. Wait for each service to display a successful startup message.

Open:

- Eureka: `http://localhost:8761`
- Gateway: `http://localhost:8080`
- Gateway health: `http://localhost:8080/actuator/health`

## Postman API Testing

Import:

`postman/Online-Shopping-Microservices.postman_collection.json`

The collection uses `baseUrl = http://localhost:8080`. It includes product,
user, order, and payment requests and checks common success status codes.

Recommended test sequence:

1. Create a user.
2. Create a product.
3. List users and products.
4. Create an order.
5. Get the order.
6. Get the payment created by the order flow.
7. Adjust stock.
8. Update order status.
9. Delete test records if required.

The collection is an executable specification. It does not claim that the APIs
were run unless you capture and add actual screenshots.

## Application Execution Screenshots

The repository contains capture instructions, not fake runtime images:

- [Application screenshots instructions](screenshots/README.md)
- [Postman screenshots instructions](postman/screenshots/README.md)

Capture startup, Eureka, MySQL, Postman, RabbitMQ/event, and error-free output
screenshots only after successful execution.

## Working Project Demonstration

Use [demo/demonstration-link.md](demo/demonstration-link.md) for the
step-by-step demonstration script. It explains how to start services, connect
MySQL and RabbitMQ, show Eureka, and test the APIs in Postman. Add your actual
recorded video link to that file after capture.

## Security and GitHub Preparation

- `.env` and IDE/build outputs are ignored.
- Database credentials are supplied through environment variables.
- Replace all `change_me` values before use.
- Do not commit real passwords, API keys, tokens, or payment secrets.
- The project stores only simulated payment fields.

## Future Enhancements

- Add authentication and authorization.
- Add Flyway or Liquibase database migrations.
- Add distributed transaction or saga handling.
- Add request idempotency and retry policy.
- Add centralized logging and monitoring.
- Add automated unit and integration tests.
- Add Kubernetes deployment files.

## Conclusion

This project demonstrates a practical Java microservices architecture using
Spring Boot, Spring Cloud, Eureka, API Gateway, OpenFeign, RabbitMQ, and MySQL.
The repository contains source code, database scripts, API collection,
architecture diagram, setup instructions, and a demonstration script suitable
for a B.Tech college submission.
