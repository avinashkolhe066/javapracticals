# RowMapper Interface Demo

## Project Description
This project demonstrates the use of the RowMapper interface in Spring JDBC to map database rows to Java objects. The RowMapper interface is used to fetch records from a MySQL database and convert them into Employee objects.

## Prerequisites
Before running this project, ensure you have the following installed on your system:
- Java Development Kit (JDK) 17 or higher
- Apache Maven 3.6 or higher
- MySQL Server 8.0 or higher
- MySQL Workbench or any MySQL client (optional, for database management)

## Step-by-Step Setup and Execution

### Step 1: Install Prerequisites
1. **Install JDK 17**:
   - Download JDK 17 from the official Oracle website or Adoptium.
   - Set the `JAVA_HOME` environment variable to the JDK installation directory.
   - Add `%JAVA_HOME%\bin` to your system's PATH.

2. **Install Maven**:
   - Download Apache Maven from the official website.
   - Extract the archive to a directory (e.g., `C:\maven`).
   - Set the `MAVEN_HOME` environment variable to the Maven directory.
   - Add `%MAVEN_HOME%\bin` to your system's PATH.

3. **Install MySQL Server**:
   - Download MySQL Installer from the official MySQL website.
   - Run the installer and select "Server only" or "Developer Default" setup type.
   - Follow the installation wizard, setting a root password (remember this password).
   - Ensure MySQL service is running after installation.

### Step 2: Set Up MySQL Database
1. Open MySQL Command Line Client or MySQL Workbench.
2. Connect to MySQL as root user.
3. Create a new database named `employeedb`:
   ```sql
   CREATE DATABASE employeedb;
   ```
4. Switch to the new database:
   ```sql
   USE employeedb;
   ```
5. Create the employee table and insert sample data by running the following SQL script:
   ```sql
   -- Create Employee Table
   DROP TABLE IF EXISTS employee;

   CREATE TABLE employee (
       id INT PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       department VARCHAR(100),
       salary DOUBLE
   );

   -- Insert Sample Employee Records
   INSERT INTO employee (id, name, department, salary) VALUES (101, 'John Smith', 'IT', 75000.00);
   INSERT INTO employee (id, name, department, salary) VALUES (102, 'Jane Doe', 'HR', 65000.00);
   INSERT INTO employee (id, name, department, salary) VALUES (103, 'Mike Johnson', 'Finance', 80000.00);
   INSERT INTO employee (id, name, department, salary) VALUES (104, 'Sarah Williams', 'IT', 72000.00);
   INSERT INTO employee (id, name, department, salary) VALUES (105, 'David Brown', 'Marketing', 68000.00);
   ```

### Step 3: Configure the Project for MySQL
1. Open the `pom.xml` file in the project root directory.
2. Replace the H2 database dependency with MySQL connector dependency. Locate the dependencies section and replace:
   ```xml
   <!-- H2 Database -->
   <dependency>
       <groupId>com.h2database</groupId>
       <artifactId>h2</artifactId>
       <version>2.2.224</version>
   </dependency>
   ```
   With:
   ```xml
   <!-- MySQL Connector -->
   <dependency>
       <groupId>mysql</groupId>
       <artifactId>mysql-connector-java</artifactId>
       <version>8.0.33</version>
   </dependency>
   ```

3. Open the `src/main/resources/applicationContext.xml` file.
4. Update the DataSource configuration to use MySQL. Replace the dataSource bean:
   ```xml
   <!-- DataSource Configuration -->
   <bean id="dataSource" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
       <property name="driverClassName" value="org.h2.Driver"/>
       <property name="url" value="jdbc:h2:mem:employeedb;DB_CLOSE_DELAY=-1;INIT=RUNSCRIPT FROM 'classpath:schema.sql'"/>
       <property name="username" value="sa"/>
       <property name="password" value=""/>
   </bean>
   ```
   With:
   ```xml
   <!-- DataSource Configuration -->
   <bean id="dataSource" class="org.springframework.jdbc.datasource.DriverManagerDataSource">
       <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
       <property name="url" value="jdbc:mysql://localhost:3306/employeedb?useSSL=false&amp;serverTimezone=UTC"/>
       <property name="username" value="root"/>
       <property name="password" value="your_mysql_password"/>
   </bean>
   ```
   **Note**: Replace `your_mysql_password` with the actual password you set for the MySQL root user.

### Step 4: Build the Project
1. Open Command Prompt or PowerShell.
2. Navigate to the project root directory (where `pom.xml` is located).
3. Run the following command to build the project:
   ```
   mvn clean compile
   ```
4. If the build is successful, you should see "BUILD SUCCESS" in the output.

### Step 5: Run the Application
1. In the same Command Prompt or PowerShell window, run the application using Maven:
   ```
   mvn exec:java -Dexec.mainClass="com.example.EmployeeApplication"
   ```
2. The application will start and display output showing employee records fetched from the MySQL database using RowMapper.

## Expected Output
When the application runs successfully, you should see output similar to:
```
========================================
  RowMapper Interface Demonstration
  Employee Application
========================================

1. Fetching ALL Employees:
----------------------------
Employee [id=101, name=John Smith, department=IT, salary=75000.0]
Employee [id=102, name=Jane Doe, department=HR, salary=65000.0]
Employee [id=103, name=Mike Johnson, department=Finance, salary=80000.0]
Employee [id=104, name=Sarah Williams, department=IT, salary=72000.0]
Employee [id=105, name=David Brown, department=Marketing, salary=68000.0]

2. Fetching Employee by ID (103):
-----------------------------------
Employee [id=103, name=Mike Johnson, department=Finance, salary=80000.0]

3. Fetching Employees by Department (IT):
-----------------------------------------
Employee [id=101, name=John Smith, department=IT, salary=75000.0]
Employee [id=104, name=Sarah Williams, department=IT, salary=72000.0]
```

## Troubleshooting
- If you encounter connection errors, ensure MySQL is running and the database credentials in `applicationContext.xml` are correct.
- If Maven commands fail, verify that Maven is installed and added to PATH.
- If Java compilation fails, ensure JDK 17 is installed and JAVA_HOME is set correctly.

## Project Structure
- `src/main/java/com/example/EmployeeApplication.java`: Main application class
- `src/main/java/com/example/dao/EmployeeDao.java`: DAO interface
- `src/main/java/com/example/dao/EmployeeDaoImpl.java`: DAO implementation
- `src/main/java/com/example/mapper/EmployeeRowMapper.java`: RowMapper implementation
- `src/main/java/com/example/model/Employee.java`: Employee model class
- `src/main/resources/applicationContext.xml`: Spring configuration
- `src/main/resources/schema.sql`: Database schema (for reference)
- `pom.xml`: Maven configuration

This project is suitable for understanding Spring JDBC RowMapper interface concepts in a college practical setting.