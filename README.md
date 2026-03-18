# 🚗 Car Rental Management System

A **production-ready RESTful backend** for a Car Rental Management System built with **Spring Boot 3**, **Java 21**, **Spring Data JPA**, **Hibernate**, and **PostgreSQL**. Fully documented with **Swagger UI (OpenAPI 3)**.

---

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Architecture](#project-architecture)
- [API Endpoints](#api-endpoints)
- [Swagger UI](#swagger-ui)
- [Database Schema](#database-schema)
- [Installation](#installation)
- [Run Instructions](#run-instructions)
- [Example API Requests](#example-api-requests)

---

## ✅ Features

### Customer
- Register & Login
- Browse available cars / search by brand or model
- Book a car (auto-calculates total price)
- View booking history / cancel bookings

### Admin
- View all users
- Add, update, delete cars / toggle availability
- View all bookings / update booking status

### System
- `totalPrice = pricePerDay × numberOfDays` (auto-calculated)
- Car availability auto-toggles on booking / cancellation
- Global exception handling with consistent JSON error format
- Input validation on all request bodies

---

## 🛠 Tech Stack

| Technology              | Version | Purpose                    |
|-------------------------|---------|----------------------------|
| Java                    | 21      | Programming Language        |
| Spring Boot             | 3.4.3   | Application Framework       |
| Spring Web              | –       | REST API Layer              |
| Spring Data JPA         | –       | ORM & Database Abstraction  |
| Hibernate               | –       | JPA Implementation          |
| PostgreSQL              | 15+     | Relational Database         |
| Maven                   | 3.8+    | Build Tool                  |
| Lombok                  | –       | Boilerplate Reduction       |
| SpringDoc OpenAPI       | 2.5.0   | Swagger UI (OpenAPI 3)      |
| Spring Validation       | –       | Bean Validation (JSR-380)   |

---

## 🏗 Project Architecture

```
car-rental-system/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/carrental/
    │   │   ├── CarRentalApplication.java
    │   │   ├── config/
    │   │   │   ├── CorsConfig.java
    │   │   │   └── OpenApiConfig.java          ← Swagger config
    │   │   ├── controller/
    │   │   │   ├── AuthController.java          ← /api/auth
    │   │   │   ├── UserController.java          ← /api/users
    │   │   │   ├── CarController.java           ← /api/cars
    │   │   │   └── BookingController.java       ← /api/bookings
    │   │   ├── service/
    │   │   │   ├── AuthService.java
    │   │   │   ├── UserService.java
    │   │   │   ├── CarService.java
    │   │   │   └── BookingService.java
    │   │   ├── repository/
    │   │   │   ├── UserRepository.java
    │   │   │   ├── CarRepository.java
    │   │   │   └── BookingRepository.java
    │   │   ├── entity/
    │   │   │   ├── User.java
    │   │   │   ├── Car.java
    │   │   │   └── Booking.java
    │   │   ├── dto/
    │   │   │   ├── RegisterRequest / LoginRequest / AuthResponse
    │   │   │   ├── UserResponse
    │   │   │   ├── CarRequest / CarResponse
    │   │   │   └── BookingRequest / BookingResponse
    │   │   └── exception/
    │   │       ├── ResourceNotFoundException.java
    │   │       ├── BadRequestException.java
    │   │       └── GlobalExceptionHandler.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/carrental/
            └── CarRentalApplicationTests.java
```

---

## 🔌 API Endpoints

### Auth — `/api/auth`

| Method | Endpoint              | Description       |
|--------|-----------------------|-------------------|
| POST   | `/api/auth/register`  | Register new user |
| POST   | `/api/auth/login`     | Login             |

### Users — `/api/users`

| Method | Endpoint           | Description           |
|--------|--------------------|-----------------------|
| POST   | `/api/users`       | Create user           |
| GET    | `/api/users`       | Get all users (Admin) |
| GET    | `/api/users/{id}`  | Get user by ID        |

### Cars — `/api/cars`

| Method | Endpoint                      | Description                    |
|--------|-------------------------------|--------------------------------|
| GET    | `/api/cars`                   | Get all cars                   |
| GET    | `/api/cars?available=true`    | Get available cars only        |
| GET    | `/api/cars?keyword=Toyota`    | Search by brand or model       |
| GET    | `/api/cars/{id}`              | Get car by ID                  |
| POST   | `/api/cars`                   | Add new car (Admin)            |
| PUT    | `/api/cars/{id}`              | Update car (Admin)             |
| DELETE | `/api/cars/{id}`              | Delete car (Admin)             |
| PATCH  | `/api/cars/{id}/availability` | Toggle availability (Admin)    |

### Bookings — `/api/bookings`

| Method | Endpoint                      | Description                    |
|--------|-------------------------------|--------------------------------|
| POST   | `/api/bookings`               | Create booking (auto price)    |
| GET    | `/api/bookings`               | Get all bookings (Admin)       |
| GET    | `/api/bookings?customerId=1`  | Get bookings by customer       |
| GET    | `/api/bookings/{id}`          | Get booking by ID              |
| DELETE | `/api/bookings/{id}`          | Cancel booking                 |
| PATCH  | `/api/bookings/{id}/status`   | Update status (Admin)          |

---

## 📖 Swagger UI

After running the application, open:

```
http://localhost:8081/swagger-ui/index.html
```

API JSON spec:
```
http://localhost:8081/v3/api-docs
```

---

## 🗄 Database Schema

### `users`

| Column   | Type    | Constraints           |
|----------|---------|-----------------------|
| id       | BIGINT  | PK, AUTO_INCREMENT    |
| name     | VARCHAR | NOT NULL              |
| email    | VARCHAR | NOT NULL, UNIQUE      |
| password | VARCHAR | NOT NULL              |
| phone    | VARCHAR | NOT NULL              |
| role     | VARCHAR | CUSTOMER / ADMIN      |

### `cars`

| Column               | Type          | Constraints     |
|----------------------|---------------|-----------------|
| id                   | BIGINT        | PK              |
| brand                | VARCHAR       | NOT NULL        |
| model                | VARCHAR       | NOT NULL        |
| year                 | INTEGER       | NOT NULL        |
| price_per_day        | DECIMAL(10,2) | NOT NULL        |
| availability         | BOOLEAN       | NOT NULL        |
| registration_number  | VARCHAR       | NOT NULL, UNIQUE|

### `bookings`

| Column         | Type          | Constraints                             |
|----------------|---------------|-----------------------------------------|
| id             | BIGINT        | PK                                      |
| customer_id    | BIGINT        | FK → users(id)                          |
| car_id         | BIGINT        | FK → cars(id)                           |
| start_date     | DATE          | NOT NULL                                |
| end_date       | DATE          | NOT NULL                                |
| total_price    | DECIMAL(10,2) | NOT NULL (auto-calculated)              |
| booking_status | VARCHAR       | PENDING / CONFIRMED / CANCELLED         |

---

## ⚙️ Installation

### Prerequisites

- **Java 21** — `java -version`
- **Maven 3.8+** — `mvn -version`
- **PostgreSQL 13+** running locally

### Step 1 — Clone repository

```bash
git clone https://github.com/your-username/car-rental-system.git
cd car-rental-system
```

### Step 2 — Create PostgreSQL database

```sql
CREATE DATABASE car_rental;
```

### Step 3 — Verify `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/car_rental
spring.datasource.username=postgres
spring.datasource.password=3904
server.port=8081
```

---

## ▶️ Run Instructions

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

### Or build JAR and run

```bash
mvn clean package -DskipTests
java -jar target/car-rental-system-1.0.0.jar
```

Server starts at → **http://localhost:8081**

---

## 🧪 Example API Requests

### Register a customer

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Smith",
    "email": "alice@example.com",
    "password": "pass123",
    "phone": "9999999999",
    "role": "CUSTOMER"
  }'
```

### Login

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"alice@example.com","password":"pass123"}'
```

### Add a car (Admin)

```bash
curl -X POST http://localhost:8081/api/cars \
  -H "Content-Type: application/json" \
  -d '{
    "brand": "Honda",
    "model": "City",
    "year": 2023,
    "pricePerDay": 60.00,
    "availability": true,
    "registrationNumber": "MH-12-CD-5678"
  }'
```

### Create a booking

```bash
curl -X POST http://localhost:8081/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "carId": 1,
    "startDate": "2026-04-01",
    "endDate": "2026-04-05"
  }'
```

> Response will include `"totalPrice": 240.00` (4 days × $60/day — auto-calculated)

### View Swagger UI

Open in browser:
```
http://localhost:8081/swagger-ui/index.html
```

---

 

<p align="center">Built with  using Spring Boot 3 + Java 21 + PostgreSQL</p>
