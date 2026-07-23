# Engineering Take-Home Write-up

**1. What did you ask the AI to do, and what did you write or decide yourself?**

**Answer:** I used the AI primarily as an accelerator for boilerplate generation and scaffolding. I asked it to generate the Spring Boot configuration, the Docker Compose file, the JPA/Redis repository interfaces, and the foundational structure for JUnit/Mockito tests.

I explicitly decided on the system architecture and data models myself. I chose Java 21 and Spring Boot for robust enterprise scaling, PostgreSQL for reliable relational product data, and Redis for low-latency, high-throughput cart operations. I strictly mandated that all currency math be stored and calculated as integers (cents) to avoid floating-point inaccuracies, and I architected the JWT security filter to ensure true cart isolation.

**2. Where did you override, correct, or throw away the AI’s output — and why?**

**Answer:** During the discount calculation phase, standard AI outputs often default to nested `if/else` blocks for applying coupons. I overrode this by explicitly implementing the Strategy Pattern (`DiscountStrategy`). This ensures the discount engine adheres to the Open-Closed Principle, allowing new promotional rules (like BOGO or tiered discounts) to be added without modifying the core checkout service. Furthermore, I enforced that the `userId` must be extracted exclusively from the JWT context rather than trusting a payload body, correcting a common AI oversight regarding strict resource isolation.

**3. The two or three biggest trade-offs you made, and the alternatives you considered.**

**Answer:**
* **Redis vs. PostgreSQL for Cart Storage:** I chose Redis for the cart data. Carts represent highly volatile, transient data requiring extremely low-latency read/writes. The trade-off is potential data loss during a severe crash compared to PostgreSQL. However, for a high-throughput e-commerce system, cart speed is prioritized, and PostgreSQL was reserved for durable entities like Products and Users.
* **In-Memory JWT Secret vs Vault:** For the sake of this localized take-home exercise, the JWT signing key is hardcoded in the service. In a production environment, this would be injected via environment variables managed by a secure vault (e.g., AWS Secrets Manager or HashiCorp Vault).

**4. What’s missing, or what you’d do with another day?**

**Answer:**
* **Event-Driven Checkout:** Upon finalizing a checkout, I would implement an event publisher (Kafka or RabbitMQ) to emit a `CheckoutCompletedEvent`. Downstream microservices (Inventory, Shipping, Notifications) could consume this asynchronously to handle fulfillment.
* **Database Migrations:** I relied on Hibernate's `ddl-auto` for quick schema generation. I would replace this with Flyway or Liquibase for version-controlled, production-safe database migrations.
* **Observability:** I would integrate Prometheus for metrics and an ELK stack (Elasticsearch, Logstash, Kibana) for centralized logging to monitor cart abandonment rates and track calculation latencies.