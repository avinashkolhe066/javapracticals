# Spring JDBC Movie Application

## 📋 Practical Details

| **Field**           | **Details**                                                    |
|---------------------|----------------------------------------------------------------|
| **Subject**         | Advanced Java / Java Enterprise Edition                        |
| **Practical Title** | CRUD Operations using Spring JdbcTemplate                      |
| **Technology Used** | Java 17, Spring Framework 5.3.30, MySQL 8.0                     |

---

## 📝 Aim

To implement **Create, Read, Update, Delete (CRUD)** operations on Movie data using **Spring Framework's JdbcTemplate** for database interactions.

---

## 📖 Theory

### What is Spring Framework?
Spring is a powerful Java framework that provides comprehensive infrastructure support for developing Java applications. It handles the plumbing so you can focus on your application.

### What is JdbcTemplate?
JdbcTemplate is Spring's JDBC abstraction layer that eliminates the need for boilerplate JDBC code. It handles connection management, exception translation, and resource cleanup automatically.

### What is JDBC?
JDBC (Java Database Connectivity) is a Java API that allows Java programs to connect to and interact with databases. It provides methods for querying and updating data in a database.

---

## 📁 Project Structure

```
Movie Application/
├── pom.xml                                    # Maven configuration file
├── src/
│   └── main/
│       ├── java/
│       │   └── demo/
│       │       └── spring/
│       │           └── jdbc/
│       │               ├── App.java           # Main class (entry point)
│       │               ├── Movie.java         # Movie model
│       │               └── MovieDAO.java      # DAO class
│       └── resources/
│           └── config.xml                     # Spring configuration
└── target/                                    # Compiled classes
```

---

## 🔧 Prerequisites

Before running this application, ensure you have the following installed:

