# Spring Boot Tutorial Project Guide

This file is for quick revision and clear understanding of what this project is doing.

## 1. What This Project Is

This project is a Spring Boot REST API for managing departments.

It currently does these things:

- Starts a web server on port `8082`
- Connects to a MySQL database named `departmentdb`
- Accepts HTTP requests like `GET`, `POST`, `PUT`, and `DELETE`
- Converts JSON request bodies into Java objects
- Saves and reads `Department` data using JPA/Hibernate
- Returns Java objects back as JSON responses
- Validates incoming request data
- Handles one custom not-found exception with a custom response

High-level flow:

`Client -> Controller -> Service -> Repository -> Hibernate/JPA -> MySQL -> back to client`

## 2. Project Structure

- `SpringBootTutorialApplication`
  Starts the app
- `controller`
  Handles HTTP requests
- `service`
  Contains business logic
- `repository`
  Talks to the database
- `entity`
  Holds Java models like `Department`
- `error`
  Holds custom exception classes and exception handlers
- `application.properties`
  Holds app configuration
- `pom.xml`
  Holds dependencies

## 3. Important Files

- `src/main/java/com/prakash/springboottutorial/SpringBootTutorialApplication.java`
- `src/main/java/com/prakash/springboottutorial/controller/HelloController.java`
- `src/main/java/com/prakash/springboottutorial/controller/DepartmentController.java`
- `src/main/java/com/prakash/springboottutorial/entity/Department.java`
- `src/main/java/com/prakash/springboottutorial/entity/ErrorMessage.java`
- `src/main/java/com/prakash/springboottutorial/service/DepartmentService.java`
- `src/main/java/com/prakash/springboottutorial/service/DepartmentServiceImpl.java`
- `src/main/java/com/prakash/springboottutorial/repository/DepartmentRepository.java`
- `src/main/java/com/prakash/springboottutorial/error/DepartmentNotFoundException.java`
- `src/main/java/com/prakash/springboottutorial/error/RestResponseEntityExceptionHandler.java`
- `src/main/resources/application.properties`
- `pom.xml`

## 4. Startup Flow

When you run the project, Java starts from:

`SpringBootTutorialApplication.main()`

This line runs the whole Spring app:

```java
SpringApplication.run(SpringBootTutorialApplication.class, args);
```

What happens during startup:

1. Spring creates the application context
2. Spring reads `application.properties`
3. Spring starts embedded Tomcat
4. Spring scans package `com.prakash.springboottutorial`
5. Spring finds controllers, services, repositories, and advice classes
6. Spring creates bean objects for them
7. Spring wires dependencies using injection
8. Spring configures web layer, validation, JSON conversion, JPA, Hibernate, and datasource
9. Spring connects to MySQL
10. Hibernate prepares entity-table mapping

## 5. Layer-by-Layer Meaning

### Controller Layer

Controller classes receive HTTP requests and return HTTP responses.

In this project:

- `HelloController`
- `DepartmentController`

They are the entry point of API calls.

### Service Layer

Service classes hold business logic.

In this project:

- `DepartmentService`
- `DepartmentServiceImpl`

This layer decides what to do with data before or after DB access.

### Repository Layer

Repository classes talk to the database.

In this project:

- `DepartmentRepository`

This layer uses Spring Data JPA, so you do not write normal SQL manually for basic operations.

### Entity Layer

Entity classes represent database data as Java classes.

In this project:

- `Department`

This is the object that gets saved into the DB and also returned in API responses.

### Error Layer

This layer handles custom error responses.

In this project:

- `DepartmentNotFoundException`
- `RestResponseEntityExceptionHandler`
- `ErrorMessage`

## 6. Annotation Meanings

### Spring Boot / Bean / Web Annotations

#### `@SpringBootApplication`

Used on the main application class.

Meaning:

- marks the main Spring Boot app
- enables auto-configuration
- enables component scanning
- allows configuration setup

