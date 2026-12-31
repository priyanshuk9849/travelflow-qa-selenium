# TravelFlow QA

**Java Selenium end-to-end automation framework**

An independent travel-booking practice application and Page Object Model test suite.

[![Selenium regression](https://github.com/priyanshuk9849/travelflow-qa-selenium/actions/workflows/selenium.yml/badge.svg)](https://github.com/priyanshuk9849/travelflow-qa-selenium/actions/workflows/selenium.yml)

**Technologies:** Java 17 · Selenium WebDriver · TestNG · Maven

## Test coverage

Navigation, travel search, field validation, filters and sorting, authentication fixture, synthetic booking and cancellation. Explicit waits, reusable configuration, Page Objects, failure screenshots and execution reporting.

**Recorded local browser execution:** 53 passed, 0 failed, 0 skipped.

[Execution summary](docs/verified-run/summary.md) · [HTML report](docs/verified-run/emailable-report.html) · [CSV results](docs/verified-run/test-results.csv) · [Scope](docs/test-scope.md)

## Run locally

Install JDK 17+, Maven and Chrome.

```bash
mvn clean test
mvn test -Dheadless=false
mvn test -Dbrowser=firefox
```

Reports: `target/surefire-reports/`. Failure evidence: `target/screenshots/`.

## Structure

- `core/`: browser factory, fixture server, configuration and failure listener.
- `pages/`: reusable Page Objects.
- `tests/`: functional and end-to-end cases.
- `src/test/resources/fixture/index.html`: independent local application.
- `docs/`: coverage and captured evidence.

[Detailed setup and environment notes](https://github.com/priyanshuk9849/travelflow-qa-selenium/blob/2890953b9f4bf72378d7e1c952fead927e0c117a/README.md) · [CI workflow](.github/workflows/selenium.yml)

The fixture is inspired by travel marketplaces but is not affiliated with MakeMyTrip. No production MakeMyTrip website, real account, payment or booking was automated.
