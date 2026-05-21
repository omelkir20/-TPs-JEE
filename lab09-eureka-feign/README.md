# lab09-eureka-feign

Spring Cloud microservices with Eureka service discovery and Feign clients.
Three services: eureka-server, product-service, order-service.

## Start Order
1. `cd eureka-server && mvn spring-boot:run`  → http://localhost:8761
2. `cd product-service && mvn spring-boot:run` → http://localhost:8081
3. `cd order-service && mvn spring-boot:run`   → http://localhost:8082

## Key Endpoints
- GET  http://localhost:8081/products
- POST http://localhost:8082/orders  `{"productId": 1, "quantity": 2}`
