# Spring Boot JWT Authentication Service

A **production-grade authentication service** built with **Spring Boot**, **Spring Security**, and **JWT**.
This project focuses on **correct authentication fundamentals**, not shortcuts or demo-only patterns.

---

## 📌 Purpose

This project exists to:

* Build authentication **the right way**
* Follow **real backend standards**, not YouTube hacks
* Serve as a **base module** for larger systems (monolith or microservices)

If authentication is weak, **everything else is pointless**. This project treats auth as a core system, not an add-on.

---

## 🚀 Core Features

* User registration with validation
* User login with credential verification
* JWT-based stateless authentication
* Password hashing using BCrypt
* Centralized API response structure
* Clean separation of concerns
* Ready for extension (roles, refresh tokens, etc.)

---

## 🛠 Tech Stack

| Technology      | Reason                               |
|-----------------|--------------------------------------|
| Java 17         | LTS, production-safe                 |
| Spring Boot     | Rapid, stable backend framework      |
| Spring Security | Industry standard security           |
| JWT             | Stateless auth                       |
| JPA / Hibernate | ORM                                  |
| Maven           | Dependency management                |
| PostgreSQL      | Production-grade relational database |

---

## 📂 Project Structure

```
src/main/java/com/self/authentication
│
├── config
│   └── SecurityConfig.java
│
├── controller
│   └── AuthController.java
│
├── dto
│   ├── ApiResponse.java
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   └── RegisterRequest.java
│
├── entity
│   └── User.java
│
├── repository
│   └── UserRepository.java
│
├── security
│   ├── CustomUserDetailsService.java
│   ├── JwtAuthenticationFilter.java
│   └── JwtService.java
│
├── service
│   └── AuthService.java
│
├── service/impl
│   └── AuthServiceImpl.java
│
└── exception
    └── GlobalExceptionHandler.java
```

This structure **scales**. No shortcuts. No fat controllers.

---

## 📦 API Response Standard (Important)

All APIs follow a **single response contract**.

```json
{
  "success": true,
  "message": "Operation successful",
  "data": {}
}
```

Why?

* Consistent frontend handling
* Easy logging & debugging
* Standard enterprise practice

---

## 🔐 API Endpoints

### 1️⃣ Register User

**Endpoint**

```
POST /api/auth/register
```

**Request**

```json
{
  "email": "user@example.com",
  "password": "password123"
}

```

**Response**

```json
{
  "success": 201,
  "message": "User registered successfully",
  "data": null
}
```

---

### 2️⃣ Login User

**Endpoint**

```
POST /api/auth/login
```

**Request**

```json
{
  "email": "user@example.com",
  "password": "password123"
}

```

**Response**

```json
{
  "status": 200,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "expiresIn": 3600
  }
}
```

Returning **only a token** is lazy.
Returning metadata is **professional**.

---

## 🔒 Authentication Flow

1. User registers
2. Password is hashed using BCrypt
3. User logs in
4. AuthenticationManager validates credentials
5. JWT is generated with expiry
6. Client sends JWT in header
7. JWT filter validates token for protected routes

**Authorization Header**

```
Authorization: Bearer <JWT_TOKEN>
```

---

## ⚙️ Security Configuration Principles

* Stateless sessions (`SessionCreationPolicy.STATELESS`)
* CSRF disabled (API-based auth)
* Public endpoints explicitly allowed
* All other endpoints secured
* PasswordEncoder bean (BCrypt)
* AuthenticationProvider via DaoAuthenticationProvider

No magic. No deprecated APIs.

---

## 🧪 Error Handling

All errors are handled centrally using `@ControllerAdvice`.

Example:

```json
{
  "status": 401,
  "message": "Invalid username or password"
}
```

No stack traces. No leaking internals.

---

## ▶️ Run the Application

### Prerequisites

* Java 17+
* Maven
* PostgreSQL

### Steps

```bash
mvn clean install
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

## 🔐 Security Practices Followed

* No plaintext passwords
* BCrypt hashing
* JWT expiration enforced
* Stateless authentication
* Clean auth boundaries
* No hardcoded secrets (env-based config)

---

## 🧱 Planned Enhancements (Realistic)

* Role-based authorization (RBAC)
* Refresh token flow
* Email verification
* Forgot password with token expiry
* Account lock after failed attempts
* Swagger / OpenAPI
* Docker support

No fake “AI auth” nonsense.

---

## 👨‍💻 Author

**Abhijeet Tiwari**
GitHub: [https://github.com/Abhijeet2230](https://github.com/Abhijeet2230)

---
