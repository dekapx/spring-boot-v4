# contact-service-reactive

Spring Boot 4.2.0 / WebFlux / R2DBC / PostgreSQL CRUD API for `Contact`.

## Run
```bash
docker compose up -d
mvn spring-boot:run
```

## API (`/api/v1/contacts`)
| Method | Path | Description |
|---|---|---|
| POST | `/api/v1/contacts` | Create (201 + Location) |
| GET | `/api/v1/contacts/{id}` | Get by id |
| GET | `/api/v1/contacts?page=0&size=50` | List (paged, size capped at 500) |
| PUT | `/api/v1/contacts/{id}` | Update |
| DELETE | `/api/v1/contacts/{id}` | Delete (204) |

```bash
curl -X POST localhost:8080/api/v1/contacts -H 'Content-Type: application/json' \
  -d '{"firstName":"Jane","lastName":"Doe","email":"jane@example.com","phoneNumber":"+353 1 234 5678"}'
```

```html
http://localhost:8080/swagger-ui/index.html
```

```json
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "phoneNumber": "+353 1 234 5678"
}
```

## Throughput: 50k req/min (~833 req/s)
Fully non-blocking stack (Netty + R2DBC), so a few event-loop threads suffice.
The real limit is the DB: the R2DBC pool is sized 20-50 connections in `application.yml`.
Load test on your target hardware (k6, wrk, Gatling) and watch the pool/latency metrics.

## Additional requirements
For a production-grade service handling this traffic, I recommend adding:
1. Pagination and sorting for GET APIs.
2. Redis caching for frequently accessed contacts.
3. Global rate limiting.
4. Spring Security with JWT authentication.
5. Flyway database migrations.
6. Micrometer and Prometheus/Grafana monitoring.
7. k6 or Gatling performance tests targeting 833+ requests/second.