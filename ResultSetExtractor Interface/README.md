# ResultSetExtractor Interface Demo - Employee Management System

## College Practical Submission

**Student Name:** [Your Name]  
**Roll Number:** [Your Roll Number]  
**Subject:** [Subject Name]  
**Practical Date:** [Date]  

---

## Objective

This practical demonstrates the use of the `ResultSetExtractor` interface in Spring JDBC for database operations. The `ResultSetExtractor` is a callback interface used by `JdbcTemplate`'s query methods to process the entire `ResultSet` and return a single result object. This program implements an Employee Management System that performs CRUD operations using `ResultSetExtractor`.

### Key Concepts Demonstrated:
- Spring JDBC with `JdbcTemplate`
- `ResultSetExtractor` interface for custom result processing
- Dependency Injection using Spring XML configuration
- MySQL database integration
- Maven for project management

---

## Requirements

### Software Requirements:
1. **Java Development Kit (JDK) 17** or higher
2. **Apache Maven 3.6+** for build management
3. **MySQL Server 8.0+** for database
4. **MySQL Workbench** (optional, for database management)

### Hardware Requirements:
- Minimum 2GB RAM
- 500MB free disk space

---

## Project Structure

```
ResultSetExtractor Interface/
├── pom.xml                           # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/employee/
│       │       ├── Employee.java      # Employee entity class
│       │       ├── EmployeeDao.java   # DAO interface
│       │       ├── EmployeeDaoImpl.java # DAO implementation
│       │       └── Main.java          # Main application class
│       └── resources/
│           ├── applicationContext.xml # Spring configuration
│           └── schema.sql             # Database schema
└── target/                            # Build output directory
```

---

## Step-by-Step Setup and Execution

### Step 1: Install Prerequisites

#### 1.1 Install JDK 17
1. Download JDK 17 from Oracle's official website or Adoptium
2. Install JDK 17 on your system
3. Set `JAVA_HOME` environment variable to the JDK installation directory
4. Add `%JAVA_HOME%\bin` to your system's PATH

**Verification:**
```bash
java -version
```
Expected output: `java version "17.x.x"`

#### 1.2 Install Apache Maven
1. Download Maven from https://maven.apache.org/download.cgi
2. Extract to a directory (e.g., `C:\maven`)
3. Set `MAVEN_HOME` environment variable to the Maven directory
4. Add `%MAVEN_HOME%\bin` to your system's PATH

**Verification:**
```bash
mvn -version
```
Expected output: `Apache Maven 3.x.x`

#### 1.3 Install MySQL Server
1. Download MySQL Installer from https://dev.mysql.com/downloads/installer/
2. Run the installer and select "Developer Default" setup type
3. Follow the installation wizard
4. Set root password as "root" (or note down your chosen password)
5. Start MySQL service

**Verification:**
```bash
mysql --version
```
Expected output: `mysql  Ver 8.x.x`

---

### Step 2: Database Setup

#### 2.1 Start MySQL Service
- Open Command Prompt as Administrator
- Start MySQL service:
```bash
net start mysql
```

#### 2.2 Create Database and Tables
1. Open MySQL Command Line Client or MySQL Workbench
2. Login with root credentials (username: root, password: root)
3. Copy and paste the following SQL code to create the database:

```sql
-- Database Schema for ResultSetExtractor Demo
-- Run this script in MySQL to create the database and table

-- Create database
CREATE DATABASE IF NOT EXISTS employeedb;

-- Use the database
USE employeedb;

-- Drop table if exists (for clean setup)
DROP TABLE IF EXISTS employee;

-- Create employee table
CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);

-- Optional: Insert sample data
INSERT INTO employee (id, name, department, salary) VALUES (101, 'John Smith', 'IT', 55000.00);
INSERT INTO employee (id, name, department, salary) VALUES (102, 'Jane Doe', 'HR', 48000.00);
INSERT INTO employee (id, name, department, salary) VALUES (103, 'Bob Johnson', 'IT', 62000.00);
INSERT INTO employee (id, name, department, salary) VALUES (104, 'Alice Williams', 'HR', 51000.00);
INSERT INTO employee (id, name, department, salary) VALUES (105, 'Charlie Brown', 'IT', 58000.00);

-- Verify table creation
DESCRIBE employee;
```

#### 2.3 Verify Database Setup
```sql
USE employeedb;
SELECT * FROM employee;
```

---

### Step 3: Configure Database Connection

