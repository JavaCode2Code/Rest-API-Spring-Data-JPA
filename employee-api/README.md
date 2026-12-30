# Employee API

A Spring Boot REST API for managing employee records. The API is generated from a Spring Data repository using Spring Data REST.

## Technology

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA and Spring Data REST
- MySQL Connector/J
- Maven (the project includes the Maven Wrapper)

## Employee data

An employee has the following properties:

| Property | Description |
|---|---|
| `id` | Identity-generated employee ID |
| `firstName` | Employee's first name |
| `lastName` | Employee's last name |

## Requirements

- Java 21
- MySQL running locally, or a compatible database configured through the Spring datasource properties

By default, the application connects to `jdbc:mysql://localhost:3306/batchdb?createDatabaseIfNotExist=true` using username `root` and password `admin`. These development credentials are configured in `src/main/resources/application.properties`; change them for your environment and do not use them as production credentials.

## Run the application

From the project root in Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The server uses Spring Boot's default port, `8080`. Its context path is `/employee-api`.

To build and run the packaged application:

```powershell
.\mvnw.cmd clean package
java -jar target\employee-api-0.0.1-SNAPSHOT.jar
```

## API

Spring Data REST exposes the `EmployeeRepository` at:

```text
http://localhost:8080/employee-api/employees
```

Available repository operations:

| Method | Path | Description |
|---|---|---|
| `GET` | `/employees` | List employees |
| `GET` | `/employees/{id}` | Retrieve one employee |
| `POST` | `/employees` | Create an employee |
| `PUT` | `/employees/{id}` | Replace an employee |
| `PATCH` | `/employees/{id}` | Partially update an employee |
| `DELETE` | `/employees/{id}` | Delete an employee |

These are Spring Data REST-generated endpoints, not custom controllers. Responses use Spring Data REST's repository representation (HAL JSON by default).

### Create an employee

```powershell
curl.exe -i -X POST http://localhost:8080/employee-api/employees `
  -H "Content-Type: application/json" `
  -d '{"firstName":"Ada","lastName":"Lovelace"}'
```

### Retrieve employees

```powershell
curl.exe http://localhost:8080/employee-api/employees
```

## Tests

Run the test suite with:

```powershell
.\mvnw.cmd test
```

The test configuration uses an in-memory H2 database, but H2 is not currently declared as a project dependency. As a result, the existing `contextLoads` test may fail with a missing `org.h2.Driver`. The test currently checks application startup only and does not contain API assertions.
