
---

## 📄 `kafka-consumer/README.md`

```markdown
# Kafka Consumer Microservice

This microservice is responsible for:
- Listening to the Kafka topic (`customer-topic`).
- Transforming each message into a valid JSON document.
- Adding a `receivedAt` timestamp.
- Storing the documents in a **MongoDB** collection named `customer_data`.

---

## 🚀 How to Run

### Prerequisites
- Java 21
- Maven 3+
- Kafka broker running
- MongoDB Atlas cluster OR local MongoDB instance

### Environment Variables
```bash
KAFKA_BOOTSTRAP_SERVERS=localhost:9092
KAFKA_TOPIC=customer-topic

MONGODB_URI=mongodb://localhost:27017
MONGODB_DATABASE=customer_db
MONGODB_COLLECTION=customer_data

