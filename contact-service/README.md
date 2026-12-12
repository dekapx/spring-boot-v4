# contact-service

Spring Boot 4.2.0 / JDK 27 / Spring MVC (virtual threads) / JPA / PostgreSQL / Caffeine / springdoc OpenAPI.

## Run
```bash
docker compose up -d
mvn spring-boot:run
```

## API (`/api/v1/contacts`)
| Method | Path | Description |
|---|---|---|
| POST | `/api/v1/contacts` | Create (201 + Location) |
| GET | `/api/v1/contacts/{id}` | Get by id (cached) |
| GET | `/api/v1/contacts?page=0&size=50` | List (paged, size capped at 500) |
| PUT | `/api/v1/contacts/{id}` | Update (refreshes cache) |
| DELETE | `/api/v1/contacts/{id}` | Delete (evicts cache) |

## OpenAPI / Swagger
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Disable in production with `SWAGGER_ENABLED=false`.

## JDK
Requires JDK 27 (`java -version`). JDK 27 is a non-LTS release; the current LTS is JDK 25.
If your toolchain lags, set `<java.version>25</java.version>` in `pom.xml`.

## Load test
`k6 run -e BASE_URL=http://localhost:8080 load-test/contacts.js`
