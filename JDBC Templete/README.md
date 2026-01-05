# Spring JDBC Template Employee Application

## 📋 Practical Details

| **Field**           | **Details**                                                    |
|---------------------|----------------------------------------------------------------|
| **Subject**         | Advanced Java / Java Enterprise Edition                        |
| **Practical Title** | CRUD Operations using Spring JdbcTemplate with PreparedStatement |
| **Technology Used** | Java 17, Spring Framework 5.3.30, MySQL 8.0                     |

---

## 📝 Aim

To implement **Create, Read, Update, Delete (CRUD)** operations on Employee data using **Spring Framework's JdbcTemplate** with **PreparedStatement** for secure database interactions.

---

## 📖 Theory

### What is Spring Framework?
Spring is a powerful Java framework that provides comprehensive infrastructure support for developing Java applications. It handles the plumbing so you can focus on your application.

### What is JdbcTemplate?
JdbcTemplate is Spring's JDBC abstraction layer that eliminates the need for boilerplate JDBC code. It handles connection management, exception translation, and resource cleanup automatically.

### What is PreparedStatement?
PreparedStatement is a feature of JDBC that allows you to execute parameterized SQL queries. It prevents SQL injection attacks and improves performance by pre-compiling SQL statements.

### Why Use PreparedStatement?
- **Security**: Prevents SQL injection attacks
- **Performance**: Pre-compiled statements execute faster
- **Type Safety**: Automatic type conversion
- **Readability**: Cleaner code with parameter placeholders

---

## 📁 Project Structure

```
JDBC Templete/
├── pom.xml                                    # Maven configuration file
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── employee/
│       │               ├── Main.java          # Main class (entry point)
│       │               ├── dao/
│       │               │   ├── EmployeeDao.java     # DAO interface
│       │               │   └── EmployeeDaoImpl.java # DAO implementation
│       │               └── model/
│       │                   └── Employee.java        # Employee model
│       └── resources/
│           ├── applicationContext.xml        # Spring configuration
│           └── schema.sql                    # Database schema
└── target/                                   # Compiled classes
```

---

## 🛠️ Prerequisites

Before running this project, ensure you have:

1. **Java JDK 17** or higher installed
2. **Apache Maven** installed
3. **MySQL Server 8.0** installed and running
4. **MySQL Workbench** (optional, for GUI)

---

## 🗄️ MySQL Database Setup

### Step 1: Open MySQL Command Line

Open **Command Prompt** and login to MySQL:
```
mysql -u root -p
```
Enter your password when prompted.

### Step 2: Create Database and Table

Copy and paste the following SQL commands **exactly**:

```sql
-- Database Setup Script for Employee Application
-- Run this script in MySQL to create the database and table

-- Create Database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Use the database
USE employee_db;

-- Drop existing table if exists
DROP TABLE IF EXISTS employee;

-- Create Employee Table
CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Optional: Insert sample data
-- INSERT INTO employee (name, department, salary, email) VALUES
-- ('Sample Employee', 'Sample Dept', 50000.00, 'sample@company.com');

-- Verify table structure
DESCRIBE employee;
```

### Step 3: Verify Database Connection Settings

Open the file `src/main/resources/applicationContext.xml` and verify these settings match your MySQL installation:

```xml
<bean id="dataSource" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
    <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
    <property name="url" value="jdbc:mysql://localhost:3306/employee_db"/>
    <property name="username" value="root"/>
    <property name="password" value="root"/>
</bean>
```

> ⚠️ **Important:** If your MySQL password is different from `root`, change the password value in the above configuration.

---

## 🚀 Steps to Run the Project

### Step 1: Open Terminal/Command Prompt

Navigate to the project folder:
```
cd "c:\Users\Avinash\Desktop\JAVA LAbs\JDBC Templete"
```

### Step 2: Clean and Compile the Project

```
mvn clean compile
```

This command will:
- Download all required dependencies
- Compile the Java source files

### Step 3: Run the Application

```
mvn exec:java -Dexec.mainClass="com.example.employee.Main"
```

---

## 📤 Expected Output

