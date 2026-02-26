# B2B Trade Order Management System — Backend

Spring Boot 3 · Java 17 · MySQL 8 · JWT Security · Docker · Swagger · MIT License

>  Return to lightweight overview: [main branch](../../tree/main)

 A production-style B2B trading backend system designed to simulate a simplified exchange engine with transactional trade execution and secure JWT-based authentication.

---

#  What This Project Demonstrates

- Stateless JWT authentication
- Role-based authorization (ADMIN / BUYER / SELLER)
- Order Book system 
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

##  User Roles & Access Control

The platform uses **stateless JWT authentication** and **role-based access control (RBAC)** enforced via Spring Security.

All protected endpoints require a valid JWT access token:

Authorization: Bearer <access_token>

---
---

##  Core Business Logic

The B2B Trade Order Management System is designed around transactional consistency, strict state control, and deterministic order matching.

The core business logic is implemented within the service layer, primarily inside the `TradeTransactionService`, `BuyOrderService`, and `SellOrderService`.

---

###  Order Creation Logic

When a BUY or SELL order is created:

- The authenticated user's identity is extracted from JWT.
- Product existence and active status are validated.
- Order price and quantity are validated.
- Initial order status is set (`OPEN` / `PENDING`).
- The order is persisted to the database.
- The order becomes visible in the Order Book.

All operations are validated before persistence to prevent invalid states.

---

### Order Book Aggregation

The Order Book:

- Aggregates BUY and SELL orders per product.
- Groups orders by price level.
- Sorts:
    - BUY orders → Highest price first (descending)
    - SELL orders → Lowest price first (ascending)
- Returns summarized quantity per price level.

This ensures correct price-time priority representation.

---

###  Matching Engine Logic

The matching process is executed via:

`POST /api/trades/match`

Matching follows these rules:

- BUY price must be **greater than or equal to** SELL price.
- Price-time priority is respected.
- Partial fills are supported.
- Orders remain OPEN until fully filled.
- Orders become COMPLETED when quantity reaches zero.

For each successful match:

- A `TradeTransaction` record is created.
- Buyer and seller balances are updated atomically.
- Order quantities are reduced accordingly.
- Order statuses are updated.

---

### Transaction Management

All trade executions run inside a database transaction.

This guarantees:

- Atomic balance updates
- No partial state corruption
- No double spending
- Consistent order status transitions
- Rollback on failure

If any validation fails, the entire transaction is reverted.

---

###  Order Cancellation Rules

A user can cancel:

- Only their own orders
- Only orders that are not fully completed

Cancelled orders:

- Are marked with `CANCELLED` status
- Are removed from active order book aggregation
- Cannot be reactivated

---

###  Reporting & Aggregation Logic

Reports are generated using aggregated trade data:

- Total trade volume
- Total transactions count
- User-level trade statistics
- Platform-wide analytics (ADMIN)

All reports are derived from persisted `TradeTransaction` records.

---

###  Security Enforcement in Business Flow

Every business operation enforces:

- Role validation via `@PreAuthorize`
- Authenticated identity extraction
- Ownership checks (user can modify only their own orders)
- Protection against unauthorized state modification

---

##  Design Principles Applied

- Layered Architecture
- Separation of Concerns
- Transactional Consistency
- Deterministic Matching Logic
- Stateless Authentication
- Clear Domain Modeling
- Explicit State Transitions

The system is designed to simulate a simplified exchange engine while maintaining production-grade architectural standards.

##  ADMIN

Full administrative authority over the entire B2B trading platform.

### User Management
- `GET /api/admin/users`  
  List platform users (optional role filter, paginated)

- `PUT /api/admin/users/{id}/block`  
  Block a user account

- `PUT /api/admin/users/{id}/unblock`  
  Unblock a user account

- `DELETE /api/admin/users/{id}`  
  Permanently delete a user


### Platform Reporting
- `GET /api/admin/reports`  
  Get overall platform summary

- `GET /api/reports/admin`  
  Get trading analytics report

- `GET /api/reports/admin/history`  
  Get full trade history (paginated)


