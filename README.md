# Spring Boot Department Management API

A RESTful API built with Spring Boot for managing department records. This project was developed as a hands-on learning application upon completing a Spring Boot course.

## Tech Stack

- **Java**
- **Spring Boot** (Web, Data JPA, Actuator)
- **MySQL** (Database)
- **Hibernate** (ORM)
- **Lombok** (Boilerplate code reduction)
- **Maven** (Dependency Management)

## Key Features

- **Full CRUD Operations**: Create, Read, Update, and Delete departments.
- **Validation**: Request body validation (e.g., `@NotBlank` constraints).
- **Global Exception Handling**: Custom `@ControllerAdvice` for handling exceptions like `DepartmentNotFoundException` with structured JSON responses.
- **Custom Actuator Endpoint**: Exposes a `/actuator/features` endpoint for monitoring application feature flags.

## API Endpoints

| HTTP Method | Endpoint                   | Description                             |
| :---------- | :------------------------- | :-------------------------------------- |
| `GET`       | `/`                        | Simple Hello World check                |
| `POST`      | `/departments`             | Create a new department                 |
| `GET`       | `/departments`             | Retrieve a list of all departments      |
| `GET`       | `/departments/{id}`        | Retrieve a specific department by ID    |
| `PUT`       | `/departments/{id}`        | Update an existing department by ID     |
| `DELETE`    | `/departments/{id}`        | Delete a department by ID               |
| `GET`       | `/departments/name/{name}` | Retrieve a department by its exact name |

## Setup and Run Instructions

1. **Database Setup**:
   Ensure you have MySQL installed and running. Create a database named `departmentdb`.
2. **Configure Credentials**:
   Open `src/main/resources/application.properties` and update your MySQL username and password if needed.

3. **Run the Application**:
   Open a terminal in the root directory of the project and run:

   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the API**:
   The server starts on port `8082`. You can test the endpoints using Postman or your browser at `http://localhost:8082/`.
