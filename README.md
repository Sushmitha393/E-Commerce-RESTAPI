# 🛒 E-Commerce REST API

### Microservices-Based Backend Application | Java | Spring Boot

A modular E-Commerce backend application developed using **Java, Spring Boot, and Microservices Architecture**. The project consists of independently developed services for managing users, products, orders, and brands, with inter-service communication using Spring Cloud OpenFeign.

The application focuses on modular backend development, RESTful API design, service integration, and maintainable software architecture.

---

## 🏗️ Architecture Overview

The application follows a microservices architecture, where each service is responsible for a specific business functionality.

```text
                 🛒 E-COMMERCE APPLICATION
                           |
          +----------------+----------------+
          |                |                |
     USER SERVICE     PRODUCT SERVICE   ORDER SERVICE
                           |
                      BRAND SERVICE
                           |
                  OPENFEIGN COMMUNICATION
```

## 📦 Microservices

| Microservice | Responsibility |
|---|---|
| 👤 User Service | Manages user-related operations |
| 📦 Product Service | Handles product management and CRUD operations |
| 🧾 Order Service | Manages order-related operations |
| 🏷️ Brand Service | Handles brand management and related operations |

Each microservice is developed as an independent Spring Boot application.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Architecture | Microservices |
| ORM Framework | Hibernate |
| Data Access | Spring Data JPA |
| Database | MySQL |
| Service Communication | Spring Cloud OpenFeign |
| API Documentation | Swagger / OpenAPI |
| Build Tool | Maven |
| IDE | Spring Tool Suite (STS) |
| Image Management | Cloudinary |
| Version Control | Git & GitHub |

## ✨ Key Features

- 🏗️ Microservices-based application architecture.
- 🔄 RESTful API development using Spring Boot.
- ➕ CRUD operations across application services.
- 🔗 Inter-service communication using Spring Cloud OpenFeign.
- 🏷️ Product and Brand service integration.
- 🗄️ Database persistence using Spring Data JPA and Hibernate.
- 📑 API documentation and testing using Swagger UI.
- ☁️ Cloudinary integration for image management.
- ⚙️ Independent development and execution of microservices.

## 📁 Project Structure

```text
E-Commerce-RESTAPI/
│
├── RAPI_01_UserService/
│
├── RAPI_02_ProductService/
│
├── RAPI_03_OrderService/
│
├── RAPI_04_BrandService/
│
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java JDK
- MySQL Server
- Apache Maven
- Spring Tool Suite (STS) / IntelliJ IDEA
- Git

### Clone the Repository

```bash
git clone https://github.com/Sushmitha393/E-Commerce-RESTAPI.git
```

### Run the Application

1. Clone the repository.
2. Open it in Spring Tool Suite or your preferred IDE.
3. Import each microservice as an individual Maven project.
4. Configure the required application properties and external services.
5. Start each microservice independently.
6. Explore and test the APIs using Swagger UI.

## 🔗 Inter-Service Communication

Spring Cloud OpenFeign is used to establish communication between microservices.

For example, the **Product Service communicates with the Brand Service** to validate brand information during product creation.

This enables communication between related services while maintaining their independence.

## 📑 API Documentation & Testing

Swagger UI is used to explore, document, and test REST API endpoints.

Access Swagger UI after starting the respective microservice:

```text
http://localhost:PORT/swagger-ui/index.html
```

Replace `PORT` with the configured port of the respective service.

## 👩‍💻 Author

**Sushmitha**

- 💼 LinkedIn: [Connect with me](https://www.linkedin.com/in/sushmitha-aml/)
- 🐙 GitHub: [Sushmitha393](https://github.com/Sushmitha393)

---

⭐ If you find this project interesting, consider giving the repository a star!
