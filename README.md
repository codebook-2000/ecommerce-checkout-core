# E-commerce Cart & Checkout Core

## Overview
This is a core cart service for a small online store. It features a PostgreSQL-backed product catalog, a Redis-backed highly available shopping cart, strict user isolation via JWT authentication, and an extensible discount calculation engine using the Strategy pattern. All currency math is handled using integers (cents) to prevent floating-point precision loss.

## 📝 Project Write-Up
As requested in the assignment requirements, a detailed write-up covering architectural decisions, trade-offs, and AI collaboration is included in this repository.

Please refer to the [`WRITEUP.md`](./WRITEUP.md) file located in the root directory of this project for the complete answers.

---

## Prerequisites
* Java 21
* Maven
* Docker & Docker Compose (Virtualization must be enabled)

## Installation & Running the Application

1. **Start the Infrastructure (PostgreSQL & Redis):**
   ```bash
   docker compose up -d
   ```

2. **Run the Automated Tests:**
   ```bash
   ./mvnw clean test
   ```

3. **Start the Spring Boot Server:**
   ```bash
   ./mvnw spring-boot:run
   ```

## Seed Data

###### To test the API, you can seed a product directly into the running PostgreSQL container:
   ```bash
   docker exec -it ecommerce-postgres psql -U ecommerce_user -d checkout_db -c "INSERT INTO products (name, description, price_in_cents) VALUES ('Wireless Headphones', 'High-quality audio', 5000);"
   ```

## API Usage Examples

1. **Signup and Get Token**
   ```bash
   curl -X POST http://localhost:8080/api/auth/signup -H "Content-Type: application/json" -d "{\"username\":\"testuser\", \"password\":\"password123\"}"
   ```
   (Copy the token from the response)

2. **Add Item to Cart**
   ```bash
   curl -X POST "http://localhost:8080/api/cart/items/1?quantity=2" -H "Authorization: Bearer YOUR_TOKEN_HERE"
   ```

3. **Calculate Total (With 10% Discount)**
   ```bash
   curl -X GET "http://localhost:8080/api/checkout/total?couponCode=SAVE10" -H "Authorization: Bearer YOUR_TOKEN_HERE"
   ```