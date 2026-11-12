# ☕ Java JDBC – Database Connectivity

## 📌 Project Overview

This project demonstrates how to connect a Java application with a relational database using **JDBC (Java Database Connectivity)**.

JDBC is a Java API that allows Java applications to communicate with databases, execute SQL queries, and manage database operations.

The project helps beginners understand how Java interacts with databases using JDBC.

## 🎯 Project Objectives

- Understand JDBC fundamentals.
- Establish a connection between Java and a database.
- Execute SQL queries using Java.
- Perform database operations.
- Understand database connectivity and exception handling.

## ✨ Key Concepts

- JDBC Driver
- Database Connection
- DriverManager
- Connection Interface
- Statement and PreparedStatement
- ResultSet
- SQL Queries
- Exception Handling

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| JDBC | Database connectivity |
| SQL | Database queries |
| MySQL (if used) | Relational database |
| IntelliJ IDEA / Eclipse | Development environment |

## ⚙️ JDBC Working Process

1. Import JDBC packages.
2. Load or register the JDBC driver, if required.
3. Establish a database connection.
4. Create a Statement or PreparedStatement.
5. Execute SQL queries.
6. Process the query results using ResultSet.
7. Close database resources.

## 💻 Basic JDBC Example

```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String username = "root";
        String password = "your_password";

        try {
            Connection connection =
                DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully!");

            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

## 🚀 How to Run the Project

### Prerequisites

- Java JDK installed.
- An IDE such as IntelliJ IDEA or Eclipse.
- MySQL installed, if the project uses MySQL.
- MySQL JDBC driver available in the project.

### Step 1: Clone the Repository

```bash
git clone https://github.com/Hanamanthkuri/JDBC.git
```

### Step 2: Open the Project

Open the downloaded project in IntelliJ IDEA or Eclipse.

### Step 3: Configure Database

If using MySQL, create your database and configure the correct database URL, username, and password in your Java code.

### Step 4: Add JDBC Driver

Make sure the appropriate JDBC driver is available in your project dependencies.

### Step 5: Run the Application

Run the Java main class from your IDE.

## 📚 Learning Outcomes

- Understanding Java database connectivity.
- Connecting Java applications to relational databases.
- Writing and executing SQL queries.
- Working with JDBC interfaces and classes.
- Handling database exceptions.

## 🔮 Future Enhancements

- Implement complete CRUD operations.
- Use PreparedStatement for safer SQL queries.
- Add input validation.
- Improve exception handling.
- Integrate JDBC with a graphical user interface.

## 👨‍💻 Author

**Hanamanth Kuri**

GitHub: https://github.com/Hanamanthkuri

## ⭐ Support

If you find this project useful, consider giving the repository a star!

---

**Built with Java and JDBC ☕**