Think of it as:

"Start everything Spring needs for this app."

#### `@RestController`

Used on controller classes.

Meaning:

- this class handles HTTP requests
- return values are sent directly as response body

If a method returns a `Department`, Spring sends JSON.
If a method returns a `String`, Spring sends text.

#### `@GetMapping`

Maps an HTTP GET request to a method.

Example:

```java
@GetMapping("/departments")
```

Means:

"When GET request comes to `/departments`, run this method."

#### `@PostMapping`

Maps an HTTP POST request to a method.

Used for creating new records.

#### `@PutMapping`

Maps an HTTP PUT request to a method.

Used for updating records.

#### `@DeleteMapping`

Maps an HTTP DELETE request to a method.

Used for deleting records.

#### `@PathVariable`

Takes a value from the URL and puts it into a method parameter.

Example:

```java
@GetMapping("/departments/{id}")
public Department fetchDepartmentById(@PathVariable("id") Long departmentId)
```

If URL is `/departments/5`, then `departmentId = 5`.

#### `@RequestBody`

Tells Spring:

"Take JSON from the request body and convert it into a Java object."

Example:

```java
public Department saveDepartment(@RequestBody Department department)
```

If client sends JSON, Spring uses Jackson to make a `Department` object.

#### `@Valid`

Tells Spring to validate the object before entering the method normally.

If validation rules fail, Spring throws a validation exception.

Example in this project:

`departmentName` must not be blank.

#### `@Autowired`

Tells Spring to inject the required dependency automatically.

Example:

```java
@Autowired
private DepartmentService departmentService;
```

Meaning:

- Spring creates the service object
- Spring puts it into this field

#### `@Service`

Marks a class as service-layer bean.

Meaning:

- Spring will create and manage this object
- this class is treated as business logic layer

#### `@Repository`

Marks a class or interface as repository layer.

Meaning:

- Spring manages it as persistence component
- used for DB access

#### `@ControllerAdvice`

Used for global exception handling across controllers.

Meaning:

- if matching exceptions happen in controllers, this advice can handle them

#### `@ExceptionHandler`

Used inside `@ControllerAdvice` or controller.

Meaning:

- when this exception occurs, run this handler method

Example in this project:

```java
@ExceptionHandler(DepartmentNotFoundException.class)
```

#### `@ResponseStatus`

Can be used to define HTTP status.

In this project, the actual status is mainly being set using `ResponseEntity.status(...)`.

### JPA / Entity Annotations

#### `@Entity`

Marks a Java class as a JPA entity.

Meaning:

- this class maps to a database table

#### `@Id`

Marks the primary key field.

Meaning:

- this field uniquely identifies each row

#### `@GeneratedValue`

Tells JPA to auto-generate the primary key value.

Example:

```java
@GeneratedValue(strategy = GenerationType.AUTO)
```

Meaning:

- database/JPA decides the ID automatically
- you usually do not send this while creating a new record

### Validation Annotation

#### `@NotBlank`

Validation rule for strings.

Meaning:

- value cannot be `null`
- value cannot be empty `""`
- value cannot be only spaces `"   "`

In this project:

```java
@NotBlank(message = "Please Add Department Name")
private String departmentName;
```

### Lombok Annotations

#### `@Data`

Generates:

- getters
- setters
- `toString()`
- `equals()`
- `hashCode()`

#### `@NoArgsConstructor`

Generates an empty constructor.

Useful because:

- frameworks like JPA/Jackson often need to create an empty object first

#### `@AllArgsConstructor`

Generates a constructor with all fields.

#### `@Builder`

Lets you create objects using builder pattern.

Example:

```java
Department d = Department.builder()
    .departmentName("CSE")
    .departmentAddress("Block A")
    .departmentCode("CSE101")
    .build();
```

## 7. What Each Class Is Doing

### `SpringBootTutorialApplication`

