# Migration Guide: Spring Boot to Quarkus

This document summarizes the migration of the transaction-focused Spring Boot application to a Quarkus-based architecture.

## Quarkus Extensions Implemented

1. **`quarkus-arc`**: Provides dependency injection (CDI) support, replacing Spring's `@Service` and `@Autowired` with `@ApplicationScoped`, `@Inject`, and `@Observes StartupEvent`.
2. **`quarkus-resteasy-reactive-jackson`**: Implements high-performance, reactive REST routing for HTTP requests, replacing Spring MVC `@RestController` and `@PostMapping` with JAX-RS JAX-RS annotations.
3. **`quarkus-hibernate-orm-panache`**: Replaces Spring Data JPA. We utilized the **Repository Pattern** (`PanacheRepository`) to mirror the Spring Data repositories while keeping entities decoupled.
4. **`quarkus-jdbc-h2`**: Configures the in-memory H2 database driver to maintain self-contained execution.
5. **`quarkus-junit5-mockito`**: Integrates JUnit 5 and Mockito into the Quarkus test container for service and controller mocking.

## Technical Challenges Faced

### 1. JDK Compatibility & Quarkus Versioning
The modern baseline version of Quarkus (3.7+) requires Java 17 or higher. Because the developer environment was constrained to JDK 11 (located inside the Android Studio runtime), initial compilation failed with obscure Guice dependency injection errors (`QuarkusBootstrapProvider` not found). To resolve this, the project was configured to use **Quarkus 3.2.11.Final** (LTS), which maintains full compatibility with JDK 11 while keeping modern Jakarta EE 10 APIs (e.g. `jakarta.persistence.*`, `jakarta.transaction.*`) intact.

### 2. Annotation Processing (Lombok) vs Compilation Robustness
The Spring Boot baseline relied heavily on Lombok (`@Data`, `@AllArgsConstructor`). During the Quarkus build process, the annotation processor ran into classpath issues, preventing the compilation of getters, setters, and constructors. Rather than introducing complex annotation processing plugin configurations, we refactored the entities to use standard Java constructors, getters, and setters. This removed the Lombok build-time bottleneck and made the project compile cleanly on any Java compiler.

### 3. Panache vs Spring Data API Mappings
In Spring Data JPA, `findById` returns an `Optional<T>`. In Panache Repository, `findById` returns the entity type `T` directly (or `null`). The mock setups in `PurchaseServiceTest` and the lookup verification checks in `PurchaseService` were updated to handle nullable entity returns instead of Java `Optional`.

## How to Run the Application in Development Mode

Run the following command from the root of the project directory to launch the application in development mode (using the local JDK 11 and downloaded Maven):

```powershell
$env:JAVA_HOME="C:\Users\DIVYA\AppData\Local\Google\AndroidStudio2021.3\tmp\patch-update\jre"; $env:PATH="d:\java_task\apache-maven-3.9.6\bin;$env:PATH"; mvn quarkus:dev
```

If your terminal already has a JDK (version 11+) and Maven configured in the system PATH, you can simply run:

```bash
mvn quarkus:dev
```
