# Context Repository: starter project

This is the starting point for the project round. It is a small Spring Boot backend that already builds and runs. It contains one finished example (`Project`) for you to follow.

Read the brief you were given for what to build. This file only explains the starter.

## What is already here

- Spring Boot 3, Java 17, Maven
- In-memory H2 database (nothing to install, data resets on restart)
- A finished `Project` feature: entity, repository, service, controller, request/response classes and tests
- A shared error format (`ErrorResponse`) and a global exception handler (`GlobalExceptionHandler`) for 400 and 404 responses
- Swagger UI to try the API in the browser
- Two sample projects added on startup (`DataSeeder`)

## Run it

**Browser sandbox (GitHub Codespaces):** Java, Maven and the database are already set up. In the terminal, run:

```
mvn spring-boot:run
```

When the port 8080 notification appears, open it in the browser and add `/swagger-ui.html` to the address.

**VS Code on your laptop:** open this folder, wait for the Java project to finish loading, then open `ContextRepositoryApplication.java` and click **Run** above the `main` method.

**Command line** (if Maven is installed):

```
mvn spring-boot:run
```

**IntelliJ IDEA on your laptop:** open the `pom.xml` file as a project, wait for Maven to finish loading, then run `ContextRepositoryApplication`.

Then open (on a laptop):

- Swagger UI: http://localhost:8080/swagger-ui.html
- Example endpoint: http://localhost:8080/api/projects
- Database console (optional): http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:contextdb`, user `sa`, empty password)

If port 8080 is busy, add `server.port=8081` to `src/main/resources/application.properties`.

## Run the tests

VS Code: use the Testing panel, or run `mvn test`.

## Project layout

```
src/main/java/com/example/contextrepo/
├── ContextRepositoryApplication.java   entry point
├── DataSeeder.java                     sample data on startup
├── common/                             shared error format and exception handler
├── project/                            FINISHED EXAMPLE: follow this style
└── context/                            YOUR WORK GOES HERE
src/test/java/...                       example tests
```

## Existing endpoints

| Method | Path | Purpose |
|--------|------|---------|
| GET | `/api/projects` | List projects |
| GET | `/api/projects/{id}` | Get one project (404 if missing) |
| POST | `/api/projects` | Create a project (400 if invalid) |
| PUT | `/api/projects/{id}` | Update a project |
| DELETE | `/api/projects/{id}` | Delete a project |

## Documents to complete

- `DESIGN.md`: fill this in before you start coding
- `AI_USAGE.md`: record how you used AI tools
- Update this `README.md` at the end so it describes what you built
