# Spring + Hibernate CRUD Application (XML Configuration with Annotations)

A complete **CRUD (Create, Read, Update, Delete)** application using **Spring Framework** for Dependency Injection and **Hibernate ORM** for Object-Relational Mapping. This project demonstrates how to perform database operations on an Employee table using Java-based Spring configuration with Hibernate annotations.

---

## 📋 Table of Contents

1. [Project Description](#-project-description)
2. [Technologies Used](#-technologies-used)
3. [Project Structure](#-project-structure)
4. [Database Setup](#-database-setup-mysql)
5. [Configuration Details](#-configuration-details)
6. [How to Run the Application](#-how-to-run-the-application)
7. [Sample Output](#-sample-output)
8. [Common Errors & Solutions](#-common-errors--solutions)
9. [Conclusion](#-conclusion)

---

## 📖 Project Description

### What is CRUD?

**CRUD** stands for the four basic database operations:

| Operation | SQL Command | Description |
|-----------|-------------|-------------|
| **C**reate | `INSERT` | Add new records to database |
| **R**ead | `SELECT` | Retrieve records from database |
| **U**pdate | `UPDATE` | Modify existing records |
| **D**elete | `DELETE` | Remove records from database |

### What This Application Does

This application performs CRUD operations on an **Employee** table with the following fields:
- `id` - Employee ID (Auto-generated)
- `name` - Employee Name
- `department` - Employee Department

### Why Spring Framework?

- **Dependency Injection (DI)**: Spring manages object creation and dependencies automatically
- **Transaction Management**: Spring handles database transactions using `@Transactional`
- **Loose Coupling**: Components are loosely coupled, making code maintainable and testable

### Why Hibernate ORM?

- **Object-Relational Mapping**: Maps Java objects to database tables automatically
- **No SQL Required**: Write Java code instead of SQL queries
- **Database Independence**: Works with any database (MySQL, PostgreSQL, Oracle, etc.)
- **Automatic Table Creation**: Hibernate can create/update tables automatically

### Configuration Approach

This project uses:
- **Java-based Configuration** (`@Configuration` class) instead of XML
- **Hibernate Annotations** (`@Entity`, `@Table`, `@Id`, `@Column`) for entity mapping
- **Spring Annotations** (`@Repository`, `@Service`, `@Autowired`, `@Transactional`)

---

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java (JDK)** | 17+ | Programming Language |
| **Spring Framework** | 6.1.3 | Dependency Injection & Transaction Management |
| **Hibernate ORM** | 6.4.1 | Object-Relational Mapping |
| **MySQL** | 8.0+ | Relational Database |
| **Maven** | 3.8+ | Build Tool & Dependency Management |
| **Eclipse IDE** | 2023+ | Integrated Development Environment |

### Required Dependencies (pom.xml)

```xml
<!-- Spring Context -->
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
    <version>6.1.3</version>
</dependency>

<!-- Spring ORM -->
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-orm</artifactId>
    <version>6.1.3</version>
</dependency>

<!-- Hibernate Core -->
<dependency>
    <groupId>org.hibernate.orm</groupId>
    <artifactId>hibernate-core</artifactId>
    <version>6.4.1.Final</version>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.2.0</version>
</dependency>

<!-- Jakarta Persistence API -->
<dependency>
    <groupId>jakarta.persistence</groupId>
    <artifactId>jakarta.persistence-api</artifactId>
    <version>3.1.0</version>
</dependency>
```

---

## 📁 Project Structure

```
spring-hibernate-crud/
│
├── pom.xml                          # Maven configuration file
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           │
│       │           ├── Main.java              # Main class (Entry Point)
│       │           │
│       │           ├── config/
│       │           │   └── AppConfig.java     # Spring Configuration
│       │           │
│       │           ├── entity/
│       │           │   └── Employee.java      # Entity Class (POJO)
│       │           │
│       │           ├── dao/
│       │           │   └── EmployeeDAO.java   # Data Access Object
│       │           │
│       │           └── service/
│       │               └── EmployeeService.java  # Service Layer
│       │
│       └── resources/
│           └── database-setup.sql            # SQL setup script
│
└── target/                          # Compiled classes (auto-generated)
```

### Purpose of Each File

| File | Layer | Purpose |
|------|-------|---------|
| **Main.java** | Application | Entry point - Tests all CRUD operations |
| **AppConfig.java** | Configuration | Spring beans, DataSource, SessionFactory, TransactionManager |
| **Employee.java** | Entity | POJO class mapped to `employee` table using annotations |
| **EmployeeDAO.java** | DAO | Database operations using Hibernate Session |
| **EmployeeService.java** | Service | Business logic with transaction management |

---

## 💾 Database Setup (MySQL)

### Step 1: Open MySQL Command Line or MySQL Workbench

### Step 2: Run the following SQL commands

```sql
-- Create the database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Select the database
USE employee_db;

-- Create the employee table (Optional - Hibernate creates it automatically)
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100)
);

-- Verify table creation
DESCRIBE employee;
```

### Step 3: Verify Database Connection Settings

Make sure these values match your MySQL setup in `AppConfig.java`:

| Property | Value |
|----------|-------|
| URL | `jdbc:mysql://localhost:3306/employee_db` |
| Username | `root` |
| Password | `root` (change to your password) |
| Driver | `com.mysql.cj.jdbc.Driver` |

> **Note:** MySQL 8.0+ uses `com.mysql.cj.jdbc.Driver`. Older versions use `com.mysql.jdbc.Driver`.

---

## ⚙ Configuration Details

### AppConfig.java - Spring Java Configuration

This class replaces the traditional `applicationContext.xml` file.

```java
@Configuration                    // Marks this as a Spring configuration class
@EnableTransactionManagement      // Enables @Transactional support
@ComponentScan(basePackages = "com.example")  // Scans for Spring components
public class AppConfig {
    // Configuration code here
}
```

### Key Configuration Beans

#### 1. DataSource Bean (Database Connection)

```java
@Bean
public DataSource dataSource() {
    DriverManagerDataSource dataSource = new DriverManagerDataSource();
    dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
    dataSource.setUrl("jdbc:mysql://localhost:3306/employee_db");
    dataSource.setUsername("root");
    dataSource.setPassword("root");
    return dataSource;
}
```

**Purpose:** Creates database connection pool for MySQL.

#### 2. SessionFactory Bean (Hibernate Session Management)

```java
@Bean
public LocalSessionFactoryBean sessionFactory() {
    LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
    sessionFactory.setDataSource(dataSource());
    sessionFactory.setPackagesToScan("com.example.entity");
    sessionFactory.setHibernateProperties(hibernateProperties());
    return sessionFactory;
}
```

**Purpose:** Manages Hibernate sessions and entity scanning.

#### 3. Hibernate Properties

```java
private Properties hibernateProperties() {
    Properties properties = new Properties();
    properties.put("hibernate.show_sql", "true");       // Print SQL queries
    properties.put("hibernate.format_sql", "true");     // Format SQL nicely
    properties.put("hibernate.hbm2ddl.auto", "create"); // Auto create tables
    return properties;
}
```

| Property | Value | Description |
|----------|-------|-------------|
| `hibernate.show_sql` | `true` | Prints SQL queries in console |
| `hibernate.format_sql` | `true` | Formats SQL for readability |
| `hibernate.hbm2ddl.auto` | `create` | Creates tables on startup |

> **hbm2ddl.auto Options:**
> - `create` - Drops and creates table every time
> - `update` - Updates table structure (recommended for development)
> - `validate` - Only validates, no changes
> - `none` - No automatic schema management

#### 4. TransactionManager Bean

```java
@Bean
public HibernateTransactionManager transactionManager() {
    HibernateTransactionManager txManager = new HibernateTransactionManager();
    txManager.setSessionFactory(sessionFactory().getObject());
    return txManager;
}
```

**Purpose:** Manages database transactions with `@Transactional` annotation.

---

## ▶ How to Run the Application

### Method 1: Using Eclipse IDE

1. **Import the Project:**
   - Open Eclipse IDE
   - Go to `File` → `Import` → `Maven` → `Existing Maven Projects`
   - Browse to the project folder and click `Finish`

2. **Update Maven Dependencies:**
   - Right-click on project → `Maven` → `Update Project`
   - Check "Force Update of Snapshots/Releases"
   - Click `OK`

3. **Start MySQL Server:**
   - Make sure MySQL is running on port `3306`
   - Verify database `employee_db` exists

4. **Run the Application:**
   - Right-click on `Main.java`
   - Select `Run As` → `Java Application`

### Method 2: Using Command Line (Maven)

#### Step 1: Open Terminal/Command Prompt

Navigate to the project folder:

```bash
cd path/to/spring-hibernate-crud
```

#### Step 2: Clean and Build the Project

```bash
mvn clean install
```

This command:
- Cleans previous builds (`clean`)
- Downloads dependencies
- Compiles the code
- Runs tests
- Creates JAR file (`install`)

#### Step 3: Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.example.Main"
```

Or simply:

```bash
mvn exec:java
```

(Since `mainClass` is configured in `pom.xml`)

### Required JAR Files (if not using Maven)

If running without Maven, add these JARs to classpath:

1. `spring-context-6.1.3.jar`
2. `spring-orm-6.1.3.jar`
3. `spring-core-6.1.3.jar`
4. `spring-beans-6.1.3.jar`
5. `spring-tx-6.1.3.jar`
6. `spring-jdbc-6.1.3.jar`
7. `hibernate-core-6.4.1.Final.jar`
8. `mysql-connector-j-8.2.0.jar`
9. `jakarta.persistence-api-3.1.0.jar`

---

## 📺 Sample Output

When you run the application successfully, you will see:

```
===== SPRING HIBERNATE CRUD OPERATIONS =====

--- CREATE Operation ---
Employee created: Employee [id=1, name=Rahul Kumar, department=IT]
Employee created: Employee [id=2, name=Priya Sharma, department=HR]
Employee created: Employee [id=3, name=Amit Singh, department=Finance]

--- READ ALL Operation ---
All Employees:
  Employee [id=1, name=Rahul Kumar, department=IT]
  Employee [id=2, name=Priya Sharma, department=HR]
  Employee [id=3, name=Amit Singh, department=Finance]

--- READ by ID Operation ---
Employee with ID 1: Employee [id=1, name=Rahul Kumar, department=IT]

--- UPDATE Operation ---
Employee updated: Employee [id=1, name=Rahul Kumar Updated, department=Development]
Updated Employee: Employee [id=1, name=Rahul Kumar Updated, department=Development]

--- DELETE Operation ---
Employee deleted with id: 3

--- Employees after DELETE ---
  Employee [id=1, name=Rahul Kumar Updated, department=Development]
  Employee [id=2, name=Priya Sharma, department=HR]

===== CRUD OPERATIONS COMPLETED =====
```

### Database Changes After Execution

After running the application, your `employee` table will contain:

```sql
mysql> SELECT * FROM employee;
+----+----------------------+-------------+
| id | name                 | department  |
+----+----------------------+-------------+
|  1 | Rahul Kumar Updated  | Development |
|  2 | Priya Sharma         | HR          |
+----+----------------------+-------------+
2 rows in set (0.00 sec)
```

> **Note:** Employee with ID 3 (Amit Singh) was deleted during the DELETE operation.

---

## ❌ Common Errors & Solutions

### 1. MySQL Connection Error

**Error:**
```
Communications link failure
java.net.ConnectException: Connection refused
```

**Solution:**
- Make sure MySQL server is running
- Check if port `3306` is correct
- Verify username and password in `AppConfig.java`

```bash
# Start MySQL service (Windows)
net start mysql

# Check MySQL status
mysql -u root -p
```

---

### 2. Hibernate Dialect Error

**Error:**
```
Access to DialectResolutionInfo cannot be null when 'hibernate.dialect' not set
```

**Solution:**
Add dialect property in `hibernateProperties()`:

```java
properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
```

> **Note:** Hibernate 6.x usually auto-detects the dialect, but add it manually if error occurs.

---

### 3. ClassNotFoundException: com.mysql.cj.jdbc.Driver

**Error:**
```
java.lang.ClassNotFoundException: com.mysql.cj.jdbc.Driver
```

**Solution:**
- Add MySQL connector dependency to `pom.xml`
- Run `mvn clean install` to download the JAR
- If not using Maven, download `mysql-connector-j-8.2.0.jar` manually

---

### 4. Table Not Found Error

**Error:**
```
Table 'employee_db.employee' doesn't exist
```

**Solution:**
1. Set `hibernate.hbm2ddl.auto` to `create` or `update`:
```java
properties.put("hibernate.hbm2ddl.auto", "update");
```

2. Or create table manually using SQL:
```sql
USE employee_db;
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(100)
);
```

---

### 5. No Bean Found Error

**Error:**
```
NoSuchBeanDefinitionException: No qualifying bean of type 'EmployeeService'
```

**Solution:**
- Ensure `@ComponentScan` includes the correct package:
```java
@ComponentScan(basePackages = "com.example")
```
- Verify `@Service` annotation is present on `EmployeeService`
- Verify `@Repository` annotation is present on `EmployeeDAO`

---

### 6. Transaction Required Error

**Error:**
```
javax.persistence.TransactionRequiredException: No transaction is in progress
```

**Solution:**
- Add `@Transactional` annotation on service methods
- Ensure `@EnableTransactionManagement` is present in `AppConfig`

---

## 📝 Conclusion

This project demonstrates:

✅ **Spring Framework** for Dependency Injection using annotations  
✅ **Hibernate ORM** for database operations without SQL  
✅ **Java-based Configuration** using `@Configuration` class  
✅ **Layered Architecture** (Entity → DAO → Service → Main)  
✅ **Transaction Management** using `@Transactional`  
✅ **CRUD Operations** on MySQL database  

### Key Annotations Used

| Annotation | Purpose |
|------------|---------|
| `@Configuration` | Marks class as Spring config |
| `@ComponentScan` | Scans for Spring components |
| `@Bean` | Defines a Spring bean |
| `@Entity` | Marks class as JPA entity |
| `@Table` | Specifies database table name |
| `@Id` | Marks primary key field |
| `@GeneratedValue` | Auto-generates ID values |
| `@Column` | Maps field to table column |
| `@Repository` | Marks DAO class |
| `@Service` | Marks service class |
| `@Autowired` | Auto-injects dependencies |
| `@Transactional` | Manages transactions |

### For Lab & Viva

**Q: What is Hibernate?**  
A: Hibernate is an ORM framework that maps Java objects to database tables.

**Q: What is Spring?**  
A: Spring is a framework for Dependency Injection and enterprise application development.

**Q: What is @Transactional?**  
A: It manages database transactions automatically (commit on success, rollback on failure).

**Q: What does hbm2ddl.auto=update do?**  
A: It automatically updates database schema based on entity classes.

---

## 👨‍💻 Author

Created for **Java Lab Practice** - Spring & Hibernate CRUD Operations

---

## 📚 References

- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Hibernate ORM Documentation](https://hibernate.org/orm/documentation/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