1. **Java 17** - Download from [Oracle](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or [OpenJDK](https://openjdk.java.net/projects/jdk/17/)
2. **Apache Maven** - Download from [Maven Official Site](https://maven.apache.org/download.cgi)
3. **MySQL 8.0** - Download from [MySQL Official Site](https://dev.mysql.com/downloads/mysql/)

---

## 🗄️ MySQL Database Setup

This application requires a MySQL database. Follow these steps to set it up:

### Step 1: Install and Start MySQL
- Download and install MySQL 8.0 from the official website
- Start the MySQL service

### Step 2: Create Database and Table
Open MySQL Command Line Client or MySQL Workbench and execute the following SQL commands:

```sql
-- Create database
CREATE DATABASE college;

-- Use the database
USE college;

-- Create movies table
CREATE TABLE movies (
    id INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
```

**Note:** The application connects to MySQL using:
- Database: `college`
- Username: `root`
- Password: `root`
- Host: `localhost`
- Port: `3306`

If your MySQL credentials are different, update the `config.xml` file in `src/main/resources/` accordingly.

---

## 🚀 How to Run the Application

Follow these steps to build and run the application:

### Step 1: Clone or Download the Project
- Ensure you have the project folder `Movie Application` with all the files as shown in the project structure.

### Step 2: Open Command Prompt/Terminal
- Navigate to the project root directory: `Movie Application`

### Step 3: Build the Project
Run the following command to compile and build the project:
```
mvn clean compile
```

### Step 4: Run the Application
Execute the main class using Maven:
```
mvn exec:java -Dexec.mainClass="demo.spring.jdbc.App"
```

### Step 5: View Output
The application will:
1. Clear any existing movies with IDs 1, 2, 3
2. Insert three new movies
3. Delete the movie with ID 2
4. Update the movie with ID 3
5. Display the results in the console

---

## 📊 Expected Output

When you run the application, you should see output similar to:

```
Clearing existing movies...

Inserting movies...
Inserted: Godzilla vs. Kong (Rows affected: 1)
Inserted: Star Trek II: The Wrath of Khan (Rows affected: 1)
Inserted: Jumanji: The Next Level (Rows affected: 1)

Deleting movie with id 2 (Star Trek II: The Wrath of Khan)...
Deleted: 1 row(s)

Updating movie with id 3...
Updated: 'Jumanji: The Next Level' -> 'Zathura: A Space Adventure' (Rows affected: 1)
```

---

## 🔍 Code Explanation

### Movie.java
- A simple POJO (Plain Old Java Object) representing a Movie entity
- Contains `id` (int) and `name` (String) fields
- Has getters, setters, and constructors

### MovieDAO.java
- Data Access Object class that handles database operations
- Uses `JdbcTemplate` for executing SQL queries
- Contains methods for insert, delete, and update operations

### App.java
- Main class that demonstrates CRUD operations
- Uses Spring's `ApplicationContext` to load configuration
- Performs insert, delete, and update operations on movie data

### config.xml
- Spring configuration file
- Defines DataSource, JdbcTemplate, and MovieDAO beans
- Configures database connection properties

---

## 🐛 Troubleshooting

### Common Issues:

1. **Build fails with "JAVA_HOME not set"**
   - Set JAVA_HOME environment variable to your Java 17 installation path

2. **MySQL connection error**
   - Ensure MySQL service is running
   - Verify database credentials in `config.xml`
   - Check if database and table exist

3. **Port already in use**
   - Change the MySQL port in `config.xml` if 3306 is occupied

4. **Maven not found**
   - Ensure Maven is installed and added to PATH
   - Use `mvn -v` to verify installation

---

## 📚 References

- [Spring Framework Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/)
- [Spring JdbcTemplate Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/data-access.html#jdbc)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

**Note:** This practical demonstrates basic CRUD operations using Spring JdbcTemplate. For production applications, consider using prepared statements to prevent SQL injection and implement proper error handling.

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
-- Create Database
CREATE DATABASE IF NOT EXISTS college;

-- Use the database
USE college;

-- Create Movie Table
CREATE TABLE IF NOT EXISTS movies (
    id INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- Verify table structure
DESCRIBE movies;
```

### Step 3: Verify Database Connection Settings

Open the file `src/main/resources/config.xml` and verify these settings match your MySQL installation:

```xml
<bean id="ds" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
    <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
    <property name="url" value="jdbc:mysql://localhost:3306/college"/>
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
cd "c:\Users\Avinash\Desktop\JAVA LAbs\Movie Application"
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
mvn exec:java -Dexec.mainClass="demo.spring.jdbc.App"
```

---

## 📤 Expected Output

```
Clearing existing movies...

Inserting movies...
Inserted: Godzilla vs. Kong (Rows affected: 1)
Inserted: Star Trek II: The Wrath of Khan (Rows affected: 1)
Inserted: Jumanji: The Next Level (Rows affected: 1)

Deleting movie with id 2 (Star Trek II: The Wrath of Khan)...
Deleted: 1 row(s)

Updating movie with id 3...
Updated: 'Jumanji: The Next Level' -> 'Zathura: A Space Adventure' (Rows affected: 1)
```

---

## 📂 Source Code Explanation

### 1. Movie.java (Model Class)

**Location:** `src/main/java/demo/spring/jdbc/Movie.java`

This is a simple POJO (Plain Old Java Object) class representing a Movie.

```java
package demo.spring.jdbc;

public class Movie {
    private int id;
    private String name;
    
    // Constructors, getters, and setters
}
```

**Explanation:**
- Contains two fields: `id` (integer) and `name` (string)
- Has default and parameterized constructors
- Includes getters and setters for all fields

### 2. MovieDAO.java (DAO Class)

**Location:** `src/main/java/demo/spring/jdbc/MovieDAO.java`

This class performs database operations using JdbcTemplate.

```java
public class MovieDAO {
    private JdbcTemplate jdbcTemplate;
    
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public int insertMovie(Movie m1) {
        String query = "insert into movies values(" + m1.getId() + ",'" + m1.getName() + "')";
        return jdbcTemplate.update(query);
    }
    
    public int deleteMovie(Movie m2) {
        String query = "delete from movies where id=" + m2.getId();
        return jdbcTemplate.update(query);
    }
    
    public int UpdateMovie(Movie m2) {
        String query = "update movies set name='" + m2.getName() + "' where id=" + m2.getId();
        return jdbcTemplate.update(query);
    }
}
```

**Explanation:**
- Uses JdbcTemplate for database operations
- `insertMovie()` - Inserts a new movie record
- `deleteMovie()` - Deletes a movie by ID
- `UpdateMovie()` - Updates movie name by ID

### 3. config.xml (Spring Configuration)

**Location:** `src/main/resources/config.xml`

This file configures all Spring beans.

```xml
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:p="http://www.springframework.org/schema/p"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans-3.0.xsd">

    <!-- DataSource Configuration -->
    <bean id="ds" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
        <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
        <property name="url" value="jdbc:mysql://localhost:3306/college"/>
        <property name="username" value="root"/>
        <property name="password" value="root"/>
    </bean>

    <!-- JdbcTemplate Configuration -->
    <bean id="jdbcTemplate" class="org.springframework.jdbc.core.JdbcTemplate">
        <property name="dataSource" ref="ds"/>
    </bean>

    <!-- MovieDAO Configuration -->
    <bean id="movieDAO" class="demo.spring.jdbc.MovieDAO">
        <property name="jdbcTemplate" ref="jdbcTemplate"/>
    </bean>

</beans>
```

**Explanation:**
- **ds** - MySQL database connection configuration
- **jdbcTemplate** - JdbcTemplate bean with DataSource injection
- **movieDAO** - DAO bean with JdbcTemplate injection

### 4. App.java (Entry Point)

**Location:** `src/main/java/demo/spring/jdbc/App.java`

This is the main class that demonstrates CRUD operations.

```java
public class App {
    public static void main(String[] args) {
        ApplicationContext con = new ClassPathXmlApplicationContext("config.xml");
        MovieDAO obj = (MovieDAO) con.getBean("movieDAO");
        
        // Create movie objects
        Movie abc1 = new Movie(1, "Godzilla vs. Kong");
        Movie abc2 = new Movie(2, "Star Trek II: The Wrath of Khan");
        Movie abc3 = new Movie(3, "Jumanji: The Next Level");
        
        // INSERT operations
        obj.insertMovie(abc1);
        obj.insertMovie(abc2);
        obj.insertMovie(abc3);
        
        // DELETE operation
        obj.deleteMovie(abc2);
        
        // UPDATE operation
        abc3.setName("Zathura: A Space Adventure");
        obj.UpdateMovie(abc3);
        
        // Close context
        ((ClassPathXmlApplicationContext) con).close();
    }
}
```

---

## 📊 CRUD Operations Summary

| Operation | Method | Description |
|-----------|--------|-------------|
| **Create** | `insertMovie()` | Inserts new movie record |
| **Update** | `UpdateMovie()` | Updates existing movie name |
| **Delete** | `deleteMovie()` | Deletes movie by ID |

---

## 🔧 Troubleshooting

### Error: Access denied for user 'root'@'localhost'
**Solution:** Check your MySQL username and password in `config.xml`

### Error: Unknown database 'college'
**Solution:** Run the SQL commands from Step 2 to create the database

### Error: Connection refused
**Solution:** Make sure MySQL service is running

### Error: No suitable driver found
**Solution:** Run `mvn clean compile` to download dependencies

### Error: Duplicate entry for key 'PRIMARY'
**Solution:** The application clears existing data first, but if it fails, manually delete records or restart MySQL

---

## ✅ Conclusion

This practical demonstrates how to implement basic CRUD operations using **Spring JdbcTemplate** for database interactions. The application successfully:

1. Creates new movie records in the database
2. Updates existing movie information
3. Deletes movie records

Using Spring JdbcTemplate simplifies database operations by handling connection management and resource cleanup automatically.

---

## 📚 References

1. Spring Framework Documentation - https://spring.io/projects/spring-framework
2. Spring JDBC Documentation - https://docs.spring.io/spring-framework/docs/current/reference/html/data-access.html
3. MySQL Documentation - https://dev.mysql.com/doc/

---

*Prepared for College Practical Submission*</content>
<parameter name="filePath">c:\Users\Avinash\Desktop\JAVA LAbs\Movie Application\README.md