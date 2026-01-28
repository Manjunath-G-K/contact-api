# 📒 Contact Book REST API

A simple, honest Contact Book backend built with Spring Boot and Spring Data JPA.  
This project demonstrates a small, clean REST CRUD service for storing contacts — I wired together a JPA entity, repository, and controller so you can create, read, update, and delete contacts quickly.

---

## ✨ Highlights (what I did)
- Created a `Contact` JPA entity mapped to a table
- Implemented a `ContactRepository` using `JpaRepository`
- Built a REST controller exposing CRUD endpoints (GET, POST, PUT, DELETE)
- Wired Spring Boot application configuration and H2 in-memory DB for quick testing
- Tested endpoints with Postman / curl

---

## 🛠 Tech stack
- Java (11+)
- Spring Boot
- Spring Web (REST)
- Spring Data JPA (Hibernate)
- H2 (default, switchable to MySQL)
- Maven (or Gradle)

---

## 🗂 Project structure
```
com.mgk.contact_book
│
├── controller
│   └── ContactController.java
│
├── entity
│   └── Contact.java
│
├── repository
│   └── ContactRepository.java
│
└── ContactBookApplication.java
```

---

## 📦 Features
- Create a new contact
- Read all contacts or a contact by ID
- Update contact details
- Delete a contact by ID
- Uses H2 for easy local testing (configurable to MySQL)

---

## 🚀 Quick start

Requirements:
- Java 11+
- Maven or Gradle

Run locally:
- With Maven:
  ```bash
  mvn clean spring-boot:run
  ```
- With Gradle:
  ```bash
  ./gradlew bootRun
  ```

By default the app runs on `http://localhost:8080`.

H2 console (if enabled): `http://localhost:8080/h2-console`  
Default H2 JDBC URL (example): `jdbc:h2:mem:testdb`

---

## 🔌 Configuration (example)
application.properties (minimal)
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

To use MySQL, replace datasource properties and add MySQL driver dependency.

---

## 📡 API Endpoints

Base path: `/contacts`

- Get all contacts
  ```
  GET /contacts
  ```
  curl:
  ```bash
  curl -s http://localhost:8080/contacts
  ```

- Get contact by id
  ```
  GET /contacts/{id}
  ```
  curl:
  ```bash
  curl -s http://localhost:8080/contacts/1
  ```

- Create a contact
  ```
  POST /contacts
  Content-Type: application/json
  ```
  Body example:
  ```json
  {
    "name": "John Doe",
    "email": "john@gmail.com",
    "phone": "9876543210"
  }
  ```
  curl:
  ```bash
  curl -X POST http://localhost:8080/contacts \
    -H "Content-Type: application/json" \
    -d '{"name":"John Doe","email":"john@gmail.com","phone":"9876543210"}'
  ```

- Update a contact
  ```
  PUT /contacts/{id}
  ```
  Body: same shape as create.

- Delete a contact
  ```
  DELETE /contacts/{id}
  ```

---

## 🧩 Entity summary
Contact (fields):
- id (Long) — @Id, @GeneratedValue
- name (String)
- email (String)
- phone (String)

(Annotated with `@Entity`, simple JPA mapping.)

---

## ✅ Tests & verification
- Manual testing with Postman / curl is supported out-of-the-box.
- Add unit and integration tests (Spring Boot Test + H2) to automate verification.

---

## 🔭 Future improvements
- Add request validation (@Valid) — email/phone patterns
- Centralized exception handling (ControllerAdvice) with clear error responses
- Pagination, sorting, and search filters on GET
- DTOs and ModelMapper to separate API models from entities
- Authentication (JWT) for protected APIs
- Add a minimal frontend (React / Angular)


---

## 👤 Author
**Manjunath G K** — Backend / Java / Spring Boot Learner 🚀
