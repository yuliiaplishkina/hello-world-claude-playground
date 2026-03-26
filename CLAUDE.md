# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
mvn spring-boot:run          # Run the application (http://localhost:8080)
mvn test                     # Run all tests
mvn -Dtest=HelloWorldServiceTest test  # Run a single test class
mvn clean package            # Build executable JAR
java -jar target/hello-world-0.0.1-SNAPSHOT.jar  # Run the JAR directly
```

No Maven wrapper is included — Maven must be installed locally.

## Architecture

Three-layer structure: `HelloWorldController` → `HelloWorldService` → response.

- **Controller** (`/api/hello`): Handles `GET` requests with optional `name` query param; uses constructor injection
- **Service**: Contains greeting logic — returns `"Hello, World!"` for null/blank name, `"Hello, {name}!"` otherwise

## Testing

Three levels of tests:
- **Unit** (`HelloWorldServiceTest`): Tests service logic directly
- **MVC slice** (`HelloWorldControllerTest`): Uses `@WebMvcTest` + Mockito to test controller in isolation
- **Full integration** (`HelloWorldApplicationTest`): Uses `@SpringBootTest` with random port + `TestRestTemplate` for real HTTP calls
