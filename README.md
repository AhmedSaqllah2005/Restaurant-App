# 🍽️ Restaurant Management System

A desktop application built with **JavaFX** for managing restaurant operations — orders, tables, menu, bills, and reports — developed across **5 progressive versions** showcasing real growth in software engineering skills.

---

## 📸 Overview

This system allows restaurant staff to:
- Log in securely and manage user accounts
- Handle table reservations and availability
- Manage the menu (add, edit, delete items)
- Create and track customer orders
- Generate bills and view reports
- Manage restaurant dashboard in real time

---

## 🚀 Version Evolution

### v1 — Foundation
- Built core UI with JavaFX and FXML
- Implemented Login, SignUp, Dashboard, Menu, Orders, Tables screens
- Data stored in **text files** (`.txt`) using `BufferedReader` / `BufferedWriter`
- Password hashing using **MD5 encryption**

### v2 — Refactor & Lambda
- Migrated file handling to support multiple entities: users, tables, menu, orders
- Replaced verbose anonymous classes with **Lambda Expressions**
- Used Java Streams (`filter`, `map`, `collect`) for cleaner data processing
- Improved code readability and maintainability

### v3 — Database Migration
- Replaced text file storage with **MySQL Database**
- Designed relational schema for users, tables, menu items, and orders
- Integrated **JDBC** for database connectivity

### v4 — Security Fix
- Identified and fixed **SQL Injection vulnerability**
- Replaced raw string queries with **Prepared Statements**
  ```java
  // Before (vulnerable)
  "SELECT * FROM users WHERE email = '" + email + "'"
  
  // After (secure)
  PreparedStatement ps = conn.prepareStatement(
      "SELECT * FROM users WHERE email = ?");
  ps.setString(1, email);
  ```

### v5 — Multithreading
- Added **Java Threads** for background operations
- Used `Platform.runLater()` to update UI safely from background threads
- Prevents UI freezing during database queries

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Java | Core language |
| JavaFX | UI framework |
| FXML | UI layout files |
| MySQL | Database (v3+) |
| JDBC | Database connectivity |
| MD5 | Password hashing |
| Prepared Statements | SQL injection prevention |
| Java Threads | Background processing |
| Lambda Expressions | Cleaner functional code |

---

## 📁 Project Structure

```
Restaurant-App/
├── src1/   → v1: Text file storage + Core UI
├── src2/   → v2: Lambda expressions + Streams
├── scr3/   → v3: MySQL Database migration
├── src4/   → v4: SQL Injection fix (Prepared Statements)
└── src5/   → v5: Multithreading support
```

---

## ⚙️ How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/AhmedSaqllah2005/Restaurant-App.git
   ```

2. **Open in NetBeans or IntelliJ IDEA**

3. **For v3, v4, v5** — Set up MySQL database and update connection settings in the DB config file

4. **Run** `ActiveOne.java` as the main entry point

---

## 👨‍💻 Developer

**Ahmed M N Saqallah**  
Software Development Student @ IUG  
Full-Stack Developer | Java · JavaFX · PHP · MySQL

[![GitHub](https://img.shields.io/badge/GitHub-AhmedSaqllah2005-black?logo=github)](https://github.com/AhmedSaqllah2005)
