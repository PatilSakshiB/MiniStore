# 📦 MiniStore – Simple RESTful API using Spring Boot

## 📌 Project Overview
MiniStore is a simple Java Spring Boot backend application that provides a RESTful API for managing products, similar to a basic e-commerce system (e.g., Flipkart).

The project is designed to demonstrate:
- RESTful API development
- In-memory data storage
- Input validation
- Layered architecture (Controller, Service, ServiceImpl)
- Global exception handling

This project is suitable for **assignments, learning Spring Boot basics, and interview preparation**.

---

## ⚙️ Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Web
- Jakarta Bean Validation
- Maven
- Postman (for API testing)

---

## 🏗 Application Structure

```css
MiniStore
│
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── project
│       │           └── MiniStore
│       │               │
│       │               ├── Controller
│       │               │   └── ProductController.java
│       │               │
│       │               ├── Model
│       │               │   └── Product.java
│       │               │
│       │               ├── Service
│       │               │   ├── ProductService.java
│       │               │   └── impl
│       │               │       └── ProductServiceImpl.java
│       │               │
│       │               ├── Exception
│       │               │   └── GlobalExceptionHandler.java
│       │               │
│       │               └── MiniStoreApplication.java
│       │
│       └── resources
│           └── application.properties
│
├── pom.xml
└── README.md
```



---

## ▶️ How to Run the Application

### Prerequisites
- Java 17 or higher
- Maven installed
- IDE (Eclipse / IntelliJ / VS Code)
- Postman for testing APIs

---

### Steps to Run
1. Clone or download the project
2. Open the project in your IDE
3. Run the main class: MiniStoreApplication.java
5. Application will start on: http://localhost:8080
---

## 📌 API Endpoints

### 1️⃣ Add New Product

- **Endpoint**

  POST :  /products/addProduct

- **Headers**

  Content-Type: application/json

- **Request Body**
```json
{
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 65000
}
```
 ### ✅   Success Response (201 CREATED)
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 65000
}
```
---
### 2️⃣ Get Product by ID

- **Endpoint**

  GET : /products/{id}

  Example ->

  GET : /products/1

 ### ✅ Success Response (200 OK)
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 65000
}
```

 ### ❌ If Product Not Found
```
Status: 404 Not Found
{
  "message": "Product not found with id: 1"
}
```
---
## ✅ Input Validation

Input validation is implemented using Jakarta Bean Validation annotations and @Valid.

Validation Rules:
- name        → must not be blank
- description → must not be blank
- price       → must be greater than zero


### ❌ Invalid Request Example
```json
{
  "name": "",
  "description": "",
  "price": -100
}
```
### ❌ Validation Error Response (400 BAD REQUEST)
```
{
  "name": "Product name is required",
  "description": "Product description is required",
  "price": "Price must be greater than zero"
}
```
---
## ⚠️ Global Exception Handling

A global exception handler is implemented using @RestControllerAdvice.

Responsibilities:
- Handles validation errors (MethodArgumentNotValidException)
- Returns clear, field-wise error messages
- Improves API readability and client-side handling
---
## 🧠 Important Implementation Details

🔹 In-Memory Data Storage
  - Products are stored in an ArrayList<Product>
  - No database is used
  - Data is lost when the application restarts

🔹 Service & ServiceImpl Layer
  - ProductService → interface
  - ProductServiceImpl → business logic implementation
  - Promotes loose coupling and clean architecture
  - Makes it easy to switch to database-based storage later

🔹 ID Generation
  - Product IDs are auto-generated
  - Implemented using a simple counter in ServiceImpl

---
    
## 🧪 API Testing

APIs are tested using Postman.

Important Notes:
- Always use raw → JSON in request body
- Always set header:
  Content-Type: application/json

---

## ✅ Conclusion

The MiniStore project demonstrates:
- RESTful API development using Spring Boot
- Input validation and exception handling
- Clean layered architecture
- In-memory data management