### Product Management
- `POST /api/products`  
  Create a new product

- `PUT /api/products/{id}`  
  Update product details

- `PUT /api/products/{id}/deactivate`  
  Deactivate product

- `PUT /api/products/{id}/activate`  
  Activate product

- `GET /api/products/inactive`  
  View inactive products


### Trade Execution
- `POST /api/trades/match`  
  Execute order matching engine


### Market Access
- `GET /api/market/orderbook/{productId}`  
  View order book for a product

---

##  BUYER

Responsible for placing and managing purchase orders.

### Buy Order Management
- `POST /api/buy-orders`  
  Create buy order

- `GET /api/buy-orders`  
  List own buy orders (optional status filter)

- `DELETE /api/buy-orders/{id}`  
  Cancel own buy order


### Personal Reporting
- `GET /api/reports/me`  
  View personal trading summary

- `GET /api/reports/me/history`  
  View personal trade history (paginated)


### Market & Products
- `GET /api/products`  
  List active products (search supported)

- `GET /api/market/orderbook/{productId}`  
  View order book


### Account Management
- `PUT /api/users/change-password`  
  Change account password

---

##  SELLER

Responsible for placing and managing sell orders.

### Sell Order Management
- `POST /api/sell-orders`  
  Create sell order

- `GET /api/sell-orders`  
  List own sell orders (optional status filter)

- `DELETE /api/sell-orders/{id}`  
  Cancel own sell order


### Personal Reporting
- `GET /api/reports/me`  
  View personal trading summary

- `GET /api/reports/me/history`  
  View personal trade history (paginated)


### Market & Products
- `GET /api/products`  
  List active products

- `GET /api/market/orderbook/{productId}`  
  View order book


### Account Management
- `PUT /api/users/change-password`  
  Change account password

---

##  Public Endpoints

Accessible without authentication:

- `POST /api/auth/register`  
  Register as BUYER or SELLER

- `POST /api/auth/login`  
  Authenticate and receive JWT access token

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

#  API Demonstration

All endpoints were tested using both **Swagger UI** and **Postman** to validate authentication, role-based access control, order processing, and trade execution flow.

---

##  Swagger UI Screenshots

###  Authentication

![Swagger Login](docs/swagger/b2b_login.png)

![Swagger Register](docs/swagger/b2b_register.png)

---

###  Product & Order Management

![Swagger Get Products](docs/swagger/b2b_getProducts.png)

![Swagger Create Buy Order](docs/swagger/b2b_create_buyOrder.png)

![Swagger Create Sell Order](docs/swagger/b2b_addSellOrder.png)

![Swagger Order Book](docs/swagger/b2b_orderBook.png)

---

###  Trade Execution & Reports

![Swagger Execute Trade](docs/swagger/b2b_trade.png)

![Swagger Personal Report](docs/swagger/b2b_reports_me.png)

![Swagger Report History](docs/swagger/b2b_reportme_history.png)

![Swagger Change Password](docs/swagger/b2b_user_changePassword.png)

---

##  Postman Screenshots

###  Authentication Flow

![Postman Login](docs/postman/b2b_login_p.png)

![Postman Register](docs/postman/b2b_register_p.png)

---

###  Product & Order Flow

![Postman Add Product](docs/postman/b2b_admin_addProduct_p.png)

![Postman Get Active Products](docs/postman/b2b_admin_getActiveProducts_p.png)

![Postman Get Inactive Products](docs/postman/b2b_admin_getInactiveProducts_p.png)

![Postman Create Buy Order](docs/postman/b2b_buyOrder_delete_p.png)

---

###  Trade & Admin Operations

![Postman Trade Execution](docs/postman/b2b_tradeAlreadyComplate_p.png)

![Postman Delete Order](docs/postman/b2b_buyOrder_delete_p.png)

![Postman Reports Me](docs/postman/b2b_reports_me_p.png)



#  Future Improvements

- Refresh token implementation
- Order book caching (Redis)
- WebSocket live trade feed
- CI/CD pipeline
- Flyway migration

---

#  License

MIT License


