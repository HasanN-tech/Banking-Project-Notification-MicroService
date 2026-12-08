# Banking-Project-Notification-MicroService

## 📌 Project Overview

Notification Microservice is an important component of an **Enterprise Banking Management Platform** developed using Spring Boot and Microservices Architecture.

It is responsible for handling customer notifications related to banking activities such as account creation, money deposits, withdrawals, fund transfers, loan approvals, loan rejections, and transaction updates.

The service uses Apache Kafka for asynchronous event-driven communication, allowing other microservices to publish business events without directly depending on the Notification Service.

It follows a layered architecture with Spring Boot, Spring Data JPA, database integration, Kafka consumers, RESTful APIs, DTOs, and centralized exception handling.

## 🚀 Features

- Consume banking events from Kafka topics.
- Process transaction-related notifications.
- Handle account creation notifications.
- Send deposit and withdrawal notifications.
- Send fund transfer notifications.
- Handle loan approval and rejection notifications.
- Support email notifications.
- Maintain notification delivery status.
- Store notification history.
- Handle notification processing failures.
- Centralized exception handling.
- Standardized API responses.
- Asynchronous notification processing.
- Integration with multiple banking microservices.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL / MongoDB | Data Storage |
| Apache Kafka | Event-Driven Communication |
| Spring Kafka | Kafka Integration |
| Spring Boot Starter Mail | Email Notifications |
| Maven | Build and Dependency Management |
| REST API | Service Communication |
| Lombok | Boilerplate Code Reduction |
| Postman | API Testing |
| Git & GitHub | Version Control |

## 🏗️ Project Architecture

The application follows a layered architecture with Kafka-based asynchronous communication.

```text
       Banking Microservices
                |
                v
          Kafka Producer
                |
                v
           Kafka Topics
                |
                v
       Notification Service
                |
                v
          Kafka Consumer
                |
                v
       Notification Processing
                |
          -------------
          |           |
          v           v
       Email       Database
       Service    Notification
                  History
```

## 📂 Package Structure

```text
com.hasan
    |
    |-- controller
    |-- DTO
    |-- entity
    |-- repository
    |-- service
    |-- service.impl
    |-- exception
    |-- config
    |-- consumer
    |-- producer
    |-- NotificationServiceApplication.java
```

*Note: Adjust the package structure according to your actual implementation.*

## 📨 Apache Kafka Integration

Apache Kafka is used to receive banking-related events from other microservices and process notifications asynchronously.

### Event Flow

```text
Transaction Service
        |
        v
    Kafka Topic
        |
        v
Notification Service
        |
        v
   Kafka Consumer
        |
        v
 Notification Handler
        |
        v
   Email Notification
```

### Supported Banking Events

- ACCOUNT_CREATED
- MONEY_DEPOSITED
- MONEY_WITHDRAWN
- MONEY_TRANSFERRED
- LOAN_APPROVED
- LOAN_REJECTED
- TRANSACTION_SUCCESSFUL
- TRANSACTION_FAILED

*The actual events depend on the Kafka topics and event types implemented in the project.*

## 📧 Email Notification

The service can use Spring Boot Mail integration to send email notifications to customers.

Example notifications:

- Welcome email after account creation.
- Deposit confirmation.
- Withdrawal confirmation.
- Fund transfer confirmation.
- Loan approval notification.
- Loan rejection notification.

## 🗄️ Database Configuration

Configure the database according to your implementation.

Example MySQL configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/notification_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Note:** If your service uses MongoDB instead, configure `spring.data.mongodb.uri` and remove the MySQL/JPA configuration.

## ⚙️ Prerequisites

Before running the application, ensure the following are installed:

- JDK 17 or above
- Maven
- MySQL / MongoDB
- Apache Kafka
- IntelliJ IDEA / Eclipse
- Postman (for API testing)

## ▶️ How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to the Project Directory

```bash
cd Banking-Project-Notification-MicroService
```

### Step 3: Configure Database Credentials

Update your database connection details in `application.properties`.

### Step 4: Configure Kafka

Ensure Kafka is running and update the bootstrap server configuration.

```properties
spring.kafka.bootstrap-servers=localhost:9092
```

### Step 5: Configure Email Properties

If email notifications are enabled, configure your SMTP settings and credentials securely.

### Step 6: Build the Application

```bash
mvn clean install
```

### Step 7: Run the Application

```bash
mvn spring-boot:run
```

The Notification Microservice will start on the configured application port.

## 🔗 API Functionalities

Depending on the implemented controllers, the service may expose:

| HTTP Method | Functionality |
|---|---|
| GET | Get Notification By ID |
| GET | Get All Notifications |
| GET | Get Notifications By Customer ID |
| GET | Get Notification History |
| GET | Get Notifications By Status |
| POST | Send Notification |
| PUT | Update Notification Status |

*Note: Update these endpoints according to your actual controller mappings.*

## 🧪 Testing Scenarios

- Consume account creation events from Kafka.
- Process deposit and withdrawal events.
- Process fund transfer notifications.
- Handle loan approval and rejection events.
- Verify email delivery.
- Verify notification history.
- Handle invalid Kafka messages.
- Test notification processing failures.
- Verify consumer behavior when Kafka is unavailable.

## ⚠️ Exception Handling

The application implements exception handling to manage notification-related errors consistently.

Examples:

- NotificationNotFoundException
- NotificationProcessingException
- InvalidNotificationException
- ResourceNotFoundException
- GlobalExceptionHandler

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing microservices using Spring Boot.
- Implementing Kafka consumers and event-driven communication.
- Integrating multiple banking microservices.
- Implementing asynchronous notification processing.
- Working with database persistence.
- Implementing email notifications.
- Handling notification processing failures.
- Implementing centralized exception handling.
- Understanding loosely coupled microservice architecture.
- Managing source code using Git and GitHub.

## 👨‍💻 Developer

**Mohd Hasan**

Java Backend Developer | Spring Boot | Microservices | MySQL | MongoDB | Apache Kafka

GitHub: [Your GitHub Profile](https://github.com/)

---

⭐ If you find this project useful, feel free to star the repository!
