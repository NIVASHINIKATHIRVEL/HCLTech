# Assignment 8: Backend testing and code quality

A small Student Grade API demonstrates JUnit 5, Mockito, MockMvc, JaCoCo, and
Checkstyle.

## Run tests and quality checks

```shell
mvn verify
```

Test reports are written to `target/surefire-reports/`. JaCoCo's coverage
report is `target/site/jacoco/index.html`.

The parameterized grade tests cover marks `0`, `49`, `50`, `74`, `75`, and
`100`, plus invalid marks. Mockito tests check the service's repository calls
and missing-student behavior. MockMvc tests exercise the real endpoint and its
success and error responses.

See [QUALITY-SUMMARY.md](./QUALITY-SUMMARY.md) for measured coverage and the
quality findings summary.

Coverage reports which application code ran during these tests; it does not
prove that behavior is correct, requirements are complete, or untested
inputs are safe. Checkstyle is the code-quality scan. Its violations are
reported as errors; the current build has no findings.

## Endpoint

`GET /students/{id}/grade?marks={0..100}` returns the student's grade.
