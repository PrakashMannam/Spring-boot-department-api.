# Spring Boot Actuator

## What is Actuator?

Spring Boot Actuator provides monitoring and management endpoints for applications.

Built-in endpoints:

- `/actuator/health`
- `/actuator/info`
- `/actuator/beans`
- `/actuator/mappings`

Used for:
- monitoring
- debugging
- production checks
- metrics
- internal application information

---

# Why Do We Need Actuator?

In real backend systems, applications run on servers/cloud platforms.

Monitoring tools need ways to check:
- whether application is alive
- health status
- loaded beans
- memory usage
- request mappings

Example:

```http
GET /actuator/health
```

Response:

```json
{
  "status": "UP"
}
```

---

# Custom Actuator Endpoint

Spring Boot also allows creating custom actuator endpoints.

Example:

```java
@Endpoint(id = "features")
```

Creates endpoint:

```text
/actuator/features
```

---

# FeatureEndpoint Class

Purpose:
Expose enabled/disabled application features.

Example response:

```json
{
  "Department": {
    "enabled": true
  },
  "User": {
    "enabled": false
  }
}
```

---

# Important Concepts Used

## @Component

Marks class as Spring Bean.

Spring creates and manages object automatically.

---

## @Endpoint

Registers custom actuator endpoint.

Example:

```java
@Endpoint(id = "features")
```

becomes:

```text
/actuator/features
```

---

## ConcurrentHashMap

Thread-safe version of HashMap.

Used because Spring Beans are shared between multiple requests.

---

## Nested Static Class

```java
private static class Feature
```

Used when helper class belongs only to parent class.

No separate file needed.

---

## Lombok Annotations

### @Data

Generates:
- getters
- setters
- toString()
- equals()
- hashCode()

### @NoArgsConstructor

Creates empty constructor.

### @AllArgsConstructor

Creates constructor with all fields.

---

# Complete Flow

Spring Boot Starts
↓
Spring scans classes
↓
Finds @Component
↓
Creates FeatureEndpoint Bean
↓
Constructor initializes featureMap
↓
Spring detects @Endpoint
↓
Registers /actuator/features
↓
Browser sends request
↓
features() method executes
↓
Spring converts Java object to JSON
↓
Response returned

---

# Key Learning

Spring Boot can expose Java objects directly as HTTP endpoints.

Developer writes Java code.
Spring automatically handles:
- object creation
- dependency injection
- JSON conversion
- endpoint mapping
- HTTP response generation