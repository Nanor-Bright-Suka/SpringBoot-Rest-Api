# 🧩 Employee Management REST API

A simple **Spring Boot REST API** built with **PostgreSQL** for managing employees.  
The API supports basic CRUD operations — Create, Read, Update, and Delete employees.

---

## 🚀 Features

- ✅ Create a new employee
- ✅ Fetch all employees or a single employee by ID
- ✅ Update employee details
- ✅ Delete an employee
- ✅ Connects to **PostgreSQL** database
- ✅ Uses **Spring Data JPA** for data access
- ✅ Proper use of **Service**, **Repository**, and **Controller** layers

---

## 🧰 Tech Stack

| Layer | Technology          |
|--------|---------------------|
| Backend Framework | Spring Boot         |
| Database | PostgreSQL          |
| ORM | Spring Data JPA (Hibernate) |
| Build Tool | Maven               |
| Language | Java                |
| API Testing | Postman             |

---
## 📋How To Run
./mvnw spring-boot:run


## 🧪 API Endpoints
| HTTP Method | Endpoint | Description |
|-------------|-----------|--------------|
| **POST**    | `/employees` | Create new employee |
| **GET**     | `/employees` | Get all employees |
| **PATCH**   | `/employees/{employeeId}` | Update employee |
| **DELETE**  | `/employees/{employeeId}` | Delete employee |

