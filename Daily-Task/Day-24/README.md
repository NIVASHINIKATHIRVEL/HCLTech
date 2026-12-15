# Day 24: REST Design Principles

## Task: API Design Review

## 1. Introduction

REST (Representational State Transfer) is an architectural style used to design web APIs. REST APIs allow applications to communicate with each other using HTTP methods.

A School Library Management System can manage the following resources:

- Books
- Students
- Librarians
- Book borrowings
- Book returns
- Reservations

## 2. Resources and URLs

A resource represents an object or entity in the system.

| Resource | URL | Purpose |
|---|---|---|
| Books | `/api/books` | Manage books |
| Individual Book | `/api/books/{id}` | Access a particular book |
| Students | `/api/students` | Manage students |
| Individual Student | `/api/students/{id}` | Access a particular student |
| Librarians | `/api/librarians` | Manage librarians |
| Borrowings | `/api/borrowings` | Manage borrowed books |
| Individual Borrowing | `/api/borrowings/{id}` | View borrowing details |
| Reservations | `/api/reservations` | Manage book reservations |

## 3. HTTP Methods and Status Codes

| HTTP Method | Purpose | Success Status |
|---|---|---|
| GET | Retrieve data | 200 OK |
| POST | Create a new resource | 201 Created |
| PUT | Completely update a resource | 200 OK |
| PATCH | Partially update a resource | 200 OK |
| DELETE | Delete a resource | 204 No Content |

### Common HTTP Error Status Codes

| Status Code | Meaning |
|---|---|
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 500 | Internal Server Error |

## 4. School Library API Endpoint Design

| Operation | HTTP Method | Endpoint | Success Response |
|---|---|---|---|
| Get all books | GET | `/api/books` | 200 OK |
| Get one book | GET | `/api/books/5` | 200 OK |
| Add a book | POST | `/api/books` | 201 Created |
| Update a book | PUT | `/api/books/5` | 200 OK |
| Update book availability | PATCH | `/api/books/5` | 200 OK |
| Delete a book | DELETE | `/api/books/5` | 204 No Content |
| Get all students | GET | `/api/students` | 200 OK |
| Register a student | POST | `/api/students` | 201 Created |
| Get student details | GET | `/api/students/10` | 200 OK |
| Borrow a book | POST | `/api/borrowings` | 201 Created |
| View all borrowings | GET | `/api/borrowings` | 200 OK |
| View borrowing details | GET | `/api/borrowings/25` | 200 OK |
| Return a borrowed book | PATCH | `/api/borrowings/25` | 200 OK |
| Reserve a book | POST | `/api/reservations` | 201 Created |
| Cancel a reservation | DELETE | `/api/reservations/8` | 204 No Content |

## 5. Sample API Requests and Responses

### Example 1: Add a New Book

**Request:**

```http
POST /api/books
Content-Type: application/json
```

**Request Body:**

```json
{
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "9781234567890",
  "category": "Programming",
  "quantity": 10
}
```

**Expected Response: 201 Created**

```json
{
  "id": 5,
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "9781234567890",
  "category": "Programming",
  "quantity": 10,
  "availableCopies": 10
}
```

### Example 2: Get a Book by ID

**Request:**

```http
GET /api/books/5
```

**Expected Response: 200 OK**

```json
{
  "id": 5,
  "title": "Java Programming",
  "author": "James Gosling",
  "availableCopies": 10
}
```

### Example 3: Delete a Book

**Request:**

```http
DELETE /api/books/5
```

**Expected Response: 204 No Content**

No response body is required.

## 6. Critique of 10 Badly Designed Endpoints

The following endpoints have poor REST API design. Their problems and corrected versions are shown below.

| No. | Bad Endpoint | Problem | Correct Endpoint |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | GET should not delete data. | `DELETE /api/books/5` |
| 2 | `GET /getAllBooks` | Uses an unnecessary action in the URL. | `GET /api/books` |
| 3 | `POST /api/createStudent` | Uses an action instead of a resource. | `POST /api/students` |
| 4 | `GET /api/book?id=5` | Uses a query parameter to identify a single resource. | `GET /api/books/5` |
| 5 | `POST /api/updateBook/5` | Uses POST for updating an existing resource. | `PUT /api/books/5` |
| 6 | `GET /api/returnBook?id=10` | Uses GET for an operation that changes data. | `PATCH /api/borrowings/10` |
| 7 | `DELETE /api/books` | Does not identify which book should be deleted. | `DELETE /api/books/5` |
| 8 | `POST /api/books/5/getDetails` | Uses POST and an action-oriented URL for retrieving data. | `GET /api/books/5` |
| 9 | `GET /api/students/10/delete` | Uses GET and an action in the URL to delete a student. | `DELETE /api/students/10` |
| 10 | `POST /api/book/5/reserveBook` | Uses an action-oriented URL and singular resource name. | `POST /api/reservations` |

### Explanation of Corrections

1. **GET /deleteBook?id=5:** DELETE is the correct HTTP method because the operation removes a resource.
2. **GET /getAllBooks:** Use the plural resource name `/books` to retrieve the collection.
3. **POST /api/createStudent:** POST already represents resource creation, so `create` is unnecessary.
4. **GET /api/book?id=5:** Use a path parameter to identify an individual book.
5. **POST /api/updateBook/5:** PUT is suitable for completely updating a resource.
6. **GET /api/returnBook?id=10:** PATCH can update the borrowing record to indicate that the book has been returned.
7. **DELETE /api/books:** Specify the ID of the book to be deleted.
8. **POST /api/books/5/getDetails:** GET is the appropriate method for retrieving book details.
9. **GET /api/students/10/delete:** DELETE should be used to remove the student resource.
10. **POST /api/book/5/reserveBook:** POST `/api/reservations` creates a new reservation resource. The request body can identify the book and student.

## 7. REST API Design Principles

The following principles should be followed while designing REST APIs:

1. **Use nouns instead of verbs:** Use `/api/books` instead of `/api/getBooks`.
2. **Use plural resource names:** Use `/api/students` instead of `/api/student`.
3. **Choose the correct HTTP method:** GET for reading, POST for creating, PUT/PATCH for updating, and DELETE for deleting.
4. **Use meaningful status codes:** Return appropriate HTTP status codes for successful and failed requests.
5. **Use JSON format:** JSON is commonly used to exchange data between clients and servers.
6. **Use resource IDs:** Use `/api/books/5` to access a specific book.
7. **Maintain statelessness:** Each request should contain the information needed to process it. The server should not depend on previous request state.
8. **Use proper error handling:** Return meaningful error messages and appropriate status codes.

## 8. Conclusion

REST API design helps developers create simple, consistent, and maintainable web services. By following REST principles, a School Library Management System can efficiently manage books, students, borrowings, returns, and reservations.