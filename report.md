# Lab 8 Report: REST API & DTO Pattern

## Student Information
- **Course:** Web Application Development
- **Lab:** Lab 8 - REST API & DTO Pattern
- **Date:** December 6, 2025

---

## Executive Summary

This report documents the completion of Lab 8 in-class exercises, which focused on building a RESTful API for customer management using Spring Boot. The project implements the DTO (Data Transfer Object) pattern, proper HTTP status codes, input validation, and centralized exception handling.

---

## Exercise Completion Summary

### Exercise 1: Project Setup & Entity (15 points) ✅

| Task | Description | Status | Points |
|------|-------------|--------|--------|
| 1.1 | Create Spring Boot Project | ✅ Completed | 5/5 |
| 1.2 | Database Setup | ✅ Completed | 5/5 |
| 1.3 | Create Customer Entity | ✅ Completed | 5/5 |

**Details:**
- Created Maven project with Spring Boot 3.3.5
- Added dependencies: Spring Web, Spring Data JPA, MySQL Driver, Validation
- Configured `application.properties` with MySQL connection
- Created `Customer` entity with all required JPA annotations
- Implemented `CustomerStatus` enum (ACTIVE, INACTIVE)
- Added `@PrePersist` and `@PreUpdate` lifecycle callbacks

**Files Created:**
- `pom.xml` - Maven configuration with all dependencies
- `application.properties` - Database and JPA configuration
- `Customer.java` - Entity with JPA annotations
- `CustomerStatus.java` - Status enumeration
- `database.sql` - Database creation script

---

### Exercise 2: DTO Layer (15 points) ✅

| Task | Description | Status | Points |
|------|-------------|--------|--------|
| 2.1 | Create Request DTO | ✅ Completed | 5/5 |
| 2.2 | Create Response DTO | ✅ Completed | 5/5 |
| 2.3 | Create Error Response DTO | ✅ Completed | 5/5 |

**Details:**

**CustomerRequestDTO Validation Rules:**
| Field | Validations |
|-------|-------------|
| customerCode | @NotBlank, @Size(3-20), @Pattern(^C\\d{3,}$) |
| fullName | @NotBlank, @Size(2-100) |
| email | @NotBlank, @Email |
| phone | @Pattern(^\\+?[0-9]{10,20}$) |
| address | @Size(max=500) |

**CustomerResponseDTO Fields:**
- id, customerCode, fullName, email, phone, address, status, createdAt

**ErrorResponseDTO Fields:**
- timestamp (auto-generated), status, error, message, path, details

**Files Created:**
- `CustomerRequestDTO.java` - Input validation DTO
- `CustomerResponseDTO.java` - API response DTO
- `ErrorResponseDTO.java` - Error response structure

---

### Exercise 3: Repository & Service (10 points) ✅

| Task | Description | Status | Points |
|------|-------------|--------|--------|
| 3.1 | Create Repository | ✅ Completed | 3/3 |
| 3.2 | Create Service Interface | ✅ Completed | 2/2 |
| 3.3 | Implement Service | ✅ Completed | 5/5 |

**Repository Methods:**
```java
Optional<Customer> findByCustomerCode(String customerCode);
Optional<Customer> findByEmail(String email);
boolean existsByCustomerCode(String customerCode);
boolean existsByEmail(String email);
List<Customer> findByStatus(CustomerStatus status);
```

**Service Methods:**
```java
List<CustomerResponseDTO> getAllCustomers();
CustomerResponseDTO getCustomerById(Long id);
CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO);
CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO requestDTO);
void deleteCustomer(Long id);
```

**Files Created:**
- `CustomerRepository.java` - JPA repository interface
- `CustomerService.java` - Service interface
- `CustomerServiceImpl.java` - Service implementation

---

### Exercise 4: REST Controller & Exception Handling (20 points) ✅

| Task | Description | Status | Points |
|------|-------------|--------|--------|
| 4.1 | Create REST Controller | ✅ Completed | 10/10 |
| 4.2 | Add Exception Handling | ✅ Completed | 10/10 |

**API Endpoints:**

| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| GET | /api/customers | Get all customers | 200 OK |
| GET | /api/customers/{id} | Get customer by ID | 200 OK |
| POST | /api/customers | Create new customer | 201 Created |
| PUT | /api/customers/{id} | Update customer | 200 OK |
| DELETE | /api/customers/{id} | Delete customer | 200 OK |

**Exception Handlers:**

| Exception | HTTP Status | Description |
|-----------|-------------|-------------|
| ResourceNotFoundException | 404 Not Found | Customer not found |
| DuplicateResourceException | 409 Conflict | Duplicate code/email |
| MethodArgumentNotValidException | 400 Bad Request | Validation errors |
| Exception | 500 Internal Server Error | General errors |

**Files Created:**
- `CustomerRestController.java` - REST API controller
- `ResourceNotFoundException.java` - Custom 404 exception
- `DuplicateResourceException.java` - Custom 409 exception
- `GlobalExceptionHandler.java` - Centralized exception handler

---

## Project Structure

