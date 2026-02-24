# B2B Trade Order Management System — Backend

Spring Boot 3 · Java 17 · MySQL 8 · JWT Security · Docker · Swagger · MIT License

>  Return to lightweight overview: [main branch](../../tree/main)

A production-style B2B trading backend system that simulates a simplified exchange engine with LIMIT and MARKET order processing, transactional trade execution, and secure JWT-based authentication.

---

#  What This Project Demonstrates

- Stateless JWT authentication
- Role-based authorization (ADMIN / BUYER / SELLER)
- Order Book system (LIMIT & MARKET orders)
- Trade matching logic
- Transaction-safe trade execution
- Real-time buy/sell processing
- Reporting endpoints
- Dockerized runtime (multi-stage build)
- Environment-based configuration
- Swagger-documented REST API

---

# System Architecture
Client (Swagger / Postman)
↓
Spring Boot REST API
- Controllers
- Services (Business & Trade Logic)
- TradeTransactionService (Matching Engine)
- DTO & Mapper Layer
- Repositories (JPA)
- Security (JWT Filter + Config)
- Global Exception Handling
- MySQL Database

---

# 👥 User Roles

###  ADMIN
- Full system access
- View reports
- Manage users

###  SELLER
- Place SELL orders
- Add products
- View own trade history

###  BUYER
- Place BUY orders
- Execute MARKET orders
- View own trade history

---

#  Order System

## Order Types

### LIMIT Order
- Executes only at specified price
- Stored in order book until matched

### MARKET Order
- Executes immediately against best available price

---

#  TradeTransactionService (Core Engine)

Handles:

- Matching BUY and SELL orders
- Partial and full order fills
- Transaction-safe execution
- Prevents invalid state transitions
- Updates order status correctly

All matching logic runs inside database transactions to ensure consistency.

---

#  Security Model

### Authentication
- JWT-based stateless authentication
- Access token required for protected endpoints

Header format:


Authorization: Bearer <access_token>


### Protected Routes
- `/admin/**`
- `/buyer/**`
- `/seller/**`

Role-based restrictions enforced via Spring Security configuration.

---

#  Layered Architecture


entity/
dto/
mapper/
repository/
service/
security/
exception/
config/
controller/


- Entities → Domain models
- DTO → API communication layer
- Mapper → Entity ↔ DTO conversion
- Service → Business logic
- Repository → Data access
- Security → JWT filter & role config
- Exception → Global error handling

---

#  Docker Configuration

## Dockerfile (Multi-Stage)

Stage 1 — Build:

- Maven 3.9 + Temurin 17
- Dependency caching
- Package fat JAR

Stage 2 — Runtime:

- eclipse-temurin:17-jre-jammy
- Exposes port 9909
- Runs: `java -jar app.jar`

---

## docker-compose.yml

Services:

### MySQL
- Image: mysql:8.0
- Database: b2b_db
- Port: 3310 → 3306
- Persistent volume: mysql_data

### Spring Boot App
- Port: 9909
- Environment-based DB configuration
- Depends on MySQL

Internal connection:  jdbc:mysql://mysql:3306/b2b_db 

---

#  Environment Configuration

Uses environment variables:
- SPRING_DATASOURCE_URL : mysql://localhost:3306/b2b_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
- SPRING_DATASOURCE_USERNAME : root 
- SPRING_DATASOURCE_PASSWORD : admin 
- SERVER_PORT : 9909 

application.properties:

- spring.datasource.url=${SPRING_DATASOURCE_URL}
- spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
- spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
- server.port=${SERVER_PORT}

No hardcoded credentials.

---

#  API Documentation

Swagger UI: 

Local:

http://localhost:9909/swagger-ui/index.htm 

---

#  How to Run (Local)

###  Clone
git clone elvincelilov/b2b_trade_order_management

###  Run with Docker Compose
docker-compose up --build

###  Access 
http://localhost:9909 

Swagger:

http://localhost:9909/swagger-ui/index.html


Stop:  docker-compose down


---

#  API Testing

- Swagger UI
- Postman

Documentation folder:


docs/
- swagger/
- postman/
- screenshots/


---

#  Reporting

- Buy/Sell reports
- Trade history endpoints
- Role-based visibility
- Aggregated order data

---

#  Database Details

- MySQL 8
- Hibernate `ddl-auto=update`
- SQL logging enabled
- Persistent volume

---

#  Branch Strategy

- `main` → Lightweight presentation branch
- `development` → Active development branch

---

#  Future Improvements

- Refresh token implementation
- Order book caching (Redis)
- WebSocket live trade feed
- CI/CD pipeline
- Flyway migration

---

# 📜 License

MIT License