```
============================================================
  Spring JdbcTemplate - PreparedStatement Demo
  Employee Application
============================================================

--- INSERT Operation (PreparedStatementSetter) ---
Inserted 4 employees

--- INSERT with Generated Key (PreparedStatementCreator) ---
Inserted employee with generated ID: 5

--- SELECT All Employees ---
Employee [ID=1, Name=John Doe, Department=IT, Salary=75000.0, Email=john.doe@company.com]
Employee [ID=2, Name=Jane Smith, Department=HR, Salary=65000.0, Email=jane.smith@company.com]
Employee [ID=3, Name=Mike Johnson, Department=IT, Salary=80000.0, Email=mike.j@company.com]
Employee [ID=4, Name=Sarah Wilson, Department=Finance, Salary=70000.0, Email=sarah.w@company.com]
Employee [ID=5, Name=Alex Brown, Department=Marketing, Salary=72000.0, Email=alex.b@company.com]

--- SELECT Employee by ID ---
Found: Employee [ID=1, Name=John Doe, Department=IT, Salary=75000.0, Email=john.doe@company.com]

--- SELECT Employees by Department (PreparedStatementSetter) ---
IT Department Employees:
  Employee [ID=1, Name=John Doe, Department=IT, Salary=75000.0, Email=john.doe@company.com]
  Employee [ID=3, Name=Mike Johnson, Department=IT, Salary=80000.0, Email=mike.j@company.com]

--- UPDATE Operation ---
Updated 1 employee(s)
After Update: Employee [ID=1, Name=John Doe, Department=Senior IT, Salary=85000.0, Email=john.doe@company.com]

--- UPDATE Salary (PreparedStatementSetter) ---
Salary updated for 1 employee(s)
After Salary Update: Employee [ID=2, Name=Jane Smith, Department=HR, Salary=70000.0, Email=jane.smith@company.com]

--- COUNT Employees ---
Total employees in database: 5

--- BATCH INSERT (BatchPreparedStatementSetter) ---
Batch inserted 3 employees
Batch results: [1, 1, 1]

--- All Employees After Batch Insert ---
Employee [ID=1, Name=John Doe, Department=Senior IT, Salary=85000.0, Email=john.doe@company.com]
Employee [ID=2, Name=Jane Smith, Department=HR, Salary=70000.0, Email=jane.smith@company.com]
Employee [ID=3, Name=Mike Johnson, Department=IT, Salary=80000.0, Email=mike.j@company.com]
Employee [ID=4, Name=Sarah Wilson, Department=Finance, Salary=70000.0, Email=sarah.w@company.com]
Employee [ID=5, Name=Alex Brown, Department=Marketing, Salary=72000.0, Email=alex.b@company.com]
Employee [ID=6, Name=Tom Harris, Department=Sales, Salary=68000.0, Email=tom.h@company.com]
Employee [ID=7, Name=Lisa Davis, Department=IT, Salary=77000.0, Email=lisa.d@company.com]
Employee [ID=8, Name=Chris Lee, Department=HR, Salary=62000.0, Email=chris.l@company.com]

--- DELETE Operation ---
Deleted 1 employee(s) with ID: 5

--- Final Employee Count ---
Total employees remaining: 7

============================================================
  Demo Completed Successfully!
============================================================
```

---

## 📂 Source Code Explanation

### 1. Employee.java (Model Class)

**Location:** `src/main/java/com/example/employee/model/Employee.java`

This is a simple POJO (Plain Old Java Object) class representing an Employee.

```java
package com.example.employee.model;

public class Employee {
    
    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;
    
    // Constructors, getters, setters, and toString()
}
```

**Explanation:**
- Contains fields: `id`, `name`, `department`, `salary`, `email`
- Has default and parameterized constructors
- Includes getters and setters for all fields
- `toString()` method for displaying employee details

### 2. EmployeeDao.java (DAO Interface)

**Location:** `src/main/java/com/example/employee/dao/EmployeeDao.java`

This interface defines the contract for database operations.

```java
public interface EmployeeDao {
    int insertEmployee(Employee employee);
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByDepartment(String department);
    int updateEmployee(Employee employee);
    int deleteEmployee(int id);
    int getEmployeeCount();
}
```

**Explanation:**
- Defines CRUD operations
- Uses Spring's JdbcTemplate internally
- Provides abstraction layer between business logic and data access

### 3. EmployeeDaoImpl.java (DAO Implementation)

**Location:** `src/main/java/com/example/employee/dao/EmployeeDaoImpl.java`

This class implements the DAO interface using JdbcTemplate and PreparedStatement.

```java
public class EmployeeDaoImpl implements EmployeeDao {
    
    private JdbcTemplate jdbcTemplate;
    
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    // RowMapper implementation
    private RowMapper<Employee> employeeRowMapper = new RowMapper<Employee>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee employee = new Employee();
            employee.setId(rs.getInt("id"));
            employee.setName(rs.getString("name"));
            // ... other mappings
            return employee;
        }
    };
    
    // INSERT using PreparedStatementSetter
    @Override
    public int insertEmployee(Employee employee) {
        String sql = "INSERT INTO employee (name, department, salary, email) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, new PreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps) throws SQLException {
                ps.setString(1, employee.getName());
                ps.setString(2, employee.getDepartment());
                ps.setDouble(3, employee.getSalary());
                ps.setString(4, employee.getEmail());
            }
        });
    }
    
    // Other CRUD methods...
}
```

