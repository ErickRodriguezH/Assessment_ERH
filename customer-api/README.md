# Customer API Microservice

This microservice is responsible for:
- Querying customer and address data from **Snowflake** (using paginated SQL queries).
- Exposing REST endpoints to fetch customer information.
- Sending selected customer data (by ID) to an **Apache Kafka topic**.

---

## 🚀 How to Run

### Prerequisites
- Java 21
- Maven 3+
- Kafka broker running locally or accessible remotely
- Snowflake account with sample data (`SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL`)

### Environment Variables
# Customer API Microservice

This microservice is responsible for:
- Querying customer and address data from **Snowflake** (using paginated SQL queries).
- Exposing REST endpoints to fetch customer information.
- Sending selected customer data (by ID) to an **Apache Kafka topic**.

---

## 🚀 How to Run

### Prerequisites
- Java 21
- Maven 3+
- Kafka broker running locally or accessible remotely
- Snowflake account with sample data (`SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL`)

### Environment Variables
Create an `.env` file or export the following variables:


