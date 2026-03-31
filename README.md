# API Automation Framework (RestAssured + Java)

A professional, industry-standard API Automation Framework built from scratch to perform End-to-End (E2E) validations using Java, RestAssured, and TestNG. This repository serves as a portfolio project demonstrating robust API testing practices.

## 🚀 Tech Stack
- **Java 11** - Core programming language
- **RestAssured** - Powerful library for REST API automation
- **TestNG** - Test runner and assertion framework
- **Maven** - Build and dependency management
- **ExtentReports** - Rich and interactive HTML reporting
- **Jackson Databind** - JSON Serialization & Deserialization (POJO)
- **JSON Schema Validator** - Strict payload structure validations
- **GitHub Actions** - Continuous Integration (CI) pipeline to run tests on every push

## 📐 Architecture & Design Patterns
- **POJO Data Binding**: Requests and Responses are mapped to plain Java Objects, ensuring type safety and preventing hardcoded JSON strings.
- **Centralized Routing**: Endpoints are strictly managed in a constants class for easy maintenance.
- **Spec Builders**: Global implementations of `RequestSpecification` and `ResponseSpecification` to handle repetitive headers, base URLs, and logging dynamically.
- **Configurations Management**: Environment variables (like `base.url`) are parsed from `config.properties`.

## ⚙️ Test Coverage (CRUD Operations)
The framework validates against the public `JSONPlaceholder` API, executing the entire lifecycle:
1. **POST** - Creates a new user resource and validates deserialized properties.
2. **GET** - Retrieves the user and runs strict **JSON Schema validation** (`user-schema.json`).
3. **PUT** - Updates the user payload and verifies updated fields.
4. **DELETE** - Removes the user resource.

## 🏃 Getting Started

### Prerequisites
- Java JDK 11+
- Maven installed
- An IDE (IntelliJ IDEA, Eclipse, etc.)

### Execution
To run the automated test suite from your terminal:
```bash
mvn clean test
```

### 📊 Reports
Once the execution finishes, a rich HTML report is automatically generated. You can find it under the project folder at:  
`/reports/Test-Report-[timestamp].html`