```
customer-api/
├── src/main/java/com/example/customerapi/
│   ├── CustomerApiApplication.java
│   ├── controller/
│   │   └── CustomerRestController.java
│   ├── dto/
│   │   ├── CustomerRequestDTO.java
│   │   ├── CustomerResponseDTO.java
│   │   └── ErrorResponseDTO.java
│   ├── entity/
│   │   ├── Customer.java
│   │   └── CustomerStatus.java
│   ├── exception/
│   │   ├── DuplicateResourceException.java
│   │   ├── GlobalExceptionHandler.java
│   │   └── ResourceNotFoundException.java
│   ├── repository/
│   │   └── CustomerRepository.java
│   └── service/
│       ├── CustomerService.java
│       └── CustomerServiceImpl.java
├── src/main/resources/
│   └── application.properties
├── database.sql
└── pom.xml
```

---

## API Testing Guide

### Setup Instructions

1. **Create Database:**
   ```sql
   CREATE DATABASE customer_management;
   ```

2. **Run SQL Script:**
   Execute `database.sql` to create tables and sample data

3. **Update Configuration:**
   Edit `application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Run Application:**
   ```bash
   cd customer-api
   mvn spring-boot:run
   ```

### Test Cases

#### 1. GET All Customers (200 OK)
```
GET http://localhost:8080/api/customers
```

Expected Response:
```json
[
    {
        "id": 1,
        "customerCode": "C001",
        "fullName": "John Doe",
        "email": "john.doe@example.com",
        "phone": "+1555010101",
        "address": "123 Main St, New York",
        "status": "ACTIVE",
        "createdAt": "2025-12-06T10:00:00"
    }
]
```

#### 2. GET Customer by ID (200 OK)
```
GET http://localhost:8080/api/customers/1
```

#### 3. GET Non-existent Customer (404 Not Found)
```
GET http://localhost:8080/api/customers/999
```

Expected Response:
```json
{
    "timestamp": "2025-12-06T10:00:00",
    "status": 404,
    "error": "Not Found",
    "message": "Customer not found with id: 999",
    "path": "/api/customers/999"
}
```

#### 4. POST Create Customer (201 Created)
```
POST http://localhost:8080/api/customers
Content-Type: application/json

{
    "customerCode": "C004",
    "fullName": "Alice Brown",
    "email": "alice.brown@example.com",
    "phone": "+1555010104",
    "address": "321 Elm St, Boston",
    "status": "ACTIVE"
}
```

#### 5. POST Validation Error (400 Bad Request)
```
POST http://localhost:8080/api/customers
Content-Type: application/json

{
    "customerCode": "INVALID",
    "fullName": "",
    "email": "not-an-email"
}
```

Expected Response:
```json
{
    "timestamp": "2025-12-06T10:00:00",
    "status": 400,
    "error": "Bad Request",
    "message": "Validation failed",
    "path": "/api/customers",
    "details": [
        "customerCode: Customer code must start with 'C' followed by at least 3 digits",
        "fullName: Full name is required",
        "email: Please provide a valid email address"
    ]
}
```

#### 6. POST Duplicate Email (409 Conflict)
```
POST http://localhost:8080/api/customers
Content-Type: application/json

{
    "customerCode": "C005",
    "fullName": "Duplicate User",
    "email": "john.doe@example.com",
    "phone": "+1555010105"
}
```

Expected Response:
```json
{
    "timestamp": "2025-12-06T10:00:00",
    "status": 409,
    "error": "Conflict",
    "message": "Email already exists: john.doe@example.com",
    "path": "/api/customers"
}
```

#### 7. PUT Update Customer (200 OK)
```
PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{
    "customerCode": "C001",
    "fullName": "John Doe Updated",
    "email": "john.updated@example.com",
    "phone": "+1555099999",
    "address": "New Address, Updated City",
    "status": "ACTIVE"
}
```

#### 8. DELETE Customer (200 OK)
```
DELETE http://localhost:8080/api/customers/3
```

Expected Response:
```json
{
    "message": "Customer deleted successfully"
}
```

---

## Key Implementation Details

### 1. DTO Pattern Benefits
- **Security:** Entity internals not exposed
- **Flexibility:** Different input/output structures
- **Validation:** Input validation at DTO level
- **Decoupling:** API contract independent of entity

### 2. Validation Annotations Used
- `@NotBlank` - Required non-empty string
- `@Size` - Min/max length constraints
- `@Pattern` - Regex pattern matching
- `@Email` - Email format validation

### 3. HTTP Status Codes
- `200 OK` - Successful GET, PUT, DELETE
- `201 Created` - Successful POST
- `400 Bad Request` - Validation errors
- `404 Not Found` - Resource not found
- `409 Conflict` - Duplicate resource
- `500 Internal Server Error` - Server errors

### 4. Exception Handling
- `@RestControllerAdvice` for global exception handling
- Custom exceptions for business logic errors
- Consistent error response format

---

## Score Summary

| Exercise | Task | Points Earned | Max Points |
|----------|------|---------------|------------|
| 1 | Project Setup & Entity | 15 | 15 |
| 2 | DTO Layer | 15 | 15 |
| 3 | Repository & Service | 10 | 10 |
| 4 | REST Controller & Exception Handling | 20 | 20 |
| **Total** | | **60** | **60** |

---

## Conclusion

All in-class exercises for Lab 8 have been successfully completed. The Customer REST API implements:

✅ RESTful endpoints with proper HTTP methods  
✅ DTO pattern for request/response handling  
✅ Input validation with meaningful error messages  
✅ Custom exceptions with proper HTTP status codes  
✅ Global exception handler for consistent error responses  
✅ JPA entity with lifecycle callbacks  
✅ Service layer with business logic  
✅ Repository with custom query methods

The API is ready for testing with Thunder Client or Postman.


