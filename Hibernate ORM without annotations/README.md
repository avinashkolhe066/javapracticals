# Spring + Hibernate CRUD Application (Without Annotations)

## 📋 Practical Details

| **Field**           | **Details**                                                    |
|---------------------|----------------------------------------------------------------|
| **Subject**         | Advanced Java / Java Enterprise Edition                        |
| **Practical Title** | CRUD Operations using Spring and Hibernate (XML Configuration) |
| **Technology Used** | Java 17, Spring Framework 5.3.30, Hibernate 5.6.15, MySQL 8.0  |

---

## 📝 Aim

To implement **Create, Read, Update, Delete (CRUD)** operations on Employee data using **Spring Framework** and **Hibernate ORM** with **XML-based configuration** (without using annotations).

---

## 📖 Theory

### What is Spring Framework?
Spring is a powerful Java framework that provides comprehensive infrastructure support for developing Java applications. It handles the plumbing so you can focus on your application.

### What is Hibernate ORM?
Hibernate is an Object-Relational Mapping (ORM) tool for Java. It maps Java objects to database tables, allowing developers to work with objects instead of SQL queries.

### What is XML-Based Configuration?
Instead of using annotations like `@Entity`, `@Autowired`, etc., we configure all the beans and mappings in XML files:
- **applicationContext.xml** - Spring configuration (beans, dependencies)
- **Employee.hbm.xml** - Hibernate mapping (entity to table mapping)

---

## 📁 Project Structure

```
Hibernate ORM without annotations/
├── pom.xml                                    # Maven configuration file
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           ├── Main.java              # Main class (entry point)
│       │           ├── dao/
│       │           │   └── EmployeeDAO.java   # Data Access Object
│       │           ├── entity/
│       │           │   └── Employee.java      # Employee entity (POJO)
│       │           └── service/
│       │               └── EmployeeService.java # Service layer
│       └── resources/
│           ├── applicationContext.xml         # Spring configuration
│           └── Employee.hbm.xml               # Hibernate mapping
└── target/                                    # Compiled classes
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
-- Create the database
CREATE DATABASE IF NOT EXISTS employeedb;

-- Use the database
USE employeedb;

-- Create the employee table
CREATE TABLE IF NOT EXISTS employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL
);

-- Verify the table is created
DESCRIBE employee;

-- Optional: Check if any data exists
SELECT * FROM employee;
```

### Step 3: Verify Database Connection Settings

Open the file `src/main/resources/applicationContext.xml` and verify these settings match your MySQL installation:

```xml
<bean id="dataSource" class="org.apache.commons.dbcp2.BasicDataSource">
    <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
    <property name="url" value="jdbc:mysql://localhost:3306/employeedb"/>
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
cd "c:\Users\Avinash\Desktop\JAVA LAbs\Hibernate ORM without annotations"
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
mvn exec:java -Dexec.mainClass="com.example.Main"
```

---

## 📤 Expected Output

```
========================================
Spring + Hibernate CRUD Demo (XML Config)
========================================

>>> CREATE Operation <<<
Hibernate: 
    insert 
    into
        employee
        (name, department) 
    values
        (?, ?)
Employee created successfully: Employee [id=1, name=John Doe, department=IT]
Employee created successfully: Employee [id=2, name=Jane Smith, department=HR]
Employee created successfully: Employee [id=3, name=Bob Wilson, department=Finance]

>>> READ ALL Operation <<<
All Employees:
  Employee [id=1, name=John Doe, department=IT]
  Employee [id=2, name=Jane Smith, department=HR]
  Employee [id=3, name=Bob Wilson, department=Finance]

>>> READ BY ID Operation <<<
Employee with ID 1: Employee [id=1, name=John Doe, department=IT]

>>> UPDATE Operation <<<
Employee updated successfully: Employee [id=1, name=John Updated, department=Management]

>>> READ AFTER UPDATE <<<
Updated Employee: Employee [id=1, name=John Updated, department=Management]

>>> DELETE Operation <<<

>>> FINAL LIST <<<
Remaining Employees:
  Employee [id=1, name=John Updated, department=Management]
  Employee [id=3, name=Bob Wilson, department=Finance]

========================================
CRUD Operations Completed Successfully!
========================================
```

---

## 📂 Source Code Explanation

### 1. Employee.java (Entity Class)

