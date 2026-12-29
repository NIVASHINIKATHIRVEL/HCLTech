# Day 37: Books API observability

A small in-memory Books API with JSON logs, request correlation IDs, email masking, and Actuator health and metrics.

## Run

```shell
mvn spring-boot:run
```

Books are available at `/books`. Actuator endpoints are available at `/actuator/health` and `/actuator/metrics`.
JSON logs are written to the console and to the rolling `logs/books-api.json` file.

## Test

```shell
mvn test
```

Requests can provide an `X-Correlation-ID` header containing up to 64 letters, digits, dots, underscores, or hyphens. Otherwise, the API creates a UUID and returns it in the response header.
