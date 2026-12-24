# Day 33: Spring Testing

A tiny secured products API demonstrating:

- `@WebMvcTest` with MockMvc and JSON path assertions
- `@DataJpaTest` with a MySQL Testcontainer
- `@SpringBootTest` for a full application request
- `@WithMockUser` and an unauthenticated request check
- Constructor injection, guard clauses, and clear method names

Run all tests from this folder:

```shell
mvn test
```

Docker must be running for the MySQL Testcontainer test; that test is skipped
automatically when Docker is unavailable.