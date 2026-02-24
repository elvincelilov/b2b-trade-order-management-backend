# B2B Trade Order Management System — Backend

Spring Boot 3 · Java 17 · MySQL · JWT Security · Docker · Swagger · MIT License

A production-style B2B Trade Order Management backend built with Spring Boot, featuring secure JWT authentication, role-based authorization, transactional order processing, and containerized deployment support.

---

## Status

This `main` branch intentionally stays lightweight during active development.  
All source code and detailed documentation live in the `development` branch.

---

## Quick Links

-  Development branch: [development](../../tree/development)
-  Full Documentation: [View Development README](../../blob/development/README.md)

---

## System Overview

This system manages business-to-business trade orders with secure access control and transactional order lifecycle handling.

### User Roles

- **ADMIN** — Full system control
- **SELLER** — Create and manage product listings, handle outgoing orders
- **BUYER** — Place and track orders

---

## Core Capabilities

- JWT-based stateless authentication
- Role-based endpoint restrictions
- Order lifecycle management
- Transaction-safe updates
- Pagination & filtering
- Swagger-documented REST API
- Dockerized runtime environment

---

## Branch Strategy

- `main` → Stable presentation branch
- `development` → Active development branch

---

## License

This project is licensed under the MIT License — see the `LICENSE` file for details.