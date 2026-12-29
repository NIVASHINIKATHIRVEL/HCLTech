# Assignment 9: Logging and monitoring

A minimal Spring Boot demo that uses SLF4J/Logback, logs startup at `INFO`, validation failures at `WARN`, and service failures at `ERROR`. The request filter adds a validated `X-Correlation-ID` to the response and MDC so request logs can be traced. Invalid or missing IDs are replaced with a UUID.

The demo endpoint is `GET /demo?name=Sam`. Leave out `name` to see a validation failure; use `name=fail` to simulate a downstream service failure. Submitted values are not written to logs.

## Run and test

```shell
mvn spring-boot:run
mvn test
```

## Sanitized sample log extract

```text
2026-12-29T10:00:00.000+05:30 INFO  [none] c.e.a.LoggingMonitoringApplication - Application started
2026-12-29T10:00:01.100+05:30 INFO  [req-7f2a] c.e.assignment9.CorrelationIdFilter - Request received method=GET
2026-12-29T10:00:02.200+05:30 WARN  [req-8b10] c.example.assignment9.DemoController - Validation failed: required parameter missing
2026-12-29T10:00:03.300+05:30 ERROR [req-9c31] com.example.assignment9.DemoService - Service failure: downstream service unavailable
```

The sample uses fictional IDs and contains no credentials, tokens, email addresses, or submitted values. Do not log request bodies or authentication headers; keep diagnostic messages generic and use the correlation ID to find related events.

## Basic production monitoring checklist

- **Availability:** Check the health endpoint and synthetic requests; alert on sustained downtime.
- **Latency:** Track request duration (p50/p95/p99); alert when the service exceeds its agreed response-time objective.
- **Errors:** Track 4xx/5xx rates and service failures; alert on sustained 5xx increases and review correlated logs.
- **Resources:** Monitor CPU, memory, disk space, JVM threads, and connection pools; alert before capacity limits are reached.
- **Operations:** Verify alerts have an owner, a runbook, and a tested escalation path.
