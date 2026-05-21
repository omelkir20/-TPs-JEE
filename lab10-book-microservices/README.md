# lab10-book-microservices

Full microservices architecture: discovery, book, user, and analytics services.

## Start Order
1. `cd discovery-service && mvn spring-boot:run`  → http://localhost:8761
2. `cd book-service && mvn spring-boot:run`       → http://localhost:8081
3. `cd user-service && mvn spring-boot:run`       → http://localhost:8082
4. `cd analytics-service && mvn spring-boot:run`  → http://localhost:8083

## Key Endpoints
- GET http://localhost:8081/api/books
- GET http://localhost:8082/api/users
- GET http://localhost:8083/api/analytics/stats
