# 🛒 E-Commerce REST API

### Microservices-Based Backend Application | Java | Spring Boot | MySQL

A modular E-Commerce backend application developed using **Java, Spring Boot, and Microservices Architecture**.

The application consists of five independent microservices responsible for managing users, products, orders, brands, and categories. It uses **Spring Cloud OpenFeign** for inter-service communication and **Cloudinary** for image management.

The project demonstrates RESTful API development, microservices integration, database persistence, and modular backend architecture.

---

## 🏗️ Architecture Overview

The application follows a microservices architecture, where each service handles a specific business responsibility and operates independently.

```text
                  🛒 E-COMMERCE APPLICATION
                            |
       +--------------------+--------------------+
       |                    |                    |
  USER SERVICE         ORDER SERVICE       PRODUCT SERVICE
                                                  |
                                      +-----------+-----------+
                                      |                       |
                                 BRAND SERVICE          CATEGORY SERVICE
                                      |                       |
                                      +-----------+-----------+
                                                  |
                                      OPENFEIGN COMMUNICATION
```

## 📦 Microservices

| Microservice | Responsibility |
|---|---|
| 👤 User Service | Manages user-related operations and CRUD functionality |
| 📦 Product Service | Handles product management and CRUD operations |
| 🧾 Order Service | Manages order-related operations |
| 🏷️ Brand Service | Handles brand management and image operations |
| 🗂️ Category Service | Manages product categories, category details, and image operations |

Each microservice is developed as an independent Spring Boot application with its own responsibilities and configuration.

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
| Object Mapping | ModelMapper |
| Version Control | Git & GitHub |

## ✨ Key Features

- 🏗️ Microservices-based backend architecture.
- 🔄 RESTful API development using Spring Boot.
- ➕ CRUD operations across application services.
- 🔗 Inter-service communication using Spring Cloud OpenFeign.
- 🏷️ Product and Brand service integration.
- 🗂️ Product and Category service integration.
- 🔍 Brand and Category validation during product creation.
- 🔄 Product management with associated Brand and Category IDs.
- ☁️ Cloudinary integration for Brand and Category image uploads and management.
- 🗄️ Database persistence using Spring Data JPA and Hibernate.
- 📑 API documentation and testing using Swagger UI.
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
├── RAPI_05_CategoryService/
│
└── README.md
```

## 🔗 Inter-Service Communication

Spring Cloud OpenFeign is used to enable communication between independent microservices.

Examples:

- **Product Service → Brand Service:** Retrieves and validates brand information.
- **Product Service → Category Service:** Retrieves and validates category information.

The Product Service maintains Brand ID and Category ID references while communicating with the respective services for validation.

This approach supports service independence while enabling integration between related business functionalities.

## ☁️ Image Management

Cloudinary is integrated with the Brand Service and Category Service for image management.

Key operations include:

- Uploading images to Cloudinary.
- Storing image URLs and public IDs.
- Retrieving image information.
- Replacing existing images.
- Deleting images from Cloudinary.

## 📑 API Documentation & Testing

Swagger UI / OpenAPI is used to explore, document, and test REST API endpoints.

After starting a microservice, access its Swagger UI using:

```text
http://localhost:PORT/swagger-ui/index.html
```

Replace `PORT` with the configured port of the respective microservice.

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
4. Configure the required application properties and external service credentials.
5. Start each microservice independently.
6. Access Swagger UI to explore and test the APIs.

## 👩‍💻 Author

**Sushmitha**

- 💼 LinkedIn: [Connect with me](https://www.linkedin.com/in/sushmitha-aml/)
- 🐙 GitHub: [Sushmitha393](https://github.com/Sushmitha393)

---

⭐ If you find this project interesting, consider giving the repository a star!