- entry point of the project
- starts Spring Boot

### `HelloController`

- handles `GET /`
- returns `"Hey there!!!"`

### `DepartmentController`

- handles all department-related API requests
- receives request data
- passes work to service layer
- returns service result to client

Endpoints here:

- `POST /departments`
- `GET /departments`
- `GET /departments/{id}`
- `DELETE /departments/{id}`
- `PUT /departments/{id}`
- `GET /departments/name/{name}`

### `Department`

- represents a department row in the database
- also represents JSON request/response data

Fields:

- `departmentId`
- `departmentName`
- `departmentAddress`
- `departmentCode`

### `DepartmentService`

- interface for department business operations

### `DepartmentServiceImpl`

- real implementation of department logic
- calls repository methods
- contains not-found logic and partial update logic

### `DepartmentRepository`

- extends `JpaRepository`
- gets CRUD methods automatically
- also contains derived finder methods by name

### `DepartmentNotFoundException`

- custom exception for not-found department case

### `RestResponseEntityExceptionHandler`

- catches `DepartmentNotFoundException`
- returns `404 NOT_FOUND` with a custom error body

### `ErrorMessage`

- simple response object used for error output

## 8. Request Flow From Start To End

### General Flow for Any Department Request

1. Client sends HTTP request
2. Tomcat receives request
3. Spring `DispatcherServlet` receives request
4. Spring finds matching controller method
5. Spring prepares method arguments
6. Validation may run
7. Controller method executes
8. Controller calls service
9. Service calls repository
10. Repository uses Hibernate/JPA
11. Hibernate runs SQL on MySQL
12. Result comes back
13. Service returns data
14. Controller returns data
15. Jackson converts Java object to JSON
16. HTTP response is sent back to client

## 9. Endpoint-by-Endpoint Flow

### `GET /`

Handled by `HelloController`.

Flow:

1. client sends GET `/`
2. Spring maps it to `helloWorld()`
3. method returns string
4. string is written as response body

Response:

```text
Hey there!!!
```

### `POST /departments`

Used to create a new department.

Example request:

```json
{
  "departmentName": "CSE",
  "departmentAddress": "Block A",
  "departmentCode": "CSE101"
}
```

Flow:

1. request reaches controller
2. `@RequestBody` converts JSON to `Department`
3. `@Valid` checks validation rules
4. if `departmentName` is blank, request fails here
5. controller logs message
6. controller calls `departmentService.saveDepartment(department)`
7. service calls `departmentRepository.save(department)`
8. Hibernate creates insert SQL
9. MySQL stores the row
10. generated ID is added into object
11. saved object returns
12. Spring converts it to JSON response

### `GET /departments`

Used to get all departments.

Flow:

1. controller method runs
2. service calls `findAll()`
3. Hibernate runs select query
4. rows become `Department` objects
5. list returns as JSON array

### `GET /departments/{id}`

Used to get one department by ID.

Flow:

1. `id` comes from URL using `@PathVariable`
2. controller calls service
3. service calls `findById(id)`
4. JPA returns `Optional<Department>`
5. if present, return department
6. if absent, throw `DepartmentNotFoundException`
7. global exception handler catches it
8. custom error response is returned with `404`

### `DELETE /departments/{id}`

Used to delete department by ID.

Flow:

1. controller gets `id`
2. service calls `deleteById(id)`
3. JPA/Hibernate performs delete
4. controller returns success string

### `PUT /departments/{id}`

Used to update a department.

Flow:

1. incoming JSON becomes `Department`
2. service reads existing department from DB
3. service checks each incoming field
4. only non-null and non-empty values are copied
5. service saves updated entity
6. updated object is returned as JSON

This method currently behaves like partial update logic.

### `GET /departments/name/{name}`

Used to get department by name.

Flow:

1. `name` comes from URL
2. service calls repository method
3. Spring Data creates query from method name
4. matching department is returned

