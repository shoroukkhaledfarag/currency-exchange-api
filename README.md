# currency-exchange-api
# Currency Exchange Service

A Spring Boot microservice for managing currency information and fetching exchange rates using a Feign client.  
It supports PostgreSQL, Flyway migrations, unit/integration testing, and is fully containerized with Docker and Docker Compose.

---

## 🧰 Tech Stack

- Java 17 / 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- MapStruct
- Feign Client
- JUnit 5
- WireMock (for Feign testing)
- Docker & Docker Compose

---

## 📁 Project Structure

```
currency-exchange/
├── src/
│   ├── main/
│   │   ├── java/com/sanadfinance/currency_exchange/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── util/mappers/
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/         # Flyway SQL migrations
│
├── Dockerfile
├── docker-compose.yml
└── README.md
```

---

## 🧪 Running Tests

To run unit and integration tests:

```bash
./mvnw test
```

This includes:
- Unit tests for services and mappers
- Integration tests using **WireMock** to mock Feign client responses

---

## 🐘 Database: PostgreSQL + Flyway

Flyway is configured to automatically apply migrations on application startup.

- SQL scripts are in: `src/main/resources/db/migration/`
- Flyway will create and version your database schema automatically.

---

## 🐳 Running with Docker Compose

### 1. Build the Project

```bash
./mvnw clean package -DskipTests
```

### 2. Start the containers

```bash
docker-compose up --build
```

This will:
- Start the Spring Boot app
- Spin up PostgreSQL (on port `5432`)
- Run Flyway migrations automatically

### 3. Access

- App will be available at: `http://localhost:8080`
- PostgreSQL: `localhost:5432`, DB: `currencydb`, User: `postgres`, Password: `12345`

---

## 🐳 Dockerfile

A typical Dockerfile setup:

```dockerfile
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/currency-exchange.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## 🧃 docker-compose.yml

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:15
    container_name: currency_postgres
    environment:
      POSTGRES_DB: currencydb
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: 12345
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data

  app:
    build: .
    container_name: currency_app
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/currencydb
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: 12345

volumes:
  pgdata:
```

---

## 🔨 Build Locally (without Docker)

```bash
./mvnw clean install
java -jar target/currency-exchange.jar
```

Make sure PostgreSQL is running locally with the correct DB and credentials.

---

## ✅ Postman Collection (optional)

> http://localhost:8085/currency-exchange/swagger-ui/index.html

---

## ✍️ Author

Shorouk Khaled  
Sanad Finance – Currency Exchange Microservice  
2025

---