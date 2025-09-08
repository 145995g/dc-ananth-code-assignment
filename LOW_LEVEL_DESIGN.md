# Low-Level Design (Concise) - Ananth Library API

Purpose: Quick reference for reviewers. Summarizes key technical decisions and how they map to code.

## Architecture
- Layered: Controller → Service → Repository.
- DTO vs Entity: `BookDto` (API validation) separate from `Book` (JPA entity). Mapping in `BookService`.
- Versioned base path: `/library-api/v1/...`.

## API Surface (Books)
- GET `/library-api/v1/books` → list
- GET `/library-api/v1/books/{id}` → fetch
- POST `/library-api/v1/books` → create
- PUT `/library-api/v1/books/{id}` → full replace
- PATCH `/library-api/v1/books/{id}` → partial update (apply non-null fields)
- DELETE `/library-api/v1/books/{id}` → delete

Notes:
- Partial update DTO: `BookPartialUpdateDto` (all fields optional). Logic: `BookService.partialUpdateBook()` merges non-null fields; checks ISBN conflicts.
- Status codes: 200/201/204, 400 (validation), 404 (not found), 409 (conflict), 429 (rate limit), 500 (unexpected).

## Validation
- Jakarta Validation on `BookDto` and `Book` (regex for ISBN, length/range checks).
- Controller uses `@Valid`; errors handled centrally.

## Exception Handling
- `GlobalExceptionHandler` (`@RestControllerAdvice`):
  - 404 `BookNotFoundException`
  - 409 `DuplicateIsbnException`
  - 400 `MethodArgumentNotValidException` with field errors
  - 500 generic

## Transactions
- Service methods mutating data are `@Transactional`: `createBook`, `updateBook`, `partialUpdateBook`, `deleteBook`.
- Default isolation (READ_COMMITTED). Rollback on runtime exceptions.

## Security & CORS
- CORS via `SecurityConfig` (WebMvcConfigurer):
  - Path: `/library-api/**`
  - Origins: localhost dev origins
  - Methods: GET, POST, PUT, PATCH, DELETE, OPTIONS
  - Credentials: allowed (require explicit origins; no wildcard)
- Filters:
  - `SecurityHeadersFilter` adds basic headers (CSP, X-Frame-Options, etc.).
  - `RateLimitingFilter`: 100 req/min per IP; returns 429 on exceed.

## Logging
- SLF4J; business logs in Service/Controller.
- `RequestLoggingFilter`: logs method, path, status, duration.
- Dev: verbose SQL; Prod: reduced verbosity. Logs to `logs/library-api.log` with rotation.

## Persistence
- Spring Data JPA (`BookRepository`) with derived methods + one JPQL search.
- Dev DB: H2 in-memory (`create-drop`). Prod: external DB with `validate`.

## Configuration & Docs
- Profiles: `application.yml` (dev), `application-prod.yml` (prod).
- Swagger/OpenAPI: `src/main/resources/openapi.yaml` (paths use `/library-api/v1`).
- Actuator: health/info/metrics (reduced in prod).

## Reviewer Checklist (Brief)
- API
  - Endpoints match OpenAPI (including PATCH semantics)
  - Correct status codes; validation on inputs
- Service/Transactions
  - `@Transactional` on write ops; ISBN uniqueness enforced
- Security
  - CORS origins explicit with credentials; headers present; rate limiting active
- Persistence
  - Repository methods aligned to use cases; entity constraints set (unique ISBN)
- Observability
  - Request logs include status/duration; errors go through handler

Future improvements (tracked): MapStruct for mapping, pagination, optimistic locking, Flyway, caching, JWT auth, tracing.
