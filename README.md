# dmnc-portfolio-service

## Running the Application Locally

1. **Clone the repository**

   ```sh
   git clone <repo-url>
   cd dnmc-portfolio
   ```

2. **Install Java 17+ and Maven**

   - Ensure you have Java 17 or higher and Maven installed on your system.
   - Check versions:
     ```sh
     java -version
     mvn -version
     ```

3. **Set up External Dependencies**

   - **CouchDB Database**
     - Install and run CouchDB locally.
     - Create a database and user for development.
     - Update CouchDB connection details in `src/main/resources/application-dev.yml`.
   - **Redis**
     - Install and run Redis locally.
     - Update Redis connection details in `src/main/resources/application-dev.yml`.

4. **Configure Environment**

   - By default, the application uses `application.yml` and `application-dev.yml` for local development.
   - To switch environments, set the `spring.profiles.active` property (e.g., `dev` or `prod`).
   - Example (for dev):
     ```sh
     export SPRING_PROFILES_ACTIVE=dev
     ```

5. **Run the Application**
   ```sh
   ./mvnw spring-boot:run
   ```

## Configuring External Dependencies

- **CouchDB and Redis configs** are set in:
  - `src/main/resources/application-dev.yml` (for development)
  - `src/main/resources/application-prod.yml` (for production)

## API Documentation (Swagger)

- The application uses Springdoc OpenAPI for API documentation.
- After starting the app, access Swagger UI at:
  - [http://localhost:8080/api/v1/swagger-ui.html](http://localhost:8080/api/v1/swagger-ui.html)
- The OpenAPI docs are available at:
  - [http://localhost:8080/api/v1/docs](http://localhost:8080/api/v1/docs)

## Coding and Linting Practices

- Follow Java naming conventions for classes, methods, and variables.
- Use meaningful names for variables, methods, and classes.
- Keep methods short and focused on a single responsibility.
- Write Javadoc for public classes and methods.
- Avoid code duplication; use utility methods or services where appropriate.
- Use dependency injection for service and repository classes.
- Handle exceptions gracefully and log errors meaningfully.
- Write unit and integration tests for new features.
- Use 2 or 4 spaces for indentation (be consistent).
- Remove unused imports and variables.
- Use a linter (e.g., Checkstyle or Spotless) to enforce code style.

---

For any issues or questions, please refer to the documentation or raise an issue in the repository.