**Location:** `src/main/java/com/example/entity/Employee.java`

This is a simple POJO (Plain Old Java Object) class representing an Employee.

```java
package com.example.entity;

public class Employee {
    
    private int id;
    private String name;
    private String department;
    
    // Default constructor (required by Hibernate)
    public Employee() {
    }
    
    // Parameterized constructor
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", department=" + department + "]";
    }
}
```

**Explanation:**
- Contains three fields: `id`, `name`, `department`
- Has default constructor (required by Hibernate)
- Has getters and setters for all fields
- `toString()` method for displaying employee details

---

### 2. Employee.hbm.xml (Hibernate Mapping File)

**Location:** `src/main/resources/Employee.hbm.xml`

This XML file maps the Employee Java class to the database table.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE hibernate-mapping PUBLIC
    "-//Hibernate/Hibernate Mapping DTD 3.0//EN"
    "http://www.hibernate.org/dtd/hibernate-mapping-3.0.dtd">

<hibernate-mapping>
    
    <class name="com.example.entity.Employee" table="employee">
        
        <!-- Primary Key -->
        <id name="id" column="id" type="int">
            <generator class="identity"/>
        </id>
        
        <!-- Properties -->
        <property name="name" column="name" type="string" length="100"/>
        <property name="department" column="department" type="string" length="100"/>
        
    </class>
    
</hibernate-mapping>
```

**Explanation:**
- `<class>` - Maps `Employee` class to `employee` table
- `<id>` - Maps `id` field as primary key with auto-increment
- `<property>` - Maps Java fields to table columns

---

### 3. EmployeeDAO.java (Data Access Object)

**Location:** `src/main/java/com/example/dao/EmployeeDAO.java`

This class performs the actual database operations using Hibernate.

```java
package com.example.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.example.entity.Employee;

public class EmployeeDAO {
    
    private SessionFactory sessionFactory;
    
    // Setter for dependency injection
    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    // CREATE - Save a new employee
    public void create(Employee employee) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(employee);
        tx.commit();
        session.close();
    }
    
    // READ - Get employee by ID
    public Employee read(int id) {
        Session session = sessionFactory.openSession();
        Employee employee = session.get(Employee.class, id);
        session.close();
        return employee;
    }
    
    // READ ALL - Get all employees
    public List<Employee> readAll() {
        Session session = sessionFactory.openSession();
        List<Employee> employees = session.createQuery("FROM Employee").list();
        session.close();
        return employees;
    }
    
    // UPDATE - Update an existing employee
    public void update(Employee employee) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(employee);
        tx.commit();
        session.close();
    }
    
    // DELETE - Delete an employee by ID
    public void delete(int id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        Employee employee = session.get(Employee.class, id);
        if (employee != null) {
            session.delete(employee);
        }
        tx.commit();
        session.close();
    }
}
```

**Explanation:**
- `create()` - Inserts new employee into database
- `read()` - Fetches employee by ID
- `readAll()` - Fetches all employees using HQL query
- `update()` - Updates existing employee
- `delete()` - Deletes employee by ID

---

### 4. EmployeeService.java (Service Layer)

**Location:** `src/main/java/com/example/service/EmployeeService.java`

This class acts as a bridge between the Main class and the DAO.

```java
package com.example.service;

import java.util.List;
import com.example.dao.EmployeeDAO;
import com.example.entity.Employee;

public class EmployeeService {
    
    private EmployeeDAO employeeDAO;
    
    // Setter for dependency injection
    public void setEmployeeDAO(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }
    
    public void createEmployee(Employee employee) {
        employeeDAO.create(employee);
    }
    
    public Employee getEmployeeById(int id) {
        return employeeDAO.read(id);
    }
    
    public List<Employee> getAllEmployees() {
        return employeeDAO.readAll();
    }
    
    public void updateEmployee(Employee employee) {
        employeeDAO.update(employee);
    }
    
