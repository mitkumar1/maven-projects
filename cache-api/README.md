# Cache API Spring Boot Application

## Overview
This project is a Spring Boot REST API for managing in-memory caches. It demonstrates:
- Custom cache management with a pluggable provider
- Spring Boot configuration properties
- RESTful endpoints for cache operations
- Scheduled tasks using virtual threads (Java 21+)
- Spring Security (HTTP Basic authentication)

## Features
- Add, retrieve, and remove cache entries via REST endpoints
- Configurable cache managers and aliases via `application.yml`
- Scheduler logs cache status every minute using a virtual thread
- Secured endpoints (default user: `admin`, password: `admin123`)

## Requirements
- Java 21 or later (for virtual threads)
- Maven 3.6+

## How to Build and Run
1. **Clone the repository**
2. **Navigate to the cache-api module:**
   ```sh
   cd maven-projects/cache-api
   ```
3. **Build the project:**
   ```sh
   mvn clean install
   ```
4. **Run the application:**
   ```sh
   mvn spring-boot:run
   ```
   The app will start on port 8081 by default.

## API Usage
All endpoints require HTTP Basic authentication (`admin`/`admin123`).

### Example Endpoints
- **Get cache entry:**
  ```
  GET /cache/{cacheManager}/{cacheAlias}/{key}
  ```
- **Add cache entry:**
  ```
  POST /cache/{cacheManager}/{cacheAlias}/{key}/{value}
  ```
- **Remove cache entry:**
  ```
  DELETE /cache/{cacheManager}/{cacheAlias}/{key}
  ```

### Example curl command
```
curl -u admin:admin123 http://localhost:8081/cache/manager1/alias1/myKey
```

## Configuration
- Edit `src/main/resources/application.yml` to configure cache managers, aliases, and other properties.
- Security user/password can be set in `application-security.yml`.

## Testing
Run all tests with:
```
mvn test
```

## Notes
- Scheduler uses Java virtual threads for efficient background execution.
- All endpoints are secured by default.

---
For questions or contributions, please open an issue or pull request.
