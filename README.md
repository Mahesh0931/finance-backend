# 💰 Finance Data Processing and Access Control Backend

## 📌 Project Description
This project is a backend system for a finance dashboard that manages financial records and provides summary analytics based on user roles.

It demonstrates backend development concepts such as API design, data modeling, business logic, and role-based access control using Spring Boot and MySQL.

---

## ⚙️ Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok

---

## 🚀 Features

### 🔐 User & Role Management
- Roles: VIEWER, ANALYST, ADMIN
- Role-based access control implemented
- Restricted actions based on roles

### 💳 Financial Records
- Create, Read, Update, Delete (CRUD)
- Fields:
  - Amount
  - Type (INCOME / EXPENSE)
  - Category
  - Date
  - Notes

### 📊 Dashboard APIs
- Total Income
- Total Expense
- Net Balance
- Category-wise summary
- Monthly summary

### 🔍 Filtering
- Filter records by:
  - Type
  - Category
  - Date

### ⚠️ Validation & Error Handling
- Input validation using annotations
- Global exception handling implemented

---

## 📡 API Endpoints

### 🔹 Financial Records
- POST /api/records → Create record
- GET /api/records/all → Get all records
- PUT /api/records/{id} → Update record
- DELETE /api/records/{id} → Delete record
- GET /api/records/filter → Filter records

### 🔹 Dashboard
- GET /dashboard/summary
- GET /dashboard/category
- GET /dashboard/monthly

---

## 🔐 Role Access

| Role    | Permissions |
|---------|------------|
| VIEWER  | View dashboard only |
| ANALYST | View records + analytics |
| ADMIN   | Full access (CRUD + dashboard) |

---

## ▶️ How to Run

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Run the Spring Boot application
4. Use Postman to test APIs

---

## 📌 Assumptions
- Role is passed via request header
- No authentication (simplified for assignment)
- Date format: YYYY-MM-DD

---

## 🎯 Conclusion
This project demonstrates a structured backend system with role-based access control, financial data management, and dashboard analytics.

It focuses on clean architecture, maintainable code, and practical backend design.
