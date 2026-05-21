# Spring Boot Labs

A collection of 13 progressive Spring Boot labs covering core to advanced topics.

## Labs Overview

| Lab | Title | Key Topics |
|-----|-------|-----------|
| lab01-hello-world | Hello World | Spring Boot basics, @RestController |
| lab02-spring-thymeleaf | Spring MVC + Thymeleaf | Form handling, validation, templates |
| lab03-student-portal | Student Portal | Full CRUD, Thymeleaf, Bootstrap |
| lab04-student-api | Student REST API | JPA, H2, exception handling |
| lab05-book-catalog | Book Catalog | OpenAPI/Swagger, Actuator, Security |
| lab06-student-management | Student Management | Spring Data JPA, PostgreSQL, transactions |
| lab07-book-catalog-jpa | Book Catalog JPA | Flyway migrations, pagination |
| lab08-book-catalog-redis | Book Catalog Redis | Redis caching, @Cacheable/@CacheEvict |
| lab09-eureka-feign | Eureka + Feign | Service discovery, declarative HTTP clients |
| lab10-book-microservices | Book Microservices | Full microservices architecture (4 services) |
| lab11-api-gateway | API Gateway | Spring Cloud Gateway, circuit breakers |
| lab12-docker-k8s | Docker + Kubernetes | Dockerfile, docker-compose, K8s manifests |
| lab13-testing | Comprehensive Testing | Unit/integration tests, Mockito, JaCoCo |

## Prerequisites

- Java 17+
- Maven 3.8+
- For Redis labs: Redis server running on localhost:6379
- For PostgreSQL labs: PostgreSQL running (or use the included H2 fallback)
- For microservices labs: Start services in order (eureka first)

## Running a Lab

```bash
cd lab01-hello-world
mvn spring-boot:run
```

Then open http://localhost:8080

## Running Tests (Lab 13)

```bash
cd lab13-testing
mvn clean test        # Run tests
mvn clean verify      # Run tests + generate JaCoCo coverage report
# View coverage: target/site/jacoco/index.html
```
