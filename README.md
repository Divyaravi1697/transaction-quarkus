# transaction-quarkus

A **Quarkus 3.2.11** migration of the Spring Boot transaction demo application.

## Overview

This project demonstrates a simple purchase flow where a customer can buy a product. The service ensures:
- Transactional integrity – purchase is rolled back when the customer has insufficient funds.
- In‑memory H2 database for quick local testing.
- REST endpoints powered by **RESTEasy Reactive**.

The migration replaces Spring Boot's `@RestController`, Spring DI, and Spring Data JPA with Quarkus equivalents (CDI, JAX‑RS, and Panache).

## Prerequisites

- **Java 11** (set `JAVA_HOME` accordingly and ensure `java` is on `PATH`).
- **Maven** – the repository includes a bundled Maven distribution under `apache-maven-3.9.6`. You can either add its `bin` directory to `PATH` or invoke it directly:
  ```powershell
  .\apache-maven-3.9.6\bin\mvn.cmd -version
  ```
- **Git** – for version control.

## Building & Running the Application

```powershell
# From the project root (d:\java_task)
# Compile and start in dev mode
.\\apache-maven-3.9.6\\bin\\mvn.cmd quarkus:dev
```

The application will start on **http://localhost:8085** (configured in `application.properties`).

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/purchase/{customerId}/{productId}` | Attempt a purchase. Returns `200` on success, `400` with an error message if funds are insufficient, or `500` for unexpected errors. |
| `GET`  | `/api/customer/{id}/balance` | Retrieve the current balance of a customer (plain‑text). Returns `404` if the customer does not exist. |

### Example Calls

```bash
# Successful purchase (customer 1, product 2)
curl -X POST http://localhost:8085/api/purchase/1/2

# Get balance for customer 1
curl http://localhost:8085/api/customer/1/balance
```

## Running Tests

```powershell
# Run all unit/integration tests
.\apache-maven-3.9.6\bin\mvn.cmd test
```
All tests should pass (`7` tests at the time of migration).

## Project Structure

```
src/main/java/com/example/transaction/
├─ entity/          # JPA entities (Customer, Product, CustomerOrder)
├─ repository/      # Panache repositories
├─ service/         # Business logic (PurchaseService)
├─ controller/      # JAX‑RS resources (PurchaseController, CustomerController)
└─ ...
```

## Migration Notes

See `MIGRATION.md` for a detailed step‑by‑step account of the migration process, challenges encountered (e.g., Lombok removal, Quarkus version selection), and how transaction handling was preserved.

## License

This example project is provided under the **MIT License**. Feel free to fork, modify, and use it as a learning resource.
