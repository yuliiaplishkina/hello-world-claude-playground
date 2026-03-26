# Hello World — Spring Boot + Java 21

A minimal Spring Boot project demonstrating a REST endpoint, a service layer, and full JUnit 5 test coverage.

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
    │   │   ├── HelloWorldController.java    ← REST controller
    │   │   └── HelloWorldService.java       ← business logic
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/example/helloworld/
            ├── HelloWorldServiceTest.java       ← unit tests
            ├── HelloWorldControllerTest.java    ← MVC slice tests
            └── HelloWorldApplicationTest.java   ← integration tests
```

## Running the App

```bash
./mvnw spring-boot:run
```

Then call the endpoint:

```bash
# Default greeting
curl http://localhost:8080/api/hello
# → Hello, World!

# Personalised greeting
curl "http://localhost:8080/api/hello?name=Alice"
# → Hello, Alice!
```

## Running Tests

```bash
./mvnw test
```

## Test Coverage

| Class | Test file | Type |
|-------|-----------|------|
| `HelloWorldService` | `HelloWorldServiceTest` | Unit |
| `HelloWorldController` | `HelloWorldControllerTest` | MVC slice (`@WebMvcTest`) |
| Full app | `HelloWorldApplicationTest` | Integration (`@SpringBootTest`) |
