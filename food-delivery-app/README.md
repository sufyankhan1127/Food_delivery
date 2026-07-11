# 🍕 Food Express

> Enterprise-grade food delivery platform built with Spring Boot, featuring role-based access control, real-time order management, and a responsive admin dashboard.

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-6DB33F?logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-007396?logo=java)](https://openjdk.org/projects/jdk/17/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql)](https://www.postgresql.org/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?logo=thymeleaf)](https://www.thymeleaf.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Deployment](#deployment)
- [API Documentation](#api-documentation)
- [Screenshots](#screenshots)
- [Contributing](#contributing)

---

## 🎯 Overview

Food Express is a full-stack food delivery management system designed for scalability and maintainability. The platform supports multi-role authentication (Customer, Admin, Restaurant Owner, Delivery Personnel) with granular permission controls and a comprehensive order lifecycle management pipeline.

**Live Demo:** [https://food-express.onrender.com](https://food-express-qnae.onrender.com/)

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        Client Layer                        │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────┐   │
│  │   Customer  │  │    Admin    │  │  Public Portal  │   │
│  │   Portal    │  │   Dashboard │  │                 │   │
│  └─────────────┘  └─────────────┘  └─────────────────┘   │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                     Presentation Layer                      │
│              Thymeleaf + Bootstrap 5 + Spring Security       │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                      Service Layer                          │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────┐   │
│  │   User      │  │  Restaurant │  │     Order       │   │
│  │   Service   │  │   Service   │  │    Service      │   │
│  └─────────────┘  └─────────────┘  └─────────────────┘   │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────┐   │
│  │    Cart     │  │  Custom     │  │   Menu Item     │   │
│  │   Service   │  │UserDetails  │  │    Service      │   │
│  └─────────────┘  └─────────────┘  └─────────────────┘   │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                     Data Access Layer                       │
│              Spring Data JPA + Hibernate ORM               │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────┐   │
│  │   User      │  │  Restaurant │  │     Order       │   │
│  │ Repository  │  │ Repository  │  │   Repository    │   │
│  └─────────────┘  └─────────────┘  └─────────────────┘   │
│  ┌─────────────┐  ┌─────────────┐                          │
│  │  Menu Item  │  │  Order Item │                          │
│  │ Repository  │  │ Repository  │                          │
│  └─────────────┘  └─────────────┘                          │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                      Database Layer                         │
│                    PostgreSQL 16 (Neon)                   │
└─────────────────────────────────────────────────────────────┘
```

### Design Patterns Implemented

- **MVC Architecture** — Clean separation of concerns
- **Repository Pattern** — Abstracted data access with Spring Data JPA
- **Service Layer Pattern** — Business logic encapsulation
- **DTO Pattern** — Data transfer between layers
- **Builder Pattern** — Object construction via Lombok
- **Session-based Cart** — In-memory shopping cart with server-side state

---

## ✨ Features

### Customer Portal
- 🔐 Secure registration & authentication with BCrypt encryption
- 🏪 Browse restaurants with cuisine-based filtering
- 📋 View detailed menus with category organization
- 🛒 Session-persistent shopping cart (add, update, remove items)
- 💳 Checkout flow with delivery address & order notes
- 📦 Real-time order tracking (Pending → Confirmed → Preparing → Out for Delivery → Delivered)
- 📜 Complete order history with itemized receipts

### Admin Dashboard
- 📊 Analytics overview with restaurant & order counts
- 🏪 Full CRUD operations for restaurant management
- 🍽️ Menu item management per restaurant
- 📦 Order lifecycle management with status updates
- 🔒 Role-based access control (RBAC)

### Security Features
- Spring Security 6 with method-level security
- BCrypt password hashing (strength 10)
- CSRF protection for state-changing operations
- Session invalidation on logout
- Role-based route guards

---

## 🛠️ Technology Stack

| Layer | Technology | Purpose |
|-------|-----------|---------|
| **Backend Framework** | Spring Boot 3.4.1 | Application foundation |
| **Language** | Java 17 (LTS) | Type-safe, performant code |
| **Template Engine** | Thymeleaf 3.1 | Server-side rendering |
| **Security** | Spring Security 6 | Authentication & authorization |
| **Data Access** | Spring Data JPA | Repository abstraction |
| **ORM** | Hibernate 6.6 | Object-relational mapping |
| **Database** | PostgreSQL 16 | Production-grade persistence |
| **Build Tool** | Maven 3.9 | Dependency & build management |
| **Frontend** | Bootstrap 5.3 | Responsive UI components |
| **Icons** | Bootstrap Icons | Scalable vector icons |
| **Deployment** | Render + Docker | Cloud-native containerization |
| **Database Hosting** | Neon | Serverless PostgreSQL |

### Development Tools
- **Lombok** — Boilerplate code reduction
- **Spring Boot DevTools** — Hot reload during development
- **Hibernate Validator** — Bean validation (JSR-380)

---

## 🚀 Getting Started

### Prerequisites

| Requirement | Version | Installation |
|-------------|---------|-------------|
| Java JDK | 17+ | [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/) |
| Maven | 3.8+ | [Apache Maven](https://maven.apache.org/download.cgi) |
| PostgreSQL | 14+ | [PostgreSQL](https://www.postgresql.org/download/) |
| Git | 2.30+ | [Git SCM](https://git-scm.com/downloads) |

### Local Development Setup

```bash
# 1. Clone the repository
git clone https://github.com/sufyankhan1127/Food_delivery.git
cd Food_delivery/food-delivery-app

# 2. Configure local database
cp src/main/resources/application.properties src/main/resources/application-local.properties
# Edit application-local.properties with your PostgreSQL credentials

# 3. Build the application
mvn clean package -DskipTests

# 4. Run with local profile
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

### Database Schema Initialization

```sql
-- Create database
CREATE DATABASE food_delivery_db;

-- Tables are auto-generated by Hibernate (ddl-auto=update)
-- For production, use Flyway or Liquibase for migrations
```

---

## ⚙️ Configuration

### Environment Variables

| Variable | Required | Description | Example |
|----------|----------|-------------|---------|
| `SPRING_PROFILES_ACTIVE` | ✅ | Active Spring profile | `prod` |
| `DB_URL` | ✅ | JDBC connection string | `jdbc:postgresql://host:5432/db?sslmode=require` |
| `DB_USER` | ✅ | Database username | `neondb_owner` |
| `DB_PASSWORD` | ✅ | Database password | `••••••••` |
| `PORT` | ⚪ | Server port (Render injects) | `8080` |

### Profile-Specific Configurations

| Profile | File | Use Case |
|---------|------|----------|
| `default` | `application.properties` | Development with local MySQL |
| `prod` | `application-prod.properties` | Production with PostgreSQL |
| `local` | `application-local.properties` | Custom local overrides |

---

## 🌐 Deployment

### Render (Production)

The application is containerized with Docker and deployed on Render's cloud platform.

```dockerfile
# Multi-stage build for optimized image size
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY .. .
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Deployment Pipeline:**
1. Push to `main` branch triggers auto-deploy
2. Render builds Docker image from `Dockerfile`
3. Container starts with injected environment variables
4. Hibernate auto-creates/updates database schema

### Health Check Endpoint

```bash
GET /api/test
# Response: {"status": "API is working"}
```

---

## 📡 API Documentation

### Public Endpoints

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| `GET` | `/` | Home page | None |
| `GET` | `/restaurants` | List all restaurants | None |
| `GET` | `/restaurants/{id}` | Restaurant detail & menu | None |
| `GET` | `/register` | Registration form | None |
| `POST` | `/register` | Create account | None |
| `GET` | `/login` | Login form | None |

### Authenticated Endpoints

| Method | Endpoint | Description | Role |
|--------|----------|-------------|------|
| `GET` | `/cart` | View shopping cart | CUSTOMER |
| `POST` | `/cart/add` | Add item to cart | CUSTOMER |
| `POST` | `/cart/update` | Update item quantity | CUSTOMER |
| `POST` | `/cart/remove` | Remove item from cart | CUSTOMER |
| `GET` | `/checkout` | Checkout page | CUSTOMER |
| `POST` | `/checkout` | Place order | CUSTOMER |
| `GET` | `/orders` | Order history | CUSTOMER |
| `GET` | `/orders/{id}` | Order detail | CUSTOMER |

### Admin Endpoints

| Method | Endpoint | Description | Role |
|--------|----------|-------------|------|
| `GET` | `/admin` | Dashboard | ADMIN |
| `GET` | `/admin/restaurants` | Manage restaurants | ADMIN |
| `GET` | `/admin/restaurants/new` | Add restaurant form | ADMIN |
| `POST` | `/admin/restaurants` | Create restaurant | ADMIN |
| `GET` | `/admin/restaurants/{id}/edit` | Edit restaurant | ADMIN |
| `POST` | `/admin/restaurants/{id}` | Update restaurant | ADMIN |
| `POST` | `/admin/restaurants/{id}/delete` | Delete restaurant | ADMIN |
| `GET` | `/admin/restaurants/{id}/menu` | Manage menu | ADMIN |
| `POST` | `/admin/restaurants/{id}/menu` | Add menu item | ADMIN |
| `GET` | `/admin/orders` | Manage orders | ADMIN |
| `POST` | `/admin/orders/{id}/status` | Update order status | ADMIN |

---

## 🔒 Security Considerations

- All passwords hashed with **BCrypt** (adaptive one-way function)
- CSRF tokens validated on all mutating requests
- Session IDs regenerated on authentication
- SQL injection prevention via parameterized queries (JPA)
- XSS protection via Thymeleaf auto-escaping
- Secure session cookies (`HttpOnly`, `Secure` in production)

---

## 🗺️ Roadmap

- [ ] **Payment Integration** — Stripe/PayPal checkout
- [ ] **Email Notifications** — Order confirmations via JavaMail + SendGrid
- [ ] **Real-time Tracking** — WebSocket-based delivery tracking
- [ ] **Image Upload** — AWS S3 integration for restaurant/menu images
- [ ] **Mobile API** — REST endpoints for React Native/Android app
- [ ] **Caching Layer** — Redis integration for session & query caching
- [ ] **Monitoring** — Spring Boot Actuator + Prometheus metrics

---

## 🤝 Contributing

Contributions are welcome! Please follow the [Conventional Commits](https://www.conventionalcommits.org/) specification.

```bash
# Fork and clone
git clone https://github.com/your-username/Food_delivery.git

# Create feature branch
git checkout -b feat/your-feature-name

# Commit with conventional format
git commit -m "feat: add restaurant search by location"

# Push and create PR
git push origin feat/your-feature-name
```

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Sufyan Khan**

- GitHub: [@sufyankhan1127](https://github.com/sufyankhan1127)
- LinkedIn: [Mohd Sufyan Khan](https://www.linkedin.com/in/mohd-sufyan-khan-1127sk/)

---

<p align="center">
  <sub>Built with ❤️ using Spring Boot, Thymeleaf, and PostgreSQL</sub>
</p>
