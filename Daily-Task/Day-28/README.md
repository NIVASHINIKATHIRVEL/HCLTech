# Day 27 - Books API with MySQL

Simple Spring Boot 4.2 / Java 25 Books API using MySQL, Spring Data JPA, and
Flyway. Author and Book entities use a bidirectional one-to-many/many-to-one
relationship. API endpoints return DTOs, not entities.

## Run

1. Create a local MySQL database named `books_api`.
2. Set credentials in your terminal (do not put passwords in the project):

```powershell
$env:DB_USERNAME = "your-mysql-user"
$env:DB_PASSWORD = "your-mysql-password"
$env:DB_URL = "jdbc:mysql://localhost:3306/books_api"
```

3. Run:

```powershell
mvn test
mvn spring-boot:run
```

Flyway applies `src/main/resources/db/migration/V1__create_books_schema.sql`.
Hibernate uses `ddl-auto=validate`; it checks the migrated tables and does not
recreate or drop them.

## API examples

Create an author:

```http
POST http://localhost:8080/api/authors
Content-Type: application/json

{"name":"J. R. R. Tolkien"}
```

Create a book using the returned author ID:

```http
POST http://localhost:8080/api/books
Content-Type: application/json

{
  "title": "The Hobbit",
  "isbn": "9780306406157",
  "authorId": 1,
  "totalCopies": 3
}
```

List, sorted and paginated:

```http
GET http://localhost:8080/api/books?page=0&size=10&sortBy=title&direction=asc
GET http://localhost:8080/api/books/by-author?name=tolkien&page=0&size=10
GET http://localhost:8080/api/books/search?term=hobbit&page=0&size=10
```

Read, update, and delete:

```http
GET    http://localhost:8080/api/books/1
PUT    http://localhost:8080/api/books/1
DELETE http://localhost:8080/api/books/1
```

For PUT, send the `version` value from the latest GET response:

```json
{
  "title": "The Hobbit",
  "isbn": "9780306406157",
  "authorId": 1,
  "totalCopies": 3,
  "version": 0
}
```

To demonstrate optimistic locking, GET the book in two clients and note the
same version. PUT from the first client. Then PUT from the second with the old
version; it receives HTTP 409. Hibernate's `@Version` also protects the final
database update if both requests race after the version check.

Borrow a copy:

```http
POST http://localhost:8080/api/books/1/borrow
Content-Type: application/json

{"borrowerName":"Asha Kumar"}
```

## Query and concurrency notes

- `BookRepository.findByAuthor_NameContainingIgnoreCase` is the derived query.
  The underscore traverses the `Book.author.name` relationship.
- `BookRepository.search` is the explicit JPQL `@Query`.
- Paginated book reads fetch the author in the same SQL query (`JOIN FETCH`
  or `@EntityGraph`) to avoid one author query per book.
- `BorrowService.borrow` is `@Transactional`: decrementing available copies
  and inserting the borrow record commit together. An insert or optimistic
  locking failure rolls the transaction back.
- `Book.version` uses `@Version`. To demonstrate a conflict, load the same
  book in two transactions, update both, commit the first, then commit the
  stale second update. The second update receives HTTP 409.

## CRUD review checklist

Reviewed and addressed these common generated-code problems:

1. Binding entities directly from request bodies → uses validated DTOs.
2. Returning entities from REST endpoints → maps to response DTOs.
3. Missing `@Valid` and field constraints → request records have Jakarta constraints.
4. Loading authors once per book → paginated fetch join / entity graph.
5. Unrestricted client sort fields → only `id`, `title`, and `isbn` are allowed.
6. Non-atomic borrow updates → book count and borrow row use one transaction.
7. Lost concurrent updates → the book has an optimistic `@Version` column.
8. Hibernate creating tables implicitly → Flyway owns the schema; Hibernate validates it.

The full `mvn test` suite needs the MySQL database and environment variables
configured. The isolated service tests can run without MySQL:

```powershell
mvn -Dtest=BookServiceTest,BorrowServiceTest test
```

The integration tests verify Flyway, the derived and JPQL queries, CRUD and
pagination endpoints, optimistic-lock conflicts, and transaction rollback.