#### 3.1 Update Database Credentials (if needed)
- Open `src/main/resources/applicationContext.xml`
- Update the database connection properties if your MySQL credentials are different:
```xml
<property name="username" value="your_username"/>
<property name="password" value="your_password"/>
```

---

### Step 4: Build the Project

#### 4.1 Navigate to Project Directory
```bash
cd "c:\Users\Avinash\Desktop\JAVA LAbs\ResultSetExtractor Interface"
```

#### 4.2 Clean and Compile
```bash
mvn clean compile
```

#### 4.3 Package the Application
```bash
mvn package
```

**Expected Output:**
- BUILD SUCCESS message
- JAR file created in `target/` directory

---

### Step 5: Run the Application

#### 5.1 Execute the Main Class
```bash
java -cp target/classes;target/dependency/* com.example.employee.Main
```

**Note:** The classpath includes the compiled classes and Maven dependencies.

---

## Expected Output

```
============================================================
   ResultSetExtractor Interface Demo - Employee Application
============================================================

>>> Inserting Employees...
Employee inserted with ID: 101
Employee inserted with ID: 102
...

>>> Getting All Employees (using ResultSetExtractor):
--------------------------------------------------
Employee{id=101, name='John Smith', department='IT', salary=55000.0}
Employee{id=102, name='Jane Doe', department='HR', salary=48000.0}
...

>>> Getting Employee by ID = 102 (using ResultSetExtractor):
--------------------------------------------------
Found: Employee{id=102, name='Jane Doe', department='HR', salary=48000.0}

>>> Getting Employees by Department = 'IT' (using ResultSetExtractor):
--------------------------------------------------
Employee{id=101, name='John Smith', department='IT', salary=55000.0}
...

>>> Getting Total Salary by Department (using ResultSetExtractor):
--------------------------------------------------
Total Salary in IT Department: $175000.0
Total Salary in HR Department: $99000.0

>>> Updating Employee ID = 101...
--------------------------------------------------
Rows updated: 1
Updated Employee: Employee{id=101, name='John Smith', department='Management', salary=65000.0}

>>> Deleting Employee ID = 105...
--------------------------------------------------
Rows deleted: 1

>>> Final List of Employees:
--------------------------------------------------
Employee{id=101, name='John Smith', department='Management', salary=65000.0}
...
```

---

## Code Explanation

### What the Program Does:
1. **Employee.java**: Defines the Employee entity with id, name, department, and salary fields
2. **EmployeeDao.java**: Interface defining data access methods
3. **EmployeeDaoImpl.java**: Implementation using Spring JdbcTemplate and ResultSetExtractor
4. **Main.java**: Demonstrates various database operations using ResultSetExtractor
5. **applicationContext.xml**: Spring configuration for dependency injection

### ResultSetExtractor Usage:
- `getAllEmployees()`: Extracts all employees into a List
- `getEmployeeById()`: Extracts single employee or null
- `getEmployeesByDepartment()`: Filters employees by department
- `getTotalSalaryByDepartment()`: Calculates total salary for a department

---

## Troubleshooting

### Common Issues:

1. **Build Failures:**
   - Ensure JDK 17 is installed and JAVA_HOME is set
   - Run `mvn clean` before building

2. **Database Connection Errors:**
   - Verify MySQL service is running: `net start mysql`
   - Check database credentials in `applicationContext.xml`
   - Ensure database `employeedb` exists

3. **Class Not Found Errors:**
   - Ensure all dependencies are downloaded: `mvn dependency:resolve`
   - Check classpath when running the application

4. **Port Already in Use:**
   - MySQL default port is 3306; ensure no other service uses it

---

## Learning Outcomes

After completing this practical, you should be able to:
1. Understand the `ResultSetExtractor` interface and its usage
2. Configure Spring JDBC with MySQL database
3. Implement DAO pattern with Spring dependency injection
4. Perform CRUD operations using Spring JdbcTemplate
5. Use Maven for Java project management
6. Set up and configure MySQL database

---

## Submission Checklist

- [ ] JDK 17 installed and configured
- [ ] Maven installed and configured
- [ ] MySQL Server installed and running
- [ ] Database and tables created successfully
- [ ] Project builds without errors
- [ ] Application runs and produces expected output
- [ ] Screenshots of output attached
- [ ] Code understanding demonstrated

**Note:** This practical demonstrates the practical application of Spring JDBC concepts in a real-world scenario. The `ResultSetExtractor` provides more control over ResultSet processing compared to RowMapper, making it suitable for complex data extraction requirements.</content>
<parameter name="filePath">c:\Users\Avinash\Desktop\JAVA LAbs\ResultSetExtractor Interface\README.md