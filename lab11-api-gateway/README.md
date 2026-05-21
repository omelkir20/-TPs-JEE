# lab11-api-gateway

Spring Cloud API Gateway with circuit breakers (Resilience4j), CORS, and request logging.

## Prerequisites
Start the microservices from lab10 first (discovery, book, user, analytics).

## Run
```bash
mvn spring-boot:run
```
Gateway available on http://localhost:8080

Routes:
- /api/books/**    → book-service
- /api/users/**    → user-service
- /api/analytics/** → analytics-service

Fallbacks available at /fallback/{books,users,analytics}
