# VGT Backend

Fresh Spring Boot 4 API with Maven, JPA, H2, validation, and Lombok.

## Requirements

- Java 21+

## Run

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

Server starts at `http://localhost:8080`.

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/health` | Health check |
| GET | `/api/items` | List items |
| GET | `/api/items/{id}` | Get item |
| POST | `/api/items` | Create item |
| PUT | `/api/items/{id}` | Update item |
| DELETE | `/api/items/{id}` | Delete item |

### Example create

```bash
curl -X POST http://localhost:8080/api/items ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Sample\",\"description\":\"First item\"}"
```

H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:vgt`
