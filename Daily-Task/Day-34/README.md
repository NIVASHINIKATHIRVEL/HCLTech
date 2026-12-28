# Day 34: Style and coverage

A small in-memory Books API with a consistent Java style and branch-coverage gate.

- Checkstyle checks imports, braces, whitespace, tabs, line length, and final newlines.
- Spotless formats Java with Google Java Format.
- JaCoCo reports branch coverage and fails `mvn verify` below 70%.

Run the build and tests:

```shell
mvn verify
```

Apply the formatter:

```shell
mvn spotless:apply
```

After verification, open `target/site/jacoco/index.html` for the coverage report.
