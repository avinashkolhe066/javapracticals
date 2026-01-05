# 🏢 Spring Constructor-Based Dependency Injection Demo

## 📋 Table of Contents
1. [Project Overview](#-project-overview)
2. [What is Dependency Injection?](#-what-is-dependency-injection)
3. [Prerequisites](#-prerequisites)
4. [Project Structure](#-project-structure)
5. [Understanding the Code](#-understanding-the-code)
6. [Step-by-Step Setup Guide](#-step-by-step-setup-guide)
7. [How to Run the Project](#-how-to-run-the-project)
8. [Expected Output](#-expected-output)
9. [MySQL Database Requirement](#-mysql-database-requirement)
10. [Troubleshooting](#-troubleshooting)

---

## 📖 Project Overview

This is a **Spring Framework** project that demonstrates **Constructor-Based Dependency Injection** using XML configuration. 

**What does this project do?**
- Creates an `Employee` object with properties (id, name, salary)
- Injects values into the Employee object through its **constructor** using Spring's IoC (Inversion of Control) container
- Displays the employee details on the console

**Key Concept:** Instead of creating objects manually using `new Employee(...)`, Spring creates the object for us and injects the values automatically!

---

## 💡 What is Dependency Injection?

**Dependency Injection (DI)** is a design pattern where:
- Objects don't create their dependencies themselves
- Dependencies are "injected" from outside (by Spring framework)
- Makes code loosely coupled and easier to test

### Types of Dependency Injection:
1. **Constructor Injection** ← This project uses this! Values are passed through the constructor
2. **Setter Injection** - Values are passed through setter methods
3. **Field Injection** - Values are injected directly into fields (using annotations)

---

## ✅ Prerequisites

Before running this project, make sure you have:

### 1. Java Development Kit (JDK) 17 or higher

**Check if Java is installed:**
```bash
java -version
```

**Expected output:**
```
java version "17.0.x" or higher
```

**If not installed, download from:**
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- [OpenJDK](https://adoptium.net/)

### 2. Apache Maven

**Check if Maven is installed:**
```bash
mvn -version
```

**Expected output:**
```
Apache Maven 3.x.x
```

**If not installed, download from:**
- [Apache Maven Download](https://maven.apache.org/download.cgi)

### 3. IDE (Optional but Recommended)
- IntelliJ IDEA
- Eclipse IDE
- VS Code with Java Extension Pack

---

## 📁 Project Structure

```
Dep via constructor/
│
├── pom.xml                          # Maven configuration file (dependencies)
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── spring/
│       │           ├── Employee.java      # Employee class (the bean)
│       │           └── Main.java          # Main class (entry point)
│       │
│       └── resources/
│           ├── applicationContext.xml     # Spring XML configuration
│           └── application.properties     # Application properties
│
└── target/                          # Compiled files (auto-generated)
```

---

## 📚 Understanding the Code

### 1. Employee.java (The Bean Class)

```java
package com.spring;

public class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor for Dependency Injection
    // Spring will call this constructor and pass values from XML
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    // Display method to print employee details
    public void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
```

**Explanation:**
- This is a simple Java class with 3 properties: `id`, `name`, `salary`
- The **constructor** takes all 3 values as parameters
- Spring will use this constructor to create the object and inject values

---

### 2. applicationContext.xml (Spring Configuration)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- Constructor Injection Example -->
    <bean id="employeeBean" class="com.spring.Employee">
        <constructor-arg value="77"/>                    <!-- id -->
        <constructor-arg value="Avinash Datta Kolhe"/>   <!-- name -->
        <constructor-arg value="45000"/>                 <!-- salary -->
    </bean>

</beans>
```

**Explanation:**
- `<bean>` - Tells Spring to create an object
- `id="employeeBean"` - Unique name to identify this bean
- `class="com.spring.Employee"` - The class to instantiate
- `<constructor-arg>` - Values to pass to the constructor
  - First arg → `id` (77)
  - Second arg → `name` ("Avinash Datta Kolhe")
  - Third arg → `salary` (45000)

---

### 3. Main.java (Application Entry Point)

```java
package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        System.out.println("Avinash Datta Kolhe Roll No: 77");
        
        // Step 1: Load the Spring XML configuration file
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Step 2: Get the Employee bean from Spring container
        // Spring creates the Employee object using constructor injection
        Employee employee = (Employee) context.getBean("employeeBean");
        
        // Step 3: Use the employee object
        employee.display();
        
        // Step 4: Close the context (cleanup)
        ((ClassPathXmlApplicationContext) context).close();
    }
}
```

**Explanation:**
1. `ClassPathXmlApplicationContext` - Loads the XML configuration file
2. `context.getBean("employeeBean")` - Gets the Employee object from Spring
3. Spring already injected the values (77, "Avinash Datta Kolhe", 45000) via constructor
4. We just call `display()` to print the values

---

### 4. pom.xml (Maven Dependencies)

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-context</artifactId>
        <version>6.1.2</version>
    </dependency>
</dependencies>
```

**Explanation:**
- This tells Maven to download the Spring Framework library
- `spring-context` contains the IoC container needed for dependency injection

---

## 🚀 Step-by-Step Setup Guide

### Step 1: Open Command Prompt/Terminal

Press `Win + R`, type `cmd`, and press Enter

### Step 2: Navigate to Project Folder

```bash
cd "C:\Users\Avinash\Desktop\JAVA LAbs\Dep via constructor"
```

### Step 3: Verify Project Files

```bash
dir
```

You should see:
- `pom.xml`
- `src` folder

### Step 4: Clean and Build the Project

```bash
mvn clean install
```

**What this does:**
- `clean` - Deletes old compiled files
- `install` - Compiles the code and downloads dependencies

**Wait for:** `BUILD SUCCESS` message

---

## ▶️ How to Run the Project

### Option 1: Run using Maven (Recommended)

```bash
mvn exec:java -Dexec.mainClass="com.spring.Main"
```

### Option 2: Run the JAR file

After building, run:
```bash
java -jar target/employee-constructor-injection-1.0.0.jar
```

### Option 3: Run from IDE

1. Open the project in IntelliJ IDEA or Eclipse
2. Navigate to `src/main/java/com/spring/Main.java`
3. Right-click → Run 'Main.main()'

---

## 📤 Expected Output

When you run the program, you should see:

```
Avinash Datta Kolhe Roll No: 77
Employee ID: 77
Employee Name: Avinash Datta Kolhe
Salary: 45000.0
```

---

## 🗄️ MySQL Database Requirement

### ❌ MySQL is NOT Required for This Project!

This project is a **simple console-based application** that demonstrates dependency injection concepts. It does **NOT** use any database.

**Why no database?**
- The employee data (id, name, salary) is hardcoded in `applicationContext.xml`
- The purpose is only to show how Spring injects values via constructor
- No data is stored or retrieved from any database

**If you want to add MySQL support in the future**, you would need to:
1. Add MySQL dependency to `pom.xml`
2. Create a database and table
3. Use Spring JDBC or Hibernate for database operations

But for THIS project - **just run it as is, no MySQL needed!**

---

## 🔧 Troubleshooting

### Problem 1: "java" is not recognized

**Solution:** Install JDK and add to PATH
```bash
# Check JAVA_HOME
echo %JAVA_HOME%

# Add to PATH (replace with your JDK path)
set PATH=%PATH%;C:\Program Files\Java\jdk-17\bin
```

### Problem 2: "mvn" is not recognized

**Solution:** Install Maven and add to PATH
```bash
# Add Maven to PATH (replace with your Maven path)
set PATH=%PATH%;C:\apache-maven-3.9.x\bin
```

### Problem 3: BUILD FAILURE - Cannot resolve dependencies

**Solution:** Check internet connection and run:
```bash
mvn clean install -U
```
The `-U` forces Maven to update dependencies.

### Problem 4: NoClassDefFoundError

**Solution:** Make sure you're running from the correct directory:
```bash
cd "C:\Users\Avinash\Desktop\JAVA LAbs\Dep via constructor"
mvn clean install
java -jar target/employee-constructor-injection-1.0.0.jar
```

### Problem 5: Port 8080 already in use

**Not applicable** - This project doesn't use any web server or ports!

---

## 📝 How to Modify Employee Data

To change the employee details:

1. Open `src/main/resources/applicationContext.xml`
2. Modify the values:

```xml
<bean id="employeeBean" class="com.spring.Employee">
    <constructor-arg value="101"/>              <!-- Change ID -->
    <constructor-arg value="Your Name Here"/>   <!-- Change Name -->
    <constructor-arg value="75000"/>            <!-- Change Salary -->
</bean>
```

3. Rebuild and run:
```bash
mvn clean install
java -jar target/employee-constructor-injection-1.0.0.jar
```

---

## 🎓 Key Takeaways

1. **Constructor Injection** passes dependencies through the constructor
2. **Spring IoC Container** manages object creation
3. **XML Configuration** (`applicationContext.xml`) defines beans and their values
4. **Loose Coupling** - Main class doesn't create Employee directly, Spring does it
5. **No Database Required** - This is a simple demo project

---

## 👤 Author

**Name:** Avinash Datta Kolhe  
**Roll No:** 77

---

## 📚 Quick Commands Reference

| Command | Description |
|---------|-------------|
| `mvn clean` | Delete compiled files |
| `mvn install` | Compile and package |
| `mvn clean install` | Clean + Install |
| `java -jar target/employee-constructor-injection-1.0.0.jar` | Run the app |

---

**Happy Learning! 🚀**
