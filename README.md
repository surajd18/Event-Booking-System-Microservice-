# 🎟️ Event Booking & Ticketing Platform  

A scalable **microservices-based application** built with **Spring Boot**, enabling users to browse events, book tickets, and securely process payments. The platform is designed with authentication, role-based access control, and robust exception handling.  

---

## 🚀 Features  
- **User Authentication & Authorization** with JWT  
- **Event Management** – create, update, view events  
- **Booking Service** – seat availability check, booking lifecycle (`PENDING → CONFIRMED → CANCELLED`)  
- **Payment Service** – mock payment gateway integration  
- **Notification Service** – send booking confirmation/cancellation alerts (extendable via Kafka/RabbitMQ)  
- **Microservices Architecture** – independent services with Spring Cloud OpenFeign  
- **Service Discovery & Gateway** – Eureka & API Gateway for load balancing and routing  
- **Database** – MySQL for persistent storage, Redis for caching  
- **Exception Handling** – custom exceptions for payment failures, seat unavailability, and service downtime  

---

## 🏗️ Microservices  
1. **User Service** – handles registration, login, role-based access  
2. **Event Service** – manages events, seat availability, reserve/release seats  
3. **Booking Service** – manages booking lifecycle, integrates with Event & Payment services  
4. **Payment Service** – processes payments (mock gateway)  
5. **Notification Service** – sends email/notification for bookings  

---

## 🛠️ Tech Stack  
- **Backend:** Spring Boot, Spring Cloud (Eureka, Gateway, Config Server)  
- **Security:** Spring Security + JWT  
- **Database:** MySQL, Redis  
- **Messaging (optional):** Kafka / RabbitMQ  
- **DevOps:** Docker, AWS EC2  
- **Tools:** Swagger (API docs), JUnit, Postman  

---

## ⚙️ Architecture Diagram  

```
   [Client / Frontend]
            |
      [API Gateway]
            |
   ------------------------
   |    |     |     |     |
 [User][Event][Booking][Payment][Notification]
   |      |      |       |          |
 MySQL   MySQL  MySQL   MySQL    Kafka/Redis
```

---

## 📌 API Examples  

### Booking Service  
- **POST /bookings** → Create a booking  
- **GET /bookings/{id}** → Get booking details  
- **DELETE /bookings/{id}** → Cancel booking  

### Event Service  
- **GET /events/{id}/availability?seats=2** → Check seat availability  
- **POST /events/{id}/reserve?seats=2** → Reserve seats  
- **POST /events/{id}/release?seats=2** → Release seats  

### Payment Service  
- **POST /payments** → Process payment  
- **GET /payments/{id}** → Get payment status  

---

## 🧪 Exception Handling  
- `SeatNotAvailableException` → thrown when requested seats are unavailable  
- `PaymentFailedException` → thrown when payment fails  
- `BookingNotFoundException` → thrown when booking doesn’t exist  
- Global exception handler returns **structured error responses**  

---

## 🚀 Deployment  
- Containerized with **Docker**  
- Deployed on **AWS EC2**  
- CI/CD pipelines with **Jenkins** (optional)  

---

## 📂 How to Run Locally  

1. Clone the repository  
   ```bash
   git clone https://github.com/yourusername/event-booking-platform.git
   cd event-booking-platform
   ```

2. Start individual services  
   ```bash
   mvn spring-boot:run
   ```

3. Access services via API Gateway (default port `8080`)  

---

## ✨ Future Enhancements  
- Integrate real **Stripe/Razorpay payment gateway**  
- Add **seat map & dynamic pricing**  
- Use **Kafka for async notifications**  
- Add **React.js frontend**  

---

## 👨‍💻 Author  
**Suraj Divate**  
- LinkedIn: [linkedin.com/in/suraj-divate-013a36246](https://www.linkedin.com/in/suraj-divate-013a36246)  
- GitHub: [github.com/surajd18](https://github.com/surajd18)  
