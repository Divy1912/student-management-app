# 🎓 Student Management App

A RESTful API built with **Spring Boot**, **Spring Data JPA**, and **MySQL**.

---

## 📁 Project Structure

```
student-management-app/
├── pom.xml                          → Dependencies (like package.json)
└── src/main/
    ├── java/com/student/
    │   ├── StudentManagementApplication.java   → Main entry point
    │   ├── model/
    │   │   └── Student.java                   → Database table definition
    │   ├── repository/
    │   │   └── StudentRepository.java          → Database queries
    │   ├── service/
    │   │   └── StudentService.java             → Business logic
    │   ├── controller/
    │   │   └── StudentController.java          → API endpoints
    │   └── exception/
    │       ├── StudentNotFoundException.java   → Custom error
    │       └── GlobalExceptionHandler.java     → Handles all errors
    └── resources/
        └── application.properties             → DB config
```

---

## ⚙️ Setup Instructions

### 1. Prerequisites
- Java 17+
- Maven
- MySQL installed and running

### 2. Create the Database
Open MySQL and run:
```sql
CREATE DATABASE student_db;
```

### 3. Configure DB Password
Open `src/main/resources/application.properties` and update:
```
spring.datasource.password=your_actual_mysql_password
```

### 4. Run the App
```bash
mvn spring-boot:run
```
App will start on: `http://localhost:8080`

---

## 📡 API Endpoints (Test with Postman)

| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| POST | /api/students | Add new student |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |
| GET | /api/students/department/{dept} | Get by department |
| GET | /api/students/search?name=John | Search by name |
| GET | /api/students/count | Total student count |

---

## 📝 Sample JSON (for POST / PUT)

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "Computer Science",
  "age": 20
}
```

---

## ✅ Features
- 10+ RESTful API endpoints
- Layered Architecture: Controller → Service → Repository
- MySQL with JPA/Hibernate
- Global Exception Handling
- Input Validation (@NotBlank, @Email, @Min, @Max)
- Clean JSON responses
