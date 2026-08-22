# Live Coding Scaffolding (Java 21 + JUnit 6)

A minimal **Java 21** + **Maven** project to practice live coding with a fast feedback loop:
- Implement solutions in `Solution`
- Validate behavior with **JUnit 6** tests (`junit-jupiter`)
- Optionally run a small `Main` class to print output

## Tech Stack
- Java **21**
- Maven
- **JUnit 6** (BOM `org.junit:junit-bom:6.0.2`)
- Maven Surefire Plugin `3.5.4` (runs unit tests)

## Project Structure
```text
src/
├─ main/
│  ├─ java/
│  │  └─ com/
│  │     └─ rodrigobarbosa/
│  │        ├─ Main.java
│  │        └─ solution/
│  │           └─ Solution.java
│  └─ resources/
└─ test/
   ├─ java/
   │  └─ com/
   │     └─ rodrigobarbosa/
   │        ├─ MainTest.java
   │        └─ solution/
   │           └─ SolutionTest.java
   └─ resources/
```

## Requirements
- JDK 21
- Maven 3.9+ (recommended)
- IntelliJ IDEA (optional, recommended for interviews)

## Start a New Coding Session

This repository can be used as a template for practice sessions or real live coding interviews.

1. Click **Use this template → Create a new repository**
2. Give the repository a name, such as `live-coding-acme-inc` or `practice-maps-and-lists`
3. Clone it and open it in IntelliJ IDEA:

```bash
git clone <new-repository-url>
cd <new-repository>
```

Run the tests to make sure everything is ready:

```bash
mvn test
```

Then start coding in `Solution` and add tests in `SolutionTest`.

## How to Run

### Run unit tests
```bash
mvn test
```

Test reports are generated under:

```text
target/surefire-reports
```

### Run the main class (IntelliJ)

The simplest way is to run `com.rodrigobarbosa.Main` directly from IntelliJ:

* Right-click `Main.java` → **Run**

## Recommended Workflow (during live coding)

1. Clarify requirements and edge cases before coding
2. Start with a small test in `SolutionTest`
3. Implement the minimum in `Solution` to make the test pass
4. Add tests for corner cases and refactor for readability

## Notes

* This repository is intentionally minimal to reduce setup friction in interviews.
* JUnit is managed via the **JUnit BOM**, so you don’t need to pin versions on individual JUnit artifacts.

## Example

`Solution.hello()` returns `"Hello World!"` and `SolutionTest` asserts that output.

Happy coding!
