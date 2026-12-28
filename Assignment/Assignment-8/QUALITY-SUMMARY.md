# Quality summary

- **Tests:** 13 passed; 0 failures, errors, or skips.
- **Checkstyle:** 0 violations. Finding severity: none.
- **JaCoCo:** 96.8% instruction coverage, 94.6% line coverage, and 100% branch
  coverage (10 of 10 branches).
- **Behavior checked:** grade boundaries, invalid marks, repository-backed
  service behavior, missing students, and HTTP success/error responses.

Coverage shows which instrumented code ran for these tests; it does not prove
the behavior is correct, that requirements are complete, or that untested
inputs are safe. The test run also emitted informational Java 25 warnings
from the test/runtime libraries; they did not fail the build.

Run `mvn verify` to regenerate outputs:

- Surefire test reports: `target/surefire-reports/`
- JaCoCo HTML coverage report: `target/site/jacoco/index.html`
