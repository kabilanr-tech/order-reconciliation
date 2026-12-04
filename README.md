# Order Data Reconciliation Checks

A small data-testing project in Java + SQL + JUnit 5.
It uses SQL queries to find bad records in an order database,
and JUnit tests to prove each query catches the problem.

> This is a personal practice project. All data is synthetic (made up).

## What it checks

| Check             | Business rule                               |
|-------------------|---------------------------------------------|
| Orphan customer   | Every order must have an existing customer  |
| Duplicate payment | One payment ref must be used by one order   |
| Incorrect total   | Order total must match the sum of its items |
| Invalid status    | Status must be PAID, PENDING or CANCELLED   |

Full rules: [docs/business-rules.md](docs/business-rules.md)

## Tech stack

- Java 21
- SQLite (in-memory database, nothing to install)
- JUnit 5
- Maven

## Project structure

```
src/test/java/com/
├── TestDatabase.java          creates tables and loads test data (bad or clean)
├── ReconciliationChecks.java  the 4 SQL checks
├── ReconciliationTest.java    6 tests: 4 bug checks, 1 good-order check, 1 clean-data check
├── DataSetupTest.java         checks the test data loaded correctly
└── ConnectionTest.java        checks the SQLite connection works
```

## Test cases

| ID   | Test              | Data       | Expected result             |
|------|-------------------|------------|-----------------------------|
| TC01 | Orphan customer   | Bad data   | Order 102                   |
| TC02 | Duplicate payment | Bad data   | pay-dup                     |
| TC03 | Incorrect total   | Bad data   | Order 105                   |
| TC04 | Invalid status    | Bad data   | Order 106                   |
| TC05 | Known good order  | Bad data   | Order 101 is not flagged    |
| TC06 | Clean data        | Clean data | All 4 checks return nothing |

## How to run

In Eclipse: Right-click `src/test/java` → Run As → JUnit Test

With Maven (command line):

```
mvn test
```

No database server is needed. Each test creates a fresh in-memory database.

## Result

All 8 tests pass.

![Test results](docs/test-results.png)

## What I learned

- Writing business rules before writing SQL
- Using LEFT JOIN, GROUP BY / HAVING and subqueries to find bad data
- Using JUnit assertions and @BeforeEach / @AfterEach for isolated tests
- Proving a check has no false positives by running it on clean data

                                Built by Kabilan R.
