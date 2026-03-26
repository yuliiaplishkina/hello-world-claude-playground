# Hello World — Spring Boot + Java 21

A minimal Spring Boot project demonstrating REST endpoints, a service layer, and full JUnit 5 test coverage.

## Tech Stack

| Tool | Version |
|------|---------|
| Java | 21 (LTS) |
| Spring Boot | 3.4.4 |
| JUnit | 5 (via `spring-boot-starter-test`) |
| Build | Maven |

## Project Structure

```
hello-world-spring/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/example/helloworld/
    │   │   ├── HelloWorldApplication.java   ← entry point
    │   │   ├── HelloWorldController.java    ← REST controller (/api/hello)
    │   │   ├── HelloWorldService.java       ← greeting logic
    │   │   ├── InfoController.java          ← REST controller (/info)
    │   │   └── InfoService.java             ← date/time logic
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/example/helloworld/
            ├── HelloWorldServiceTest.java
            ├── HelloWorldControllerTest.java
            ├── HelloWorldApplicationTest.java
            ├── InfoServiceTest.java
            └── InfoControllerTest.java
```

## Running the App

> **Note:** No Maven wrapper is included. Maven must be installed locally.
> If Maven is using a different Java version, set `JAVA_HOME` explicitly:
> ```bash
> export JAVA_HOME=$(/usr/libexec/java_home -v 21)
> ```

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## API Endpoints

### GET /api/hello

Returns a greeting. Accepts an optional `name` query parameter.

```bash
curl http://localhost:8080/api/hello
# → Hello, World!

curl "http://localhost:8080/api/hello?name=Alice"
# → Hello, Alice!
```

### GET /info

Returns the current server date and time in `yyyy-MM-dd HH:mm:ss` format.

```bash
curl http://localhost:8080/info
# → 2026-03-26 16:00:00
```

## Running Tests

```bash
mvn test
```

To run a single test class:

```bash
mvn -Dtest=InfoServiceTest test
```

## Test Coverage

| Class | Test file | Type |
|-------|-----------|------|
| `HelloWorldService` | `HelloWorldServiceTest` | Unit |
| `HelloWorldController` | `HelloWorldControllerTest` | MVC slice (`@WebMvcTest`) |
| `InfoService` | `InfoServiceTest` | Unit |
| `InfoController` | `InfoControllerTest` | MVC slice (`@WebMvcTest`) |
| Full app | `HelloWorldApplicationTest` | Integration (`@SpringBootTest`) |
