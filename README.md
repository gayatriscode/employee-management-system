# Employee Management System (Jakarta EE / Java Servlet)

A dynamic Web Application built using **Java Servlets**, **JSP**, **JDBC**, and **MySQL** to manage employee records with full support for adding new records and searching with custom dynamic filters.

---

## 🛠️ Tech Stack & Prerequisites

* **Java Development Kit (JDK)**: 11 or higher
* **Application Server**: Apache Tomcat 9+ or Jakarta EE compatible server
* **Database**: MySQL Server 8.0+
* **Database Driver**: MySQL Connector/J
* **Connection Pooling**: HikariCP
* **Frontend**: HTML5, CSS3, JSP (JavaServer Pages)

---

## 🏗️ Architecture Overview

The application follows the classic **MVC (Model-View-Controller)** design pattern:

* **Model**: `EmployeeDTO` (Data Transfer Object) & `EmployeeDAO` (Data Access Object handling database operations).
* **View**: `index.jsp` (Add Employee form) & `viewEmployee.jsp` (Directory with dynamic filtering & search results).
* **Controller**: `EmpInsertServlet` (handles record creation) & `EmpRetrieveServlet` (handles single/multi-field filter queries).

---

## 🗄️ Database Setup

1. Open your MySQL client and create the database:
   ```sql
   CREATE DATABASE IF NOT EXISTS empproject;
   
   USE empproject;
   
   CREATE TABLE IF NOT EXISTS emp_dtls (
    emp_id INT AUTO_INCREMENT PRIMARY KEY,
    emp_name VARCHAR(100) NOT NULL,
    emp_email VARCHAR(100) UNIQUE NOT NULL,
    emp_dept VARCHAR(50) NOT NULL,
    gender VARCHAR(10) NOT NULL,
    emp_exp INT NOT NULL
   );
   
## Configuration
Ensure your HikariCP connection parameters in your database configuration file (or context initialization) match your local MySQL credentials:

* jdbcUrl=jdbc:mysql://localhost:3306/empproject?useSSL=false&allowPublicKeyRetrieval=true
* username=YOUR_MYSQL_USERNAME
* password=YOUR_MYSQL_PASSWORD
* driverClassName=com.mysql.cj.jdbc.Driver

## Features
* **Add Employee:**

Form-based entry for employee details (Name, Email, Department, Gender, Experience).

Handles server-side processing safely via EmpInsertServlet.

* **Employee Directory & Filtering:**

View all active records or filter dynamically by:

Gender (Male / Female)

Department (IT, HR, Finance, Marketing)

Experience (Minimum years)

Built-in back navigation (← Add New Employee) between views.

Graceful fallback states when no records match search parameters.

* **Performance & Stability:**

Utilizes HikariCP high-performance JDBC connection pooling.

Includes custom ServletContextListener to cleanly close database pools on Tomcat shutdown, avoiding memory leaks.

Dynamic SQL generation using parameterized PreparedStatement to prevent SQL Injection.



