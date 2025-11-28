# Digital Banking System

A Spring Boot-based digital banking application that provides wallet management and authentication services. This project implements a RESTful API for user registration, authentication, and digital wallet operations.

---

##  Project Overview

This Digital Banking System is a backend application built using **Spring Boot 4.0** and **Java 21**. It provides core banking functionalities including:

- User Registration & Authentication
- Session-based Security
- Digital Wallet Management
- Deposit & Withdrawal Operations
- Transaction Tracking

The application uses **JSON file-based storage** instead of a traditional database, making it lightweight and easy to set up for development and testing purposes.

---

##  Team Members & Contributions

| Name | Roll Number | Module | Description |
|------|-------------|--------|-------------|
| **Sasipreetam Sajja** | BT2024124 | Model | Designed and implemented data models including `User`, `Transaction`, `Role`, `TransactionType`, and `TransactionStatus` |
| **Laksh Chovatiya** | BT2024056 | AuthService | Implemented authentication service with user registration, login, logout, and session management |
| **Srijan Gupta** | BT2024098 | Exception Handling | Created global exception handler with custom `ApiError` responses and security exception handling |
| **Kkshiteej N Tiwari** | BT2024154 | Repository | Developed JSON file-based data repository for persistent storage of users and transactions |
| **Aditya Mittal** | BT2024188 | Controller | Built REST controllers for authentication and wallet endpoints |
| **Ridwan Umar** | BT2024217 | WalletService | Implemented wallet operations including balance inquiry, deposits, and withdrawals |

---

##  Project Structure

```
digital-banking-system/
├── src/
│   ├── main/
│   │   ├── java/com/spring_project/digital_banking_system/
│   │   │   ├── DigitalBankingSystemApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── SessionAuthenticationFilter.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   └── WalletController.java
│   │   │   ├── exception/
│   │   │   │   ├── ApiError.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── model/
│   │   │   │   ├── Role.java
│   │   │   │   ├── Transaction.java
│   │   │   │   ├── TransactionStatus.java
│   │   │   │   ├── TransactionType.java
│   │   │   │   └── User.java
│   │   │   ├── repository/
│   │   │   │   └── DataRepository.java
│   │   │   └── service/
│   │   │       ├── AuthService.java
│   │   │       └── WalletService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── data/
│   ├── users.json
│   └── transactions.json
└── pom.xml
```

---

##  Progress Completed

###  Models (Sasipreetam Sajja - BT2024124)
- **User Model**: Complete user entity with id, username, email, password, role, balance, and auto-generated wallet code
- **Transaction Model**: Transaction entity tracking sender, receiver, amount, type, and status
- **Enums**: 
  - `Role` (USER, ADMIN)
  - `TransactionType` (DEPOSIT, WITHDRAWAL, TRANSFER, BANK_TRANSFER)
  - `TransactionStatus` (SUCCESS, FAILED)

###  Repository Layer (Kkshiteej N Tiwari - BT2024154)
- JSON file-based data persistence using Jackson ObjectMapper
- CRUD operations for Users and Transactions
- Auto ID generation for new records
- File read/write utilities with error handling

###  Authentication Service (Laksh Chovatiya - BT2024056)
- User registration with validation
- Login with session creation
- Logout with session invalidation
- Session-based user identification
- Spring Security integration

###  Wallet Service (Ridwan Umar - BT2024217)
- Balance inquiry
- Deposit functionality with transaction logging
- Withdrawal with balance validation
- Transaction history tracking
- Failed transaction recording for insufficient balance

###  Controllers (Aditya Mittal - BT2024188)
- **AuthController**: `/api/auth/*` endpoints
  - POST `/register` - User registration
  - POST `/login` - User login
  - POST `/logout` - User logout
- **WalletController**: `/api/wallet/*` endpoints
  - GET `/balance` - Get wallet balance
  - POST `/deposit` - Deposit money
  - POST `/withdraw` - Withdraw money

###  Exception Handling (Srijan Gupta - BT2024098)
- Global exception handler with `@RestControllerAdvice`
- Custom `ApiError` response format
- HTTP status code resolution based on exception type
- Authentication and authorization error handling
- Security filter integration for unauthenticated/forbidden access

---

##  Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming Language |
| Spring Boot | 4.0.0 | Application Framework |
| Spring Security | - | Authentication & Authorization |
| Spring Validation | - | Input Validation |
| Jackson | - | JSON Processing |
| Maven | - | Build Tool |

---

##  API Endpoints

### Authentication Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register a new user | No |
| POST | `/api/auth/login` | User login | No |
| POST | `/api/auth/logout` | User logout | Yes |

### Wallet Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/wallet/balance` | Get wallet balance | Yes |
| POST | `/api/wallet/deposit` | Deposit money | Yes |
| POST | `/api/wallet/withdraw` | Withdraw money | Yes |

---

##  Setup & Installation

### Prerequisites
- Java 21 or higher
- Maven 3.6+

### Steps to Run

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd digital-banking-system
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080`

---

##  API Usage Examples

### Register a User
```http
POST /api/auth/register
Content-Type: application/json

{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "securepassword123"
}
```

### Login
```http
POST /api/auth/login
Content-Type: application/json

{
    "username": "john_doe",
    "password": "securepassword123"
}
```

### Deposit Money
```http
POST /api/wallet/deposit
Content-Type: application/json
Cookie: JSESSIONID=<session-id>

{
    "amount": 1000.00
}
```

### Withdraw Money
```http
POST /api/wallet/withdraw
Content-Type: application/json
Cookie: JSESSIONID=<session-id>

{
    "amount": 500.00
}
```

### Check Balance
```http
GET /api/wallet/balance
Cookie: JSESSIONID=<session-id>
```

---

##  Configuration

The application can be configured via `application.properties`:

| Property | Default Value | Description |
|----------|---------------|-------------|
| `server.port` | 8080 | Server port |
| `server.servlet.session.timeout` | 30m | Session timeout duration |

---

##  Data Storage

Data is persisted in JSON files located in the `data/` directory:

- `users.json` - Stores user information
- `transactions.json` - Stores transaction history

---

##  Security Features

- Session-based authentication
- HTTP-only session cookies
- Password validation
- Role-based access control (USER, ADMIN)
- Global exception handling for security errors

---

##  Project Status

**Current Phase**: Core Development Complete 

This README documents the progress made on the Digital Banking System project as of **November 2024**.

---


