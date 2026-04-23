
# 🎟️ Event Booking API (Spring Boot)

## 🔗 Repository
GitHub Repository:  
https://github.com/tsola2002/Booking-API-Springboot-APP.git

---

## 📌 1. Project Description

The Event Booking API is a backend RESTful service built using Spring Boot that allows users to create events, manage seat bookings, and handle cancellations.

It provides full CRUD-like functionality for events and booking management while enforcing strict business rules such as:

- Preventing bookings for closed or full events
- Preventing duplicate bookings using email
- Automatically updating seat availability
- Validating event date and input constraints

The project is fully documented using Swagger UI and includes unit tests for business logic validation.

---

## 🛠️ 2. Technology Stack

- Java 17+
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- H2 Database (in-memory)
- Lombok
- Maven
- JUnit 5
- Mockito
- Springdoc OpenAPI (Swagger UI)

---

## 🚀 3. How to Build the Project

### 📌 Prerequisites
- Java 17+
- Maven installed
- Git installed

### 🔧 Build Steps


## ▶️ 4. How to Run the Application

### Option 1: Run using Maven
```bash
mvn spring-boot:run
```
### Option 2: Run JAR File
```bash
java -jar target/bookingapp-0.0.1-SNAPSHOT.jar
```


## 🗄️ 5. How to Access the H2 Database

Once the application is running, you can access the in-memory H2 database via the browser.

### 📌 H2 Console URL
```bash
http://localhost:8080/h2-console
```

### 🔐 Login Credentials

Use the following details:

-JDBC URL: jdbc:h2:mem:testdb
-Username: sa
-Password: (leave empty)


### 📌 Steps to Access

1. Run the Spring Boot application
2. Open your browser
3. Navigate to:
http://localhost:8080/h2-console
4. Enter the credentials above
5. Click Connect

### ⚠️ Important Notes
-Ensure the JDBC URL matches your application.yml configuration
-If you restart the application, all data will be lost (in-memory DB)
-If using Spring Security, ensure /h2-console/** is permitted


## 🧪 5. How to Run Unit Tests
### Run All Tests
```bash
mvn test
```

### Run a specific test class
```bash
mvn -Dtest=BookingServiceTest test
```

## 📘 6. How to Access Swagger-UI
Once the application is running, open your browser:

```bash
http://localhost:8080/swagger-ui/index.html
```
### 📌 Steps to test endpoints in Swagger UI:

1. Open Swagger URL above
2. Select a controller (EventController or BookingController)
3. Click on an endpoint (e.g. POST /events)
4. Click "Try it out"
5. Enter request body (JSON)
6. Click Execute
7. View response below the request section


## 📡 7. How to Test using curl commands
### 📌 Create Event
```bash
curl -X POST http://localhost:8080/events \
-H "Content-Type: application/json" \
-d '{
  "title": "Tech Conference",
  "description": "Annual Tech Event",
  "date": "2026-05-01T10:00:00",
  "venue": "Lagos",
  "totalSeats": 100
}'
```

### 📌 Get All Events
```bash
curl -X GET http://localhost:8080/events
```

### 📌 Get Event By ID
```bash
curl -X GET http://localhost:8080/events/1
```

### 📌 Book An Event Seat
```bash
curl -X POST http://localhost:8080/events/1/bookings \
-H "Content-Type: application/json" \
-d '{
  "attendeeName": "John Doe",
  "attendeeEmail": "john@email.com"
}'
```

### 📌 Get Bookings for an event
```bash
curl -X GET http://localhost:8080/events/1/bookings
```

### 📌 Cancel a Booking
```bash
curl -X DELETE http://localhost:8080/bookings/1
```

## 📌 8. Assumptions & Design Decisions
### Assumptions
- Event dates must always be in the future when created
- Each email can only book once per event
- Seat availability is managed using a simple counter (bookedSeats)
- H2 database is used for simplicity (in-memory storage)

## Design Decisions
- Service layer used to isolate business logic from controllers
- DTOs used to decouple API from entity models
- Lombok used to reduce boilerplate code
- Global exception handling implemented for clean error responses
- Constructor injection (@RequiredArgsConstructor) used for testability
- Swagger integrated for API documentation and testing
- Unit tests implemented using JUnit 5 and Mockito

## 🏁 Author

### Developed by: omatsola sobotie

GitHub: https://github.com/tsola2002
