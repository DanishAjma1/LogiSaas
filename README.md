# LogiSaaS

> A multi-tenant logistics management platform built with Spring Boot, Thymeleaf, and PostgreSQL, designed to help logistics companies manage drivers, vehicles, shipments, users, and permissions from a centralized portal.

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Thymeleaf-3.x-005F0F?style=for-the-badge" />
  <img src="https://img.shields.io/badge/PostgreSQL-16-336791?style=for-the-badge" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" />
</p>

---

# 📖 Overview

LogiSaaS is a modern **multi-tenant logistics management system** built using **Spring Boot** following enterprise architecture principles.

The goal of this project is to provide logistics companies with an isolated workspace where each organization (tenant) can securely manage its operations without sharing data with other tenants.

Each tenant receives its own portal where administrators can manage:

- Drivers
- Vehicles
- Shipments
- Employees
- Roles
- Permissions
- User Accounts
- Business Settings

The application is built with **Spring Boot**, **Spring Security**, **Thymeleaf**, and **raw HTML/CSS**, keeping the frontend lightweight while leveraging server-side rendering.

---

# ✨ Features

## Multi-Tenant Architecture

- Tenant isolation
- Tenant-aware authentication
- Tenant-specific data access
- Secure request interception
- Organization-level settings

---

## Authentication & Security

- Spring Security
- Session-based authentication
- Role-Based Access Control (RBAC)
- Granular Permission System
- Password Encryption (BCrypt)
- CSRF Protection
- Secure Session Management

---

## Driver Management

- Create drivers
- Driver profiles
- License information
- Employment status
- Contact information
- Driver availability

---

## Vehicle Management

- Register vehicles
- Vehicle categories
- Registration details
- Capacity management
- Maintenance status
- Availability tracking

---

## Shipment Management

- Shipment creation
- Shipment lifecycle
- Pickup information
- Delivery information
- Shipment status
- Assignment to drivers
- Vehicle assignment

---

## User Management

- User accounts
- Employee profiles
- Account activation
- Password management
- User dashboard

---

## Role & Permission Management

Fine-grained authorization system allowing administrators to assign permissions instead of relying only on roles.

Example permissions:

- Create Shipment
- Edit Shipment
- Delete Shipment
- View Shipments
- Create Drivers
- Manage Vehicles
- Manage Users
- Manage Roles
- View Reports
- Manage Settings

---

## Admin Portal

Tenant administrators can:

- Manage employees
- Manage permissions
- Invite users
- Manage company settings
- Configure business information

---

## Dashboard

Real-time operational dashboard displaying:

- Total Drivers
- Active Drivers
- Vehicles
- Shipments
- Pending Deliveries
- Completed Deliveries
- Recent Activities

---

## Responsive UI

Built using:

- HTML5
- CSS3
- Thymeleaf
- Responsive Layout
- Reusable Components

No frontend frameworks are used.

---

# 🏗️ Architecture

The project follows a layered architecture to ensure maintainability and scalability.

```
Presentation Layer
│
├── Controllers
│
Business Layer
│
├── Services
│
Persistence Layer
│
├── Repositories
│
Database Layer
│
└── PostgreSQL
```

The application separates responsibilities into dedicated layers:

- Controllers
- Services
- Repositories
- Entities
- DTOs
- Security
- Configuration
- Interceptors
- Exception Handling

---

# 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring MVC | Web Layer |
| Spring Security | Authentication & Authorization |
| Spring Data JPA | ORM |
| Hibernate | Persistence |
| PostgreSQL | Database |
| Thymeleaf | Server-side Rendering |
| HTML5 | Frontend |
| CSS3 | Styling |
| Maven | Dependency Management |

---

# 📁 Project Structure

```
src
│
├── main
│   ├── java
│   │
│   ├── config
│   ├── controller
│   ├── dto
│   ├── entity
│   ├── exception
│   ├── interceptor
│   ├── repository
│   ├── security
│   ├── service
│   ├── util
│   │
│   └── resources
│       ├── static
│       │   ├── css
│       │   ├── js
│       │   └── images
│       │
│       ├── templates
│       │
│       └── application.properties
│
└── test
```

---

# 🔐 Authorization Model

```
Tenant
│
├── Admin
│
├── Manager
│
├── Dispatcher
│
├── Driver
│
└── Employee
```

Permissions are assigned independently, allowing organizations to customize access control based on business requirements.

---

# 🗄 Database Design

Core entities include:

- Tenant
- User
- Role
- Permission
- Driver
- Vehicle
- Shipment
- Address
- Assignment

Relationships are designed with scalability and tenant isolation in mind.

---

# 🚀 Getting Started

## Prerequisites

Install the following:

- Java 21+
- Maven 3.9+
- PostgreSQL 16+
- Git

---

## Clone Repository

```bash
git clone https://github.com/yourusername/logisaas.git

cd logisaas
```

---

## Configure Database

Create a PostgreSQL database.

```sql
CREATE DATABASE logisaas;
```

---

## Configure Application

Update `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/logisaas
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
```

---

## Build Project

```bash
mvn clean install
```

---

## Run Application

```bash
mvn spring-boot:run
```

or

```bash
java -jar target/logisaas.jar
```

---

## Access Application

```
http://localhost:8080
```

---

# 📌 Current Development Status

The project is currently focused on building the core enterprise foundation, including:

- ✅ Multi-tenant architecture
- ✅ Authentication & authorization
- ✅ Tenant isolation
- ✅ Driver management
- ✅ Vehicle management
- ✅ Shipment management
- 🚧 Advanced permission system
- 🚧 Reporting module
- 🚧 Notification system
- 🚧 Audit logging
- 🚧 Activity history

---

# 🔮 Roadmap

Planned features include:

- REST API
- OAuth2 Login
- Email Verification
- Two-Factor Authentication (2FA)
- Driver Mobile Portal
- Customer Portal
- Shipment Tracking
- File Uploads
- Vehicle Documents
- Maintenance Scheduling
- Real-Time Notifications
- Dashboard Analytics
- Audit Logs
- Soft Deletes
- API Rate Limiting
- Docker Support
- CI/CD Pipeline
- AWS Deployment
- Redis Caching
- Elasticsearch Integration
- WebSocket Notifications

---

# 🧪 Testing

Run all tests:

```bash
mvn test
```

---

# 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create your feature branch

```bash
git checkout -b feature/new-feature
```

3. Commit your changes

```bash
git commit -m "Add new feature"
```

4. Push to your branch

```bash
git push origin feature/new-feature
```

5. Open a Pull Request

---

# 📄 License

This project is licensed under the MIT License.

---

# 💡 Vision

LogiSaaS aims to become a comprehensive Software-as-a-Service platform for logistics companies, enabling organizations of all sizes to manage their operations through a secure, scalable, and extensible multi-tenant architecture.

The long-term vision is to evolve into a complete logistics ecosystem featuring customer portals, real-time shipment tracking, analytics, billing, fleet management, mobile applications, and enterprise integrations while maintaining strong security and tenant isolation.

---

## 👨‍💻 Author

**Danish Ajmal**

Backend Developer | Java & Spring Boot Enthusiast

If you found this project helpful, consider giving it a ⭐ on GitHub.
