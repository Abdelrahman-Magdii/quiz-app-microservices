# 📘 Quiz App Microservices

This project is a **Quiz Application built using Spring Boot Microservices architecture**.
It demonstrates **Service Discovery, API Gateway routing, Inter-service Communication, and Database Integration**.

---

## 🏗️ Architecture Overview

The system is composed of the following microservices:

1. **Eureka Server (`eurekaserver`)**

   * Acts as a **service registry**.
   * All other services (Quiz Service, Question Service, API Gateway) register here.
   * Enables **service discovery** and **load balancing**.

2. **API Gateway (`api-gateway`)**

   * Built with **Spring Cloud Gateway**.
   * Routes client requests to the correct microservices.
   * Provides a single entry point for all APIs.
   * Supports **dynamic routing** with Eureka.
   * Can be extended with **rate limiting, authentication, and monitoring**.

3. **Question Service (`question-services`)**

   * Manages **questions** in the quiz system.
   * Exposes REST APIs for CRUD operations on questions.
   * Uses **PostgreSQL** as the database.
   * Registered with Eureka for discovery.
   * Communicates with Quiz Service via **OpenFeign** client.

4. **Quiz Service (`quiz-service`)**

   * Manages **quizzes** and their association with questions.
   * Calls Question Service using **Feign clients**.
   * Uses **PostgreSQL** as the database.
   * Handles quiz creation, fetching, and participation logic.

---

## 🔑 Features

* ✅ **Microservices Architecture** – loosely coupled services.
* ✅ **Service Discovery** – with **Eureka Server**.
* ✅ **API Gateway** – single entry point for routing requests.
* ✅ **Inter-service Communication** – via **OpenFeign**.
* ✅ **Database Integration** – PostgreSQL for persistence.
* ✅ **Spring Boot Actuator** – monitoring & health checks.
* ✅ **Lombok** – reduces boilerplate code.
* ✅ **Scalable & Extensible** – more services (e.g., User Service, Leaderboard) can be added.

---

## ⚙️ Tech Stack

* **Java 17**
* **Spring Boot 3.5.5**
* **Spring Cloud 2025.0.0 / 2023.0.3**
* **Spring Cloud Gateway**
* **Netflix Eureka** (Service Discovery)
* **OpenFeign** (Inter-service Communication)
* **PostgreSQL** (Database)
* **Lombok** (Code Simplification)
* **Maven** (Build Tool)

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-repo/quiz-app-microservices.git
cd quiz-app-microservices
```

### 2️⃣ Start Services in Order

1. Start **Eureka Server**

   ```bash
   cd eurekaserver
   mvn spring-boot:run
   ```

   Access Dashboard → [http://localhost:8761](http://localhost:8761)

2. Start **API Gateway**

   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

3. Start **Question Service**

   ```bash
   cd question-services
   mvn spring-boot:run
   ```

4. Start **Quiz Service**

   ```bash
   cd quiz-service
   mvn spring-boot:run
   ```

---

## 📡 API Endpoints (Example)

Through API Gateway (`http://localhost:8080`):

* `GET /quiz/{id}` → Get quiz by ID
* `POST /quiz` → Create quiz
* `GET /question/{id}` → Get question by ID
* `POST /question` → Add question

---

## 🛠️ Future Improvements

* 🔐 Add **Authentication & Authorization** with JWT.
* 📈 Integrate with **Grafana / Prometheus** for monitoring.
* 🐳 Add **Docker & Kubernetes** support for deployment.