**Explanation:**
- Uses `PreparedStatementSetter` for parameter binding
- Uses `PreparedStatementCreator` for generated keys
- Uses `BatchPreparedStatementSetter` for batch operations
- Implements `RowMapper` for result set mapping

### 4. applicationContext.xml (Spring Configuration)

**Location:** `src/main/resources/applicationContext.xml`

This file configures all Spring beans.

```xml
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- DataSource Configuration -->
    <bean id="dataSource" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
        <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
        <property name="url" value="jdbc:mysql://localhost:3306/employee_db"/>
        <property name="username" value="root"/>
        <property name="password" value="root"/>
    </bean>

    <!-- JdbcTemplate Bean -->
    <bean id="jdbcTemplate" class="org.springframework.jdbc.core.JdbcTemplate">
        <property name="dataSource" ref="dataSource"/>
    </bean>

    <!-- Employee DAO Bean -->
    <bean id="employeeDao" class="com.example.employee.dao.EmployeeDaoImpl">
        <property name="jdbcTemplate" ref="jdbcTemplate"/>
    </bean>

</beans>
```

**Explanation:**
- **dataSource** - MySQL database connection configuration
- **jdbcTemplate** - JdbcTemplate bean with DataSource injection
- **employeeDao** - DAO implementation with JdbcTemplate injection

### 5. Main.java (Entry Point)

**Location:** `src/main/java/com/example/employee/Main.java`

This is the main class that demonstrates all PreparedStatement operations.

```java
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        EmployeeDaoImpl employeeDao = (EmployeeDaoImpl) context.getBean("employeeDao");
        
        // INSERT operations
        Employee emp1 = new Employee("John Doe", "IT", 75000.00, "john.doe@company.com");
        employeeDao.insertEmployee(emp1);
        
        // SELECT operations
        List<Employee> employees = employeeDao.getAllEmployees();
        
        // UPDATE operations
        emp1.setSalary(85000.00);
        employeeDao.updateEmployee(emp1);
        
        // DELETE operations
        employeeDao.deleteEmployee(5);
        
        // Close context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
```

---

## 📊 CRUD Operations Summary

| Operation | Method | Description |
|-----------|--------|-------------|
| **Create** | `insertEmployee()` | Inserts new employee record |
| **Read** | `getEmployeeById()` | Fetches employee by ID |
| **Read** | `getAllEmployees()` | Fetches all employee records |
| **Read** | `getEmployeesByDepartment()` | Fetches employees by department |
| **Update** | `updateEmployee()` | Updates existing employee |
| **Delete** | `deleteEmployee()` | Deletes employee by ID |
| **Count** | `getEmployeeCount()` | Returns total employee count |

---

## 🔧 Troubleshooting

### Error: Access denied for user 'root'@'localhost'
**Solution:** Check your MySQL username and password in `applicationContext.xml`

### Error: Unknown database 'employee_db'
**Solution:** Run the SQL commands from Step 2 to create the database

### Error: Connection refused
**Solution:** Make sure MySQL service is running

### Error: No suitable driver found
**Solution:** Run `mvn clean compile` to download dependencies

### Error: Duplicate entry for email
**Solution:** Email field is UNIQUE, use different email addresses

---

## ✅ Conclusion

This practical demonstrates how to implement CRUD operations using **Spring JdbcTemplate** with **PreparedStatement** for secure database interactions. The application successfully:

1. Creates new employee records using PreparedStatementSetter
2. Reads employee data with RowMapper
3. Updates existing employee information
4. Deletes employee records
5. Performs batch operations
6. Demonstrates different PreparedStatement approaches

Using PreparedStatement ensures **security against SQL injection** and **improved performance** through pre-compiled statements.

---

## 📚 References

1. Spring Framework Documentation - https://spring.io/projects/spring-framework
2. Spring JDBC Documentation - https://docs.spring.io/spring-framework/docs/current/reference/html/data-access.html
3. MySQL Documentation - https://dev.mysql.com/doc/

---

*Prepared for College Practical Submission*</content>
<parameter name="filePath">c:\Users\Avinash\Desktop\JAVA LAbs\JDBC Templete\README.md