## 10. What Happens Internally With JSON

Spring uses Jackson for JSON conversion.

### Incoming JSON

Client sends:

```json
{
  "departmentName": "CSE"
}
```

Spring/Jackson creates:

```java
Department d = new Department();
d.setDepartmentName("CSE");
```

### Outgoing JSON

If controller returns:

```java
return department;
```

Spring/Jackson converts it into JSON automatically.

## 11. What Hibernate/JPA Is Doing

JPA is the API. Hibernate is the implementation doing the actual work.

It handles:

- mapping class to table
- generating SQL
- inserting rows
- selecting rows
- updating rows
- deleting rows
- converting DB rows to Java objects
- generating IDs

Examples in this project:

- `save()` -> insert or update
- `findAll()` -> select all
- `findById()` -> select by ID
- `deleteById()` -> delete
- `findByDepartmentNameIgnoreCase()` -> derived query

## 12. Common Exception Cases

### Validation Failure

If request body has:

```json
{
  "departmentName": ""
}
```

then `@NotBlank` fails.

Likely result:

- Spring throws validation exception
- method may not run fully
- client gets bad request response

### Bad JSON

If JSON syntax is wrong, Spring cannot parse request body.

Likely result:

- JSON parsing exception
- `400 Bad Request`

### Department Not Found

In `GET /departments/{id}`, if ID does not exist:

- service throws `DepartmentNotFoundException`
- global handler catches it
- response becomes `404`

### Update Not Found Risk

In update method, current code does:

```java
departmentRepository.findById(departmentId).get();
```

If ID is missing:

- `Optional.get()` throws exception
- this is currently not custom handled
- likely becomes `500 Internal Server Error`

### Delete Not Found Risk

Delete does not currently have custom not-found handling either.

### Database Connection Failure

If MySQL is down or credentials are wrong:

- app may fail at startup
- or request may fail with DB-related exception

## 13. Why Service Layer Exists

Even if some methods look small, service layer is useful because:

- business logic stays out of controller
- controller stays focused on HTTP
- repository stays focused on DB
- app becomes easier to maintain

In this project, service already contains:

- not-found check
- update logic
- orchestration between controller and repository

## 14. Current Endpoints Summary

- `GET /`
- `POST /departments`
- `GET /departments`
- `GET /departments/{id}`
- `DELETE /departments/{id}`
- `PUT /departments/{id}`
- `GET /departments/name/{name}`

## 15. Example Requests

### Create Department

```http
POST /departments
Content-Type: application/json
```

```json
{
  "departmentName": "CSE",
  "departmentAddress": "Block A",
  "departmentCode": "CSE101"
}
```

### Get All

```http
GET /departments
```

### Get By ID

```http
GET /departments/1
```

### Update

```http
PUT /departments/1
Content-Type: application/json
```

```json
{
  "departmentName": "ECE"
}
```

### Delete

```http
DELETE /departments/1
```

## 16. Quick Revision Version

If you want to remember this project in one minute:

- Spring Boot starts app and server
- controller receives HTTP request
- `@RequestBody` converts JSON to Java object
- `@Valid` checks rules like `@NotBlank`
- controller calls service
- service applies business logic
- repository talks to DB through JPA
- Hibernate generates SQL and talks to MySQL
- returned Java object becomes JSON response
- `@ControllerAdvice` handles custom exceptions globally

## 17. Best Simple Mental Model

Use this line to remember the project:

`Request comes in -> Spring finds controller -> controller calls service -> service calls repository -> repository uses Hibernate -> DB responds -> response goes back as JSON`

## 18. What To Improve Later

Good next improvements for learning:

- add validation handler for cleaner error messages
- handle update not-found properly
- handle delete not-found properly
- return `ResponseEntity` for more explicit HTTP responses
- use constructor injection instead of field injection
- add unit tests and controller tests
- add DTOs later for cleaner API design

