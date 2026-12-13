# 💰 Finance Data Processing Backend

## 📌 Overview
This project is a backend system for managing financial records with role-based access control and dashboard analytics.

It demonstrates backend development skills including API design, data modeling, business logic implementation, and access control.

---

## 🚀 Features

### 👤 User Management
- Create and manage users
- Assign roles (ADMIN, ANALYST, VIEWER)
- Manage user status

### 💰 Financial Records
- Create financial records (income/expense)
- View all records
- Delete records
- Store details like amount, category, date, and notes

### 📊 Dashboard APIs
- Total Income
- Total Expense
- Net Balance
- Category-wise summary

### 🔐 Role-Based Access Control
- **ADMIN** → Full access (create, delete, view)
- **ANALYST** → View + analytics
- **VIEWER** → View only

### ✅ Validation & Error Handling
- Input validation using annotations
- Proper error messages for invalid input
- Access denied handling

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok

---

## 📡 API Endpoints

### 👤 Users
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/users | Create user |
| GET | /api/users | Get all users |

---

### 💰 Records
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/records | Create record |
| GET | /api/records | Get all records |
| DELETE | /api/records/{id} | Delete record |

---

### 📊 Dashboard
| Method | Endpoint | Description |
|--------|---------|------------|
| GET | /api/records/summary | Get total income, expense, balance |
| GET | /api/records/category-summary | Get category-wise totals |

---

## 🔑 Role Access

| Role | Permissions |
|------|------------|
| ADMIN | Full access |
| ANALYST | View + summary |
| VIEWER | View only |

---

## ⚙️ How to Run

1. Clone the repository
2. Open project in IDE (Eclipse / IntelliJ)
3. Setup MySQL database:
   ```sql
   CREATE DATABASE finance_db;
4. Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=yourpassword

5. Run the Spring Boot application

🧠 Assumptions
Role is passed via request header (for simplicity)
Basic validation is implemented
Simplified access control instead of full authentication
Focus is on backend logic and architecture

📌 Notes

This project focuses on backend engineering concepts such as:

Clean architecture
API design
Data processing
Access control logic

Frontend is not included as the assignment focuses on backend development.

📸 Testing

All APIs are tested using Postman:

Record creation
Role-based restrictions
Dashboard analytics
🙌 Conclusion

This project demonstrates a structured approach to backend development with clean design, logical implementation, and proper handling of real-world scenarios.


---

# 🚀 AFTER THIS

## 1️⃣ Save file → `README.md`

## 2️⃣ Push to GitHub

```bash
git add .
git commit -m "Added README"
git push


## Project Documentation

## Contributions
Contributions and suggestions are welcome.
   
