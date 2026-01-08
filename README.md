# Project 2 — REST API (Spring Boot)

A simple **backend-only** REST service built with Spring Boot.  
The goal of this project is to practice: **REST endpoints, layered architecture, mapping DTO ↔ entity, database usage (H2), Swagger/OpenAPI and exception handling**.

---

##  Tech Stack

- **Java** 17+
- **Spring Boot** (Spring Web, Spring Data JPA, DevTools)
- **H2 Database** (in-memory)
- **Swagger / OpenAPI** (springdoc)
- Tools for testing: **Browser / Swagger UI / Postman**

---

##  Package Structure

The code is split into layers:

- `product.api`  
  REST controller + request/response DTO:
    - `ProductController`
    - `ProductRequest`
    - `ProductResponse`

- `product.domain`  
  Main domain model:
    - `Product` (entity/model)

- `product.service`  
  Business logic:
    - `ProductService`

- `product.repository`  
  Data layer (DB access / repository implementation)

- `product.support`  
  Helper layer:
    - `ProductMapper`
    - exceptions (e.g. `ProductNotFoundException`)
    - global handler (`@ControllerAdvice`)
    - error DTO (`ErrorMessageResponse`)

---

## 🌐 REST Endpoints


### ➕ Create product
Adds a new product to the database.
> Screenshot: *![Post.jpg](Screenshots/Post.jpg)*

---
### 2. Find All Products (GET)

Returns a list of all products stored in the database.


> Screenshot: *![GetAll.jpg](Screenshots/GetAll.jpg)*
---

### 3. Find Product by ID (GET)

Retrieves a product by its unique identifier.

> Screenshot: *![GetByID.jpg](Screenshots/GetByID.jpg)*
---
### 4. Update Product (PUT)
Update Product by id in database.



> Screenshot: *![Put.jpg](Screenshots/Put.jpg)*

### 5. Delete Product (DELETE)
Delete Product from database.


> Screenshot: *![Delete.jpg](Screenshots/Delete.jpg)*

## 🗄 Database Management (H2 Console)

The project uses an **H2 In-Memory Database** for data storage and testing.

* **H2 Console URL**

  ```
  http://localhost:8080/console
  ```

* **JDBC URL**

  ```
  jdbc:h2:mem:testdb
  ```



> Screenshot of Console: *![DBLogin.jpg](Screenshots/DBLogin.jpg)*
> Screenshot of Database working: *![database.jpg](Screenshots/DBlogged.jpg)*

---
## How to Run the Application

1. Clone the repository.
2. Open the project in **IntelliJ IDEA**.
3. Run the application using:

   ```
   Project2Application
   ```
4. The application will be available at:

   ```
   http://localhost:8080
   ```

---

## API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```
> Screenshot of Swagger: *![Documentation.jpg](Screenshots/Documentation.jpg)*
---
## ✅ Summary

This project demonstrates:

* REST API design principles
* CRUD operations
* DTO usage (Request / Response)
* Spring Data JPA integration
* In-memory database usage
* Centralized exception handling
* API documentation with Swagger