    public void deleteEmployee(int id) {
        employeeDAO.delete(id);
    }
}
```

**Explanation:**
- Acts as business logic layer
- Delegates database operations to EmployeeDAO
- Uses setter-based dependency injection

---

### 5. applicationContext.xml (Spring Configuration)

**Location:** `src/main/resources/applicationContext.xml`

This file configures all Spring beans and dependencies.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- DataSource Configuration (MySQL Database) -->
    <bean id="dataSource" class="org.apache.commons.dbcp2.BasicDataSource">
        <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
        <property name="url" value="jdbc:mysql://localhost:3306/employeedb"/>
        <property name="username" value="root"/>
        <property name="password" value="root"/>
    </bean>

    <!-- Hibernate SessionFactory Configuration -->
    <bean id="sessionFactory" class="org.springframework.orm.hibernate5.LocalSessionFactoryBean">
        <property name="dataSource" ref="dataSource"/>
        <property name="mappingResources">
            <list>
                <value>Employee.hbm.xml</value>
            </list>
        </property>
        <property name="hibernateProperties">
            <props>
                <prop key="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</prop>
                <prop key="hibernate.hbm2ddl.auto">update</prop>
                <prop key="hibernate.show_sql">true</prop>
                <prop key="hibernate.format_sql">true</prop>
            </props>
        </property>
    </bean>

    <!-- DAO Bean -->
    <bean id="employeeDAO" class="com.example.dao.EmployeeDAO">
        <property name="sessionFactory" ref="sessionFactory"/>
    </bean>

    <!-- Service Bean -->
    <bean id="employeeService" class="com.example.service.EmployeeService">
        <property name="employeeDAO" ref="employeeDAO"/>
    </bean>

</beans>
```

**Explanation:**
- **dataSource** - MySQL database connection configuration
- **sessionFactory** - Hibernate session factory with mapping files
- **employeeDAO** - DAO bean with SessionFactory injected
- **employeeService** - Service bean with DAO injected

---

### 6. Main.java (Entry Point)

**Location:** `src/main/java/com/example/Main.java`

This is the main class that demonstrates all CRUD operations.

```java
package com.example;

import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.example.entity.Employee;
import com.example.service.EmployeeService;

public class Main {
    
    public static void main(String[] args) {
        
        // Load Spring Application Context
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get EmployeeService bean
        EmployeeService employeeService = (EmployeeService) context.getBean("employeeService");
        
        // CREATE - Add new employees
        Employee emp1 = new Employee("John Doe", "IT");
        Employee emp2 = new Employee("Jane Smith", "HR");
        employeeService.createEmployee(emp1);
        employeeService.createEmployee(emp2);
        
        // READ ALL - Get all employees
        List<Employee> employees = employeeService.getAllEmployees();
        
        // READ BY ID - Get single employee
        Employee emp = employeeService.getEmployeeById(1);
        
        // UPDATE - Modify employee
        emp.setName("John Updated");
        employeeService.updateEmployee(emp);
        
        // DELETE - Remove employee
        employeeService.deleteEmployee(2);
        
        // Close context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
```

---

## 📊 CRUD Operations Summary

| Operation | Method              | Description                    |
|-----------|---------------------|--------------------------------|
| **Create**| `createEmployee()`  | Inserts new employee record    |
| **Read**  | `getEmployeeById()` | Fetches employee by ID         |
| **Read**  | `getAllEmployees()` | Fetches all employee records   |
| **Update**| `updateEmployee()`  | Updates existing employee      |
| **Delete**| `deleteEmployee()`  | Deletes employee by ID         |

---

## 🔧 Troubleshooting

### Error: Access denied for user 'root'@'localhost'
**Solution:** Check your MySQL username and password in `applicationContext.xml`

### Error: Unknown database 'employeedb'
**Solution:** Run the MySQL commands from Step 2 to create the database

### Error: Connection refused
**Solution:** Make sure MySQL service is running

### Error: No suitable driver found
**Solution:** Run `mvn clean compile` to download dependencies

---

## ✅ Conclusion

This practical demonstrates how to implement CRUD operations using **Spring Framework** and **Hibernate ORM** with **XML-based configuration**. The application successfully:

1. Creates new employee records in the database
2. Reads employee data (single and all records)
3. Updates existing employee information
4. Deletes employee records

Using XML configuration instead of annotations provides a clear separation between Java code and configuration, making the application easier to understand and maintain.

---

## 📚 References

1. Spring Framework Documentation - https://spring.io/projects/spring-framework
2. Hibernate ORM Documentation - https://hibernate.org/orm/documentation/
3. MySQL Documentation - https://dev.mysql.com/doc/

---

*Prepared for College Practical Submission*
