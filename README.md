# 🛒 Ecommerce Management System - Backend

## 📖 Project Overview

The Ecommerce Management System Backend is a RESTful API built using Spring Boot. It provides secure authentication, product management, category management, shopping cart, order processing, inventory management, and user management for the Ecommerce Management System. The backend uses JWT authentication, Spring Security, and MySQL for secure and reliable data management.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA (Hibernate)
- JWT Authentication
- MySQL
- Maven
- Docker
- REST API

---

## ✨ Features

- User Registration & Login
- JWT Authentication & Authorization
- Role-Based Access Control (Admin & Customer)
- Product Management
- Category Management
- Shopping Cart APIs
- Order Management
- Inventory Management
- Customer Management
- Secure REST APIs
- Global Exception Handling
- Database Integration using JPA/Hibernate

---

## 📁 Project Structure

```text
.
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── ecommerce
│   │   │           ├── config
│   │   │           ├── controller
│   │   │           ├── dto
│   │   │           ├── entity
│   │   │           ├── exception
│   │   │           ├── repository
│   │   │           ├── security
│   │   │           ├── service
│   │   │           ├── util
│   │   │           └── EcommerceApplication.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── static
│   └── test
│       └── java
└── target
```

---

## ⚙️ Installation

### Clone Repository

```bash
git clone https://github.com/thmdarif/com-ecommerce-backend.git
```

### Navigate to Project

```bash
cd com-ecommerce-backend
```

### Configure Database

Create a MySQL database:

```sql
CREATE DATABASE ecommerce_db;
```

Update the database configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

---

## ▶️ Run the Application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Or using Maven:

```bash
mvn spring-boot:run
```

The backend runs on:

```
http://localhost:8080
```

---

## 📦 Build Project

```bash
./mvnw clean package
```

The generated JAR file will be available in:

```text
target/
```

---

## 🔗 API Base URL

Local

```
http://localhost:8080/api
```

Production

```
https://com-ecommerce-backend.onrender.com/api
```

---

## 🗄️ Database

- MySQL
- Spring Data JPA
- Hibernate ORM

---

## 🔐 Authentication

JWT (JSON Web Token)

Protected APIs require:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

## 🌐 Deployment

Backend (Render)

```
https://com-ecommerce-backend.onrender.com
```

Frontend (Vercel)

```
https://com-ecommerce-frontend.vercel.app
```

---

## 📄 API Documentation

Import the provided Postman Collection to test all REST APIs.

---

## 👨‍💻 Author

** thmdarif **

GitHub: https://github.com/thmdarif