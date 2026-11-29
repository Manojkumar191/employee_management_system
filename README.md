# Employee Management System (EMS)

A production-grade, beginner-friendly REST API built with **Java 21**, **Spring Boot 3**, **Spring Data JPA**, **Hibernate**, **MySQL**, **Bean Validation**, and **Lombok**.

Designed for software engineering interview preparation, demonstrating clean layered architecture, separation of concerns, defensive validation, global exception handling, and industry-standard best practices.

---

## Table of Contents
1. [Architecture Overview](#architecture-overview)
2. [Project Structure](#project-structure)
3. [Technologies Used](#technologies-used)
4. [Prerequisites & Database Setup](#prerequisites--database-setup)
5. [How to Run in IntelliJ IDEA](#how-to-run-in-intellij-idea)
6. [API Endpoints & Postman Guide](#api-endpoints--postman-guide)
7. [In-Depth Conceptual Reference](#in-depth-conceptual-reference)
8. [Comprehensive Interview Questions & Answers](#comprehensive-interview-questions--answers)

---

## Architecture Overview

This project strictly follows the enterprise **Layered Architecture**:

```
[ Client / Postman ]
        │  HTTP Requests (JSON)
        ▼
┌────────────────────────────────────────────────────────┐
│  1. Controller Layer (EmployeeController)              │
│     - Handles HTTP requests and response codes         │
│     - Triggers DTO validation with @Valid              │
│     - Translates URI parameters and request bodies     │
└────────────────────────────────────────────────────────┘
        │  DTOs (EmployeeRequest / EmployeeResponse)
        ▼
┌────────────────────────────────────────────────────────┐
│  2. Service Layer (EmployeeService & Impl)             │
│     - Implements business logic & rules                │
│     - Manages transaction boundaries (@Transactional)  │
│     - Performs DTO <-> Entity mappings                 │
└────────────────────────────────────────────────────────┘
        │  Entity (Employee)
        ▼
┌────────────────────────────────────────────────────────┐
│  3. Repository Layer (EmployeeRepository)              │
│     - Data access abstraction (Spring Data JPA)        │
│     - Automatic query derivation from method names     │
└────────────────────────────────────────────────────────┘
        │  JPQL / SQL Dialect
        ▼
┌────────────────────────────────────────────────────────┐
│  4. ORM & Connection Pooling (Hibernate + HikariCP)    │
│     - Maps Java objects to relational tables           │
│     - Manages physical database connection pool        │
└────────────────────────────────────────────────────────┘
        │  TCP/IP Socket (Port 3306)
        ▼
┌────────────────────────────────────────────────────────┐
│  5. Database (MySQL: employee_db)                      │
│     - Persistent storage engine (InnoDB)               │
└────────────────────────────────────────────────────────┘
```

### Why does each layer exist?
* **Controller Layer**: Decouples network/HTTP protocols (HTTP headers, status codes, REST paths) from business logic.
* **Service Layer**: Houses the core domain logic (validating unique email rules, data transformation, transactional boundaries). Can be reused by different controllers or background tasks.
* **Repository Layer**: Isolates SQL queries and data storage technologies from business logic. Switching databases requires zero changes to the service layer.
* **JPA / Hibernate**: Automates SQL statement generation, relationship mapping, and caching.

---

## Project Structure

```text
com.employee.ems
│
├── controller
│      EmployeeController.java         # REST endpoints & HTTP routing
│
├── service
│      EmployeeService.java            # Business logic interface
│      EmployeeServiceImpl.java        # Concrete implementation with @Service
│
├── repository
│      EmployeeRepository.java         # Spring Data JPA repository
│
├── entity
│      Employee.java                   # JPA entity mapped to 'employees' table
│
├── dto
│      EmployeeRequest.java            # Inbound payload with Bean Validation
│      EmployeeResponse.java           # Outbound clean JSON response
│
├── exception
│      EmployeeNotFoundException.java  # Custom 404 runtime exception
│      EmailAlreadyExistsException.java# Custom 409 conflict exception
│      ErrorResponse.java              # Standard error JSON response body
│      GlobalExceptionHandler.java     # @RestControllerAdvice centralized error interceptor
│
└── EmployeeManagementApplication.java # Spring Boot main entry point
```

---

## Technologies Used

* **Language**: Java 21 LTS
* **Framework**: Spring Boot 3.4.3
* **Web**: Spring MVC, Embedded Apache Tomcat
* **ORM**: Hibernate 6 / Jakarta Persistence API (JPA) 3.1
* **Data Access**: Spring Data JPA
* **Connection Pool**: HikariCP
* **Database**: MySQL 8+
* **Validation**: Jakarta Bean Validation & Hibernate Validator
* **Boilerplate Reduction**: Project Lombok
* **Build Tool**: Apache Maven 3.9+
* **Testing / API Client**: Postman

---

## Prerequisites & Database Setup

### 1. Install Requirements
* JDK 21+ installed and set in `JAVA_HOME`.
* MySQL Server running on `localhost:3306`.
* Apache Maven or IntelliJ IDEA's bundled Maven.

### 2. Create the MySQL Database
Open MySQL Workbench, MySQL CLI, or your preferred SQL tool and execute:

```sql
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;
```

### 3. Verify Database Credentials
Open `src/main/resources/application.properties` and verify your username/password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```
*(Change `root` to your local MySQL password if different).*

---

## How to Run in IntelliJ IDEA

1. **Open Project**:
   * Open IntelliJ IDEA -> **File** -> **Open...**
   * Select the project folder: `c:\Users\Abumuzzammil\OneDrive\Desktop\Java Project`.
2. **Enable Annotation Processing (Required for Lombok)**:
   * Go to **Settings / Preferences** (`Ctrl + Alt + S`).
   * Navigate to **Build, Execution, Deployment** -> **Compiler** -> **Annotation Processors**.
   * Check **Enable annotation processing** -> Click **Apply** & **OK**.
3. **Run Application**:
   * Navigate to `src/main/java/com/employee/ems/EmployeeManagementApplication.java`.
   * Click the green **Play (Run)** icon next to `public static void main(String[] args)`.
   * The console should display the Spring Boot banner and confirm:
     `Tomcat started on port 8080 (http) with context path '/'`.

Alternatively, run from the terminal:
```bash
mvn spring-boot:run
```

---

## API Endpoints & Postman Guide

You can import the provided [`postman_collection.json`](postman_collection.json) directly into Postman for instant testing.

| # | HTTP Method | Endpoint | Description | Status Code |
|---|-------------|----------|-------------|-------------|
| 1 | `POST` | `/api/employees` | Create a new employee | `201 Created` |
| 2 | `GET` | `/api/employees` | Retrieve all employees | `200 OK` |
| 3 | `GET` | `/api/employees/{id}` | Retrieve employee by ID | `200 OK` |
| 4 | `PUT` | `/api/employees/{id}` | Update existing employee | `200 OK` |
| 5 | `DELETE` | `/api/employees/{id}` | Delete employee by ID | `200 OK` |
| 6 | `GET` | `/api/employees/department/{department}` | Search employees by department | `200 OK` |
| 7 | `GET` | `/api/employees/search?name={name}` | Case-insensitive partial name search | `200 OK` |

---

### Detailed Request & Response Examples

#### 1. Create Employee
* **Method**: `POST`
* **URL**: `http://localhost:8080/api/employees`
* **Header**: `Content-Type: application/json`
* **Request Body**:
```json
{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 85000.00
}
```
* **Expected Response (`201 Created`)**:
```json
{
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 85000.0
}
```

---

#### 2. Get All Employees
* **Method**: `GET`
* **URL**: `http://localhost:8080/api/employees`
* **Expected Response (`200 OK`)**:
```json
[
    {
        "id": 1,
        "name": "John Doe",
        "email": "john.doe@example.com",
        "department": "Engineering",
        "salary": 85000.0
    }
]
```

---

#### 3. Get Employee by ID
* **Method**: `GET`
* **URL**: `http://localhost:8080/api/employees/1`
* **Expected Response (`200 OK`)**:
```json
{
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 85000.0
}
```

---

#### 4. Update Employee
* **Method**: `PUT`
* **URL**: `http://localhost:8080/api/employees/1`
* **Header**: `Content-Type: application/json`
* **Request Body**:
```json
{
    "name": "Johnathan Doe",
    "email": "john.doe@example.com",
    "department": "Engineering Management",
    "salary": 95000.00
}
```
* **Expected Response (`200 OK`)**:
```json
{
    "id": 1,
    "name": "Johnathan Doe",
    "email": "john.doe@example.com",
    "department": "Engineering Management",
    "salary": 95000.0
}
```

---

#### 5. Search by Department
* **Method**: `GET`
* **URL**: `http://localhost:8080/api/employees/department/Engineering Management`
* **Expected Response (`200 OK`)**:
```json
[
    {
        "id": 1,
        "name": "Johnathan Doe",
        "email": "john.doe@example.com",
        "department": "Engineering Management",
        "salary": 95000.0
    }
]
```

---

#### 6. Search by Name (Partial & Case-Insensitive)
* **Method**: `GET`
* **URL**: `http://localhost:8080/api/employees/search?name=john`
* **Expected Response (`200 OK`)**:
```json
[
    {
        "id": 1,
        "name": "Johnathan Doe",
        "email": "john.doe@example.com",
        "department": "Engineering Management",
        "salary": 95000.0
    }
]
```

---

#### 7. Delete Employee
* **Method**: `DELETE`
* **URL**: `http://localhost:8080/api/employees/1`
* **Expected Response (`200 OK`)**:
```json
{
    "message": "Employee with ID 1 has been deleted successfully",
    "status": "SUCCESS"
}
```

---

#### 8. Validation Error Test (Defensive Validation)
* **Method**: `POST`
* **URL**: `http://localhost:8080/api/employees`
* **Request Body**:
```json
{
    "name": "",
    "email": "invalid-email-format",
    "department": "",
    "salary": -500.00
}
```
* **Expected Response (`400 Bad Request`)**:
```json
{
    "timestamp": "2026-09-15T09:00:00",
    "status": 400,
    "error": "Validation Failed",
    "message": "Invalid input data provided. Please check the 'validationErrors' field for details.",
    "path": "/api/employees",
    "validationErrors": {
        "name": "Employee name is mandatory and cannot be blank",
        "email": "Email must be a valid, well-formed email address (e.g., john.doe@example.com)",
        "department": "Department is mandatory and cannot be blank",
        "salary": "Salary must be a positive number greater than zero"
    }
}
```

---

#### 9. Not Found Error Test
* **Method**: `GET`
* **URL**: `http://localhost:8080/api/employees/9999`
* **Expected Response (`404 Not Found`)**:
```json
{
    "timestamp": "2026-09-15T09:00:00",
    "status": 404,
    "error": "Not Found",
    "message": "Employee not found with id: 9999",
    "path": "/api/employees/9999"
}
```

---

## In-Depth Conceptual Reference

### Spring Annotations Explained
1. **`@SpringBootApplication`**:
   Combines `@Configuration` (declares bean definitions), `@EnableAutoConfiguration` (auto-wires beans based on classpath jars), and `@ComponentScan` (recursively scans packages for Spring components).
2. **`@RestController`**:
   Meta-annotation combining `@Controller` and `@ResponseBody`. Tells Spring that every method returns domain objects serialized directly into HTTP response bodies (JSON) rather than rendering HTML views.
3. **`@RequestMapping("/api/employees")`**:
   Maps incoming web requests to specific controller classes or methods based on URI patterns.
4. **`@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`**:
   Convenience shortcut annotations for `@RequestMapping(method = RequestMethod.GET/POST/PUT/DELETE)`.
5. **`@Service`**:
   Stereotype annotation declaring that the class holds business logic, calculations, and transactional boundaries.
6. **`@Repository`**:
   Stereotype annotation indicating a Data Access Object (DAO). Automatically translates database-specific SQLExceptions into Spring's unchecked `DataAccessException` hierarchy.
7. **`@Entity` & `@Table`**:
   JPA annotations marking the class as a persistent database entity and mapping it to the specified table name.
8. **`@Id` & `@GeneratedValue(strategy = GenerationType.IDENTITY)`**:
   Marks the primary key field and delegates auto-increment generation to MySQL's native `AUTO_INCREMENT` column mechanism.
9. **`@Valid`**:
   Instructs Spring's Validator to execute validation rules on the incoming request body before the controller method executes.
10. **`@RestControllerAdvice` & `@ExceptionHandler`**:
    Provides centralized, cross-cutting exception interception using Spring AOP. Rather than wrapping every controller method in `try-catch`, any thrown exception bubbles up to the `@ExceptionHandler` methods.

---

### Why Constructor Injection over Field Injection?

Field injection (`@Autowired private EmployeeRepository employeeRepository;`) is widely considered an anti-pattern because:
1. **Immutability**: Constructor injection allows fields to be declared `final`, preventing unintended mutation after initialization.
2. **Null Safety**: Guarantees that an object cannot be created in an incomplete, half-initialized state.
3. **Ease of Unit Testing**: With constructor injection, you can pass mock objects (`new EmployeeServiceImpl(mockRepository)`) in plain JUnit tests without needing Spring reflection or test runners.
4. **Circular Dependency Detection**: Constructor injection detects circular dependencies at startup time instead of failing unexpectedly at runtime.

---

### Spring Data JPA Query Derivation

Spring Data JPA uses method name parsing conventions. When it sees:
```java
List<Employee> findByNameContainingIgnoreCase(String name);
```
At runtime, Spring Data's proxy generator parses the method name into parts:
* `find...By`: Signals a SELECT query.
* `Name`: Target property of the `Employee` entity.
* `Containing`: Generates `LIKE %?%`.
* `IgnoreCase`: Wraps both column and parameter in `LOWER()` or `UPPER()`.

Resulting SQL generated by Hibernate:
```sql
select e1_0.id, e1_0.department, e1_0.email, e1_0.name, e1_0.salary 
from employees e1_0 
where upper(e1_0.name) like upper(?) escape '\';
```

---

## Comprehensive Interview Questions & Answers

### 1. Explain the project architecture.
> **Answer**: The project follows the layered enterprise architecture pattern:
> * **Controller Layer (`EmployeeController`)**: Handles HTTP requests, path parameters, request bodies, and validation status codes.
> * **Service Layer (`EmployeeService` / `EmployeeServiceImpl`)**: Encapsulates business logic, DTO-to-entity mapping, and transaction boundaries.
> * **Repository Layer (`EmployeeRepository`)**: Provides data access using Spring Data JPA abstractions.
> * **Database Layer (MySQL)**: Persistent relational storage managed via Hibernate ORM and HikariCP connection pooling.
> This ensures strict separation of concerns, high testability, and loose coupling.

### 2. Why did you use Spring Boot instead of plain Spring Framework?
> **Answer**: Plain Spring requires extensive boilerplate XML/Java configurations for DispatcherServlet, view resolvers, and manual dependency version management. Spring Boot provides:
> 1. **Auto-Configuration**: Sensible defaults based on classpath dependencies.
> 2. **Starter Dependencies**: Curated dependency bundles that eliminate version mismatch issues.
> 3. **Embedded Web Server**: Tomcat is packaged inside the JAR, eliminating the need for standalone Tomcat WAR deployment.
> 4. **Production Readiness**: Actuator metrics, health checks, and externalized configuration out of the box.

### 3. Why `@Service`? What is the difference between `@Component` and `@Service`?
> **Answer**: `@Component` is the generic root stereotype annotation for any Spring-managed bean. `@Service` is a specialization of `@Component` that semantically identifies the class as holding business logic. While functionally identical to `@Component` in bean registration, `@Service` adds semantic clarity, enables tooling/auditing support, and provides an ideal target for pointcut expressions in Aspect-Oriented Programming (such as transaction management and profiling).

### 4. What is Dependency Injection (DI) and Inversion of Control (IoC)?
> **Answer**: **IoC (Inversion of Control)** is the architectural principle where control of object creation and lifecycle management is transferred from the application code to a framework container (Spring ApplicationContext).
> **DI (Dependency Injection)** is the design pattern used to implement IoC: instead of a class instantiating its dependencies directly using `new`, the container injects the required dependencies at runtime (typically via constructor injection).

### 5. Why JPA instead of raw JDBC?
> **Answer**:
> * **Boilerplate Reduction**: Raw JDBC requires writing repetitive code for opening connections, statements, result set parsing, and closing resources. JPA automates all object-relational mapping.
> * **Database Portability**: Raw JDBC uses database-specific SQL strings. JPA uses JPQL and database dialects, allowing switching databases with minimal code changes.
> * **Advanced Features**: JPA provides automated dirty checking, first-level/second-level caching, lazy loading, and transaction lifecycle management.

### 6. What is Hibernate?
> **Answer**: JPA (Jakarta Persistence API) is merely a specification (a set of interfaces and rules). **Hibernate** is the concrete Object-Relational Mapping (ORM) framework that implements the JPA specification, translating Java object interactions into optimized SQL dialect queries executed against the relational database.

### 7. Explain the complete request lifecycle from Postman to MySQL.
> **Answer**:
> 1. Postman issues an HTTP request (e.g., `POST /api/employees` with JSON body).
> 2. The embedded **Tomcat** receives the network packet and passes it to Spring's **DispatcherServlet** (Front Controller).
> 3. **HandlerMapping** routes the request to `EmployeeController.createEmployee()`.
> 4. **HttpMessageConverter (Jackson)** deserializes JSON into `EmployeeRequest`.
> 5. **Jakarta Validator** validates `@Valid` constraints.
> 6. The controller passes the DTO to `EmployeeServiceImpl`.
> 7. The service checks business rules (e.g. duplicate email), maps DTO to `Employee` entity, and invokes `EmployeeRepository.save()`.
> 8. **Hibernate** generates the `INSERT INTO employees ...` SQL statement.
> 9. **HikariCP** leases a physical MySQL connection, and the **MySQL JDBC Driver** sends the SQL over TCP to MySQL.
> 10. MySQL executes the statement and returns the generated primary key.
> 11. The service transforms the saved entity into an `EmployeeResponse` DTO.
> 12. The controller wraps the DTO in `ResponseEntity.status(HttpStatus.CREATED)` and returns it. Jackson serializes it back to JSON and sends it over HTTP to Postman.

### 8. What happens when an employee is not found?
> **Answer**: When `getEmployeeById(id)` or `updateEmployee(id, ...)` is called with an invalid ID, the repository's `findById()` returns an empty `Optional`. The service triggers `.orElseThrow(() -> new EmployeeNotFoundException(id))`.
> Because of `@RestControllerAdvice`, `GlobalExceptionHandler` intercepts the `EmployeeNotFoundException`, constructs a structured `ErrorResponse` object with timestamp, status `404 Not Found`, and the error message, and returns it with HTTP status `404`.

### 9. Why did you create DTOs instead of using the Entity directly in controllers?
> **Answer**:
> 1. **Security (Prevent Mass Assignment)**: Direct entity exposure allows malicious clients to inject unwanted fields (e.g., overriding primary keys, roles, or audit columns).
> 2. **Decoupling**: Database schema changes (renaming a column) do not break the external REST API contract.
> 3. **Performance & Serialization**: Prevents infinite recursion issues during JSON serialization caused by bidirectional entity relationships (`@OneToMany` / `@ManyToOne`).
> 4. **Tailored Validation**: Input validation rules (e.g., `@NotBlank`) belong to the API contract layer, keeping database entities clean.

### 10. How does validation work in Spring Boot?
> **Answer**: Validation is implemented using Jakarta Bean Validation annotations (`@NotBlank`, `@Email`, `@Positive`, etc.) on the DTO fields. When the controller method argument is annotated with `@Valid`, Spring executes the validation before method invocation. If constraints are violated, Spring throws `MethodArgumentNotValidException`. Our `GlobalExceptionHandler` intercepts this exception, extracts each field error and message, and returns a clean HTTP 400 Bad Request with a detailed `validationErrors` map.

### 11. What is `@ControllerAdvice` / `@RestControllerAdvice` and how does it work?
> **Answer**: `@RestControllerAdvice` is a global interceptor that uses Spring's Aspect-Oriented Programming (AOP) mechanism. It provides centralized cross-cutting exception handling across all `@RestController` beans in the application. It eliminates repetitive `try-catch` blocks in controllers and ensures every error response follows a uniform JSON structure.

### 12. What is the difference between HTTP `POST` and HTTP `PUT`?
> **Answer**:
> * **`POST`**: Used to create a new subordinate resource. It is **non-idempotent** (sending the same request multiple times creates multiple duplicate resources). Returns status `201 Created`.
> * **`PUT`**: Used to update/replace an existing resource at a specific URI (or create it if the URI is known). It is **idempotent** (calling PUT multiple times with the same payload produces the exact same resource state). Returns status `200 OK` or `204 No Content`.

### 13. Why prefer constructor injection instead of `@Autowired` on private fields?
> **Answer**:
> 1. Fields can be made `final` to ensure immutability.
> 2. Prevents half-initialized objects and `NullPointerException`s.
> 3. Makes unit testing fast and easy because dependencies can be passed manually without Spring or reflection.
> 4. Discovers circular dependencies immediately at startup.
