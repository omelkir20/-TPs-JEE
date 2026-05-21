# lab13-testing

Comprehensive testing for Spring Boot: repository, service, controller, and integration tests.
Includes JaCoCo code coverage reports.

## Run Tests
```bash
mvn clean test           # Run all tests
mvn clean verify         # Run tests + generate JaCoCo coverage
```

Coverage report: `target/site/jacoco/index.html`

## Test Structure
- `BookRepositoryTest`   — @DataJpaTest with TestEntityManager
- `BookServiceTest`      — Mockito unit tests
- `BookControllerTest`   — @WebMvcTest with MockMvc
- `BookIntegrationTest`  — @SpringBootTest full integration test
