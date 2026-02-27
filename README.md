# Ostad Java SpringBoot 3 - Module 13 Assignment
Book Library Management System (REST API)

A small Spring Boot application that demonstrates building a RESTful API to manage a library's book collection using Spring Data JPA and an in-memory H2 database.

---

## 📋 Project Overview
This project is part of the **Ostad Java & SpringBoot 3 Backend Web Development** course (Module 13). The goal is to implement a Book Library Management System that supports CRUD operations and custom query endpoints.

The app uses Spring Data JPA with H2 to keep the focus on REST controllers, service-layer design, and data access using repositories.

---

## 🎯 Assignment Goal
Build a RESTful API for managing books with the following operations:

- POST   `/api/books`                         — Add a new book
- GET    `/api/books`                         — Get all books
- GET    `/api/books/{id}`                    — Get a specific book by ID
- PUT    `/api/books/{id}`                    — Update a book by ID
- DELETE `/api/books/{id}`                    — Delete a book by ID
- GET    `/api/books/author/{authorName}`     — Find all books by a specific author
- GET    `/api/books/genre/{genre}`           — Find all books by a specific genre
- GET    `/api/books/publication/{publication}` — Find all books by publication
- GET    `/api/books/publication/{publication}/summary` — Summary for a publication
- GET    `/api/books/genre/{genre}/total`     — Total books under a genre

---

## 🛠 Technology Stack
- Java 21
- Spring Boot (Gradle)
- spring-boot-starter-webmvc
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- H2 Database

---

## 📁 Project Structure (key files)
```
Ostad_Java_SpringBoot_3_Module_13_Assignment/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/library/module_13_assignment/
│   │   │       ├── LibraryApplication.java            (Main entry point)
│   │   │       ├── controller/
│   │   │       │   └── BookController.java
│   │   │       ├── service/
│   │   │       │   └── BookService.java
│   │   │       ├── repository/
│   │   │       │   └── BookRepository.java
│   │   │       ├── entity/
│   │   │       │   ├── Book.java
│   │   │       │   └── Genre.java
│   │   │       └── exception/
│   │   │           ├── ApiError.java
│   │   │           ├── BookNotFoundException.java
│   │   │           └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
├── postman/
│   └── Book Library Management System.postman_collection.json
├── build.gradle
├── gradlew / gradlew.bat
└── README.md
```

---

## 🚀 Getting Started
### Prerequisites
- JDK 21 or higher
- Optional: Git (to clone), but you can also copy the project folder

### Build
Open a terminal in the project root (Windows example shown):
```bat
D:\Work\Java\Ostad_Java_SpringBoot_3_Module_13_Assignment\gradlew.bat build
```

### Run
Run with the Gradle Spring Boot plugin (Windows):
```bat
D:\Work\Java\Ostad_Java_SpringBoot_3_Module_13_Assignment\gradlew.bat bootRun
```

Or run the built JAR:
```bat
java -jar build\libs\Ostad_Java_SpringBoot_3_Module_13_Assignment-0.0.1-SNAPSHOT.jar
```

By default the app starts on: http://localhost:8080

---

## 🔌 API Endpoints
Base URL: `http://localhost:8080`

1) Add a new book
- POST `/api/books`
- Content-Type: `application/json`
- Body (example):
```json
{
  "title": "Dune",
  "author": "Frank Herbert",
  "publication": "Chilton Books",
  "publicationYear": 1965,
  "availableCopies": 5,
  "genre": "SCIENCE_FICTION"
}
```

2) Get all books
- GET `/api/books`

3) Get book by id
- GET `/api/books/{id}`

4) Update book by id
- PUT `/api/books/{id}`
- Same JSON body as POST

5) Delete book by id
- DELETE `/api/books/{id}`
- Success response: HTTP 204 No Content

6) Find by author
- GET `/api/books/author/{authorName}`

7) Find by genre
- GET `/api/books/genre/{genre}`
- Use enum values: `FICTION`, `SCIENCE_FICTION`, `NON_FICTION`, `FANTASY`

8) Find by publication
- GET `/api/books/publication/{publication}`
- If the publication contains spaces, URL-encode them (e.g., `Prentice%20Hall`).

9) Publication summary
- GET `/api/books/publication/{publication}/summary`
- Returns total number of books and total available copies for that publication

10) Total by genre
- GET `/api/books/genre/{genre}/total`

---

## 📦 Data Model
Book JSON shape (class: `Book`):
```json
{
  "id": 1,                 // Long (auto-generated)
  "title": "...",
  "author": "...",
  "publication": "...",
  "publicationYear": 2020, // Integer
  "availableCopies": 5,    // Integer
  "genre": "FICTION"       // Enum
}
```

---

## ✅ Validation and Errors
- Missing or invalid fields return HTTP `400` with a small error payload.
- Requesting a non-existent book returns HTTP `404`.

---

## 📮 Postman collection (import and seed)
A Postman collection has been added to `postman/`:
- `postman/Book Library Management System.postman_collection.json` — contains requests for all endpoints and 10 sample POST requests to populate the database.

To use the collection:
1. Open Postman → Import → select the collection JSON file.
2. Open the collection and run the 10 "Create Book" requests to seed the database.
3. Run `GET /api/books` to verify that the data is present.

---

## Seeding with curl
If you prefer to seed the data with curl, execute each POST (example below for one book). Repeat for each sample in the collection.
```bat
curl -X POST "http://localhost:8080/api/books" -H "Content-Type: application/json" -d "{\"title\":\"Effective Java\",\"author\":\"Joshua Bloch\",\"publication\":\"Prentice Hall\",\"publicationYear\":2018,\"availableCopies\":5,\"genre\":\"NON_FICTION\"}"
```
