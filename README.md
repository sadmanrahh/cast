# CastApplication – Most Active Cookie (CLI)

## Overview

CastApplication is a Spring Boot command-line application that processes a cookie log CSV file and prints the most active cookie(s) for a specified UTC date.

A *most active cookie* is defined as the cookie that appears most frequently in the log file on the given date.  
If multiple cookies tie for the highest count, all are printed, one per line.

This project was implemented as an assessment exercise with a focus on:

- correctness
- clean design
- testability
- maintainability
- production-ready structure

---

## Problem Statement

Given a cookie log file in the following format:

```text
cookie,timestamp
AtY0laUfhglK3lC7,2018-12-09T14:19:00+00:00
SAZuXPGUrfbcn5UA,2018-12-09T10:13:00+00:00
...
```

Write a command-line program that:

- accepts a CSV file path (`-f`)
- accepts a date in UTC (`-d`, format `yyyy-MM-dd`)
- prints the most active cookie(s) for that date

### Example

Command:
```bash
java -jar cast.jar -f cookie_log.csv -d 2018-12-09
```

Output:
```text
AtY0laUfhglK3lC7
```

---

## Project Structure

```text
cast/
├── pom.xml
├── mvnw
├── src/main/java/com/quant/cast
│   ├── CastApplication.java
│   ├── cli/CookieCommandLineRunner.java
│   ├── model/CookieLogEntry.java
│   ├── service/CookieService.java
│   └── util/CsvParser.java
├── src/main/resources
│   └── cookie_log.csv
└── src/test/java/com/quant/cast
    └── service/CookieServiceTest.java
```

---

## How It Works

1. Command-line arguments are parsed:
   - `-f` → path to CSV file
   - `-d` → date to query (UTC)

2. The CSV file is read into memory:
   - header row is skipped
   - each line is parsed into a `(cookie, timestamp)` record

3. Entries are filtered by date:
   - timestamp is converted to `LocalDate`
   - only entries matching the provided date are considered

4. Cookie frequencies are counted:
   - uses a `Map<String, Integer>`

5. Maximum frequency is determined:
   - all cookies with that frequency are returned
   - output is sorted for deterministic results

6. Results are printed to stdout:
   - one cookie per line

---

## Requirements

- Java 17+
- Maven 3.4+
- macOS / Linux / Windows

The project uses:

- Spring Boot (CLI only, no web)
- JUnit 5 for testing
- no heavy data-processing libraries

---

## How to Build

From the project root:

```bash
./mvnw clean package
```

This will:

- compile the code
- run all tests
- produce a runnable JAR under `target/`

---

## How to Run

Using the packaged JAR (recommended):

```bash
java -jar target/cast-0.0.1-SNAPSHOT.jar \
  -f src/main/resources/cookie_log.csv \
  -d 2018-12-09
```

Expected output:

```text
AtY0laUfhglK3lC7
```

---

## Example (Provided Sample File)

Given the following file:

```text
cookie,timestamp
AtY0laUfhglK3lC7,2018-12-09T14:19:00+00:00
SAZuXPGUrfbcn5UA,2018-12-09T10:13:00+00:00
5UAVanZf6UtGyKVS,2018-12-09T07:25:00+00:00
AtY0laUfhglK3lC7,2018-12-09T06:19:00+00:00
SAZuXPGUrfbcn5UA,2018-12-08T22:03:00+00:00
4sMM2LxV07bPJzwf,2018-12-08T21:30:00+00:00
fbcn5UAVanZf6UtG,2018-12-08T09:30:00+00:00
4sMM2LxV07bPJzwf,2018-12-07T23:30:00+00:00
```

Running:

```bash
java -jar target/cast-0.0.1-SNAPSHOT.jar \
  -f src/main/resources/cookie_log.csv \
  -d 2018-12-09
```

Produces:

```text
AtY0laUfhglK3lC7
```

---

## Testing

Run all tests with:

```bash
./mvnw test
```

### Test Coverage

Unit tests validate:

- single most active cookie
- multiple cookies with equal frequency
- no cookies for a given date

Tests use real temporary files (no mocks).

---

## Design Decisions

- command-line only (no web layer)
- explicit argument parsing to support `-f file -d date` syntax
- business logic isolated in a service layer
- deterministic output (sorted results)
- easy to extend (date ranges, streaming, REST API)

---

## Possible Extensions

- support date ranges
- stream very large files
- add REST API wrapper
- add Docker support
- add metrics/logging

---

## Summary

CastApplication is a clean, production-ready CLI tool that correctly solves the **Most Active Cookie** problem while demonstrating solid software engineering practices, clear structure, and test coverage.
