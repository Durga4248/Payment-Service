
# Payment Service

Payment Service is a Spring Boot microservice that listens to order events
and processes payments asynchronously using Kafka.

---

## Tech Stack
- Java 17+
- Spring Boot
- Spring Kafka
- Apache Kafka
- Maven

---

##Responsibilities
- Consume order events
- Process payment
- Publish payment result event
- Act as a **Kafka Consumer & Producer**

---

## Kafka Details
| Item | Value |
|----|----|
| Consumes Topic | `order-created` |
| Produces Topic | `payment-result` |
| Consumer Group | `payment-group` |

