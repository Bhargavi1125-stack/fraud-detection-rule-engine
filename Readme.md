# Fraud Detection Rule Engine

## Project Overview

Fraud Detection Rule Engine is a Spring Boot based backend system designed for fintech and e-commerce platforms to monitor transactions in real time and identify suspicious activities using configurable fraud detection rules.

The system processes transactions, evaluates multiple fraud scenarios using the Strategy Pattern, categorizes transactions as SAFE, SUSPICIOUS, or FRAUD, and stores fraud analysis results with reason codes.

---

# Business Objective

Financial platforms process thousands of transactions every day. Manual fraud detection is inefficient and cannot detect suspicious activities instantly.

This project provides an automated fraud detection engine that:

* Processes transactions through REST APIs
* Applies configurable fraud rules
* Detects suspicious transaction patterns
* Stores fraud analysis results
* Supports scalable and maintainable rule implementation

---

# Technologies Used

## Backend

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* REST APIs
* Maven

## Database

* MySQL / H2

## Tools

* Eclipse IDE
* Postman
* Swagger/OpenAPI
* Git

---

# Architecture

The application follows layered architecture:

```
Controller Layer
        |
        ↓
Service Layer
        |
        ↓
Strategy Engine
        |
        ↓
Repository Layer
        |
        ↓
Database
```

---

# Project Flow

1. Client sends transaction request.
2. TransactionController receives the request.
3. TransactionService validates and processes the transaction.
4. FraudDetectionEngine executes multiple fraud strategies.
5. Fraud rules are evaluated.
6. Fraud status is calculated.
7. Transaction and fraud result are stored.
8. Response is returned to the client.

---

# Database Design

## Transaction Table

Stores transaction details.

Fields:

* id
* transaction_id
* customer_id
* merchant_id
* amount
* currency
* country
* timestamp
* status

## FraudRule Table

Stores configurable fraud rules.

Fields:

* id
* rule_type
* threshold
* enabled
* description

## FraudResult Table

Stores fraud evaluation results.

Fields:

* id
* transaction_id
* fraud_status
* reason_code
* processed_at

---

# Fraud Detection Scenarios

## 1. High Value Transaction

Detects transactions exceeding configured amount limits.

Example:

```
Amount > 100000
```

Result:

```
HIGH_VALUE
```

---

## 2. Frequent Transaction

Detects multiple transactions from the same customer within a short time.

Example:

```
More than 5 transactions within 1 minute
```

Result:

```
FREQUENT_TRANSACTION
```

---

## 3. Geo Anomaly

Detects transactions from unexpected locations.

Example:

```
Previous Country : India

Current Country : USA
```

Result:

```
GEO_ANOMALY
```

---

## 4. Repeated Failure

Detects multiple failed transactions from the same customer.

Example:

```
3 failed transactions within 10 minutes
```

Result:

```
REPEATED_FAILURE
```

---

# Design Patterns Used

## Strategy Pattern

Fraud rules are implemented independently using different strategies.

Example:

```
FraudDetectionStrategy

        |
        |
        ├── HighValueStrategy
        |
        ├── FrequentTransactionStrategy
        |
        ├── GeoAnomalyStrategy
        |
        └── RepeatedFailureStrategy
```

Benefits:

* Easy to add new fraud rules
* Avoids large if-else conditions
* Improves maintainability

---

# Advanced Features

## Idempotency Handling

Duplicate transactions are prevented using:

* Transaction ID validation
* Unique database constraint

Same transaction request will not create duplicate records.

## Concurrency Safety

Implemented using:

* @Transactional
* Database unique constraints
* Duplicate transaction exception handling

## Performance Optimization

Implemented:

* Database indexes
* Optimized JPA queries
* Efficient repository methods

Indexes added on frequently searched fields:

* transaction_id
* customer_id
* timestamp

---

# API Endpoints

## Fraud Rule APIs

### Create Rule

```
POST /api/rules
```

### Get Rules

```
GET /api/rules
```

### Update Rule

```
PUT /api/rules/{id}
```

### Delete Rule

```
DELETE /api/rules/{id}
```

---

## Transaction APIs

### Process Transaction

```
POST /api/transactions
```

### Get Transaction

```
GET /api/transactions/{id}
```

### Get Fraud Result

```
GET /api/fraud-results/{transactionId}
```

---

# Sample Transaction Request

```json
{
 "transactionId":"TXN1001",
 "customerId":101,
 "merchantId":501,
 "amount":150000,
 "currency":"INR",
 "country":"India"
}
```

---

# Sample Response

```json
{
 "transactionId":"TXN1001",
 "fraudStatus":"SUSPICIOUS",
 "status":"SUCCESS",
 "message":"Transaction processed successfully."
}
```

---

# How to Run

1. Clone the repository.

2. Configure database properties.

3. Run Maven build:

```
mvn clean install
```

4. Start Spring Boot application.

5. Access APIs using Postman or Swagger.

---

# Future Enhancements

* Machine Learning based fraud prediction
* Kafka based real-time transaction streaming
* Redis caching
* Rule management UI
* Dashboard and analytics
