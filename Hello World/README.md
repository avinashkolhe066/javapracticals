# Hello World - Spring Boot Application

## Practical: Creating a Simple Hello World Application using Spring Boot

---

### Aim
To create and run a simple "Hello World" web application using Spring Boot framework.

---

### Software Requirements
| Software | Version |
|----------|---------|
| Java JDK | 17 or higher |
| Apache Maven | 3.6+ |
| IDE | Eclipse / IntelliJ IDEA / VS Code |
| Web Browser | Chrome / Firefox / Edge |

---

### Theory

**Spring Boot** is an open-source Java framework used to create stand-alone, production-ready Spring-based applications. It simplifies the development process by providing default configurations and eliminating boilerplate code.

**Key Features:**
- Auto-configuration
- Embedded server (Tomcat)
- No XML configuration required
- Easy to create REST APIs

---

### Project Structure

```
Hello World/
├── pom.xml                                    # Maven configuration file
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/helloworldspring/
│       │       ├── HelloWorldApplication.java      # Main Application class
│       │       └── controller/
│       │           └── HelloWorldController.java   # REST Controller
│       └── resources/
│           └── application.properties              # Application settings
└── target/                                    # Compiled output (auto-generated)
```

---

### Step-by-Step Procedure

#### Step 1: Verify Java Installation
Open Command Prompt and run:
```bash
java -version
```
Expected output: `java version "17.x.x"` or higher

#### Step 2: Verify Maven Installation
```bash
mvn -version
```
Expected output: `Apache Maven 3.x.x`

---

### Source Code

#### File 1: pom.xml (Maven Configuration)
**Location:** `Hello World/pom.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>hello-world-spring</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>Hello World Spring Application</name>
    <description>Simple Spring Boot Hello World Application</description>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>

    <properties>
        <java.version>17</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

**Explanation:**
- `spring-boot-starter-parent`: Provides default configurations for Spring Boot
- `spring-boot-starter-web`: Includes dependencies for building web applications
- `java.version`: Specifies Java 17
- `spring-boot-maven-plugin`: Allows running the application using Maven

---

#### File 2: HelloWorldApplication.java (Main Class)
**Location:** `src/main/java/com/example/helloworldspring/HelloWorldApplication.java`

```java
package com.example.helloworldspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloWorldApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelloWorldApplication.class, args);
        System.out.println("Hello World - Spring Boot Application Started!");
    }
}
```

**Explanation:**
- `@SpringBootApplication`: Enables auto-configuration and component scanning
- `SpringApplication.run()`: Starts the Spring Boot application
- `main()`: Entry point of the application

---

#### File 3: HelloWorldController.java (REST Controller)
**Location:** `src/main/java/com/example/helloworldspring/controller/HelloWorldController.java`

```java
package com.example.helloworldspring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping("/greet")
    public String greet() {
        return "Hello World from Spring Boot!";
    }
}
```

**Explanation:**
- `@RestController`: Marks this class as a REST API controller
- `@GetMapping("/")`: Maps HTTP GET requests to the root URL "/"
- `@GetMapping("/greet")`: Maps HTTP GET requests to "/greet" URL
- Methods return plain text responses

---

#### File 4: application.properties (Configuration)
**Location:** `src/main/resources/application.properties`

```properties
server.port=3000
spring.application.name=hello-world-spring
```

**Explanation:**
- `server.port=3000`: Application runs on port 3000
- `spring.application.name`: Name of the application

---

### Steps to Run the Application

#### Method 1: Using Command Prompt (Recommended)

**Step 1:** Open Command Prompt

**Step 2:** Navigate to the project folder
```bash
cd "C:\Users\Avinash\Desktop\JAVA LAbs\Hello World"
```

**Step 3:** Build the project
```bash
mvn clean install
```

**Step 4:** Run the application
```bash
mvn spring-boot:run
```

**Step 5:** Wait for the message:
```
Hello World - Spring Boot Application Started!
```

---

#### Method 2: Using IDE (Eclipse/IntelliJ)

1. Import the project as "Existing Maven Project"
2. Right-click on `HelloWorldApplication.java`
3. Select **Run As → Java Application** (Eclipse) or **Run** (IntelliJ)

---

### Testing the Application

Once the application is running, open a web browser and visit:

| URL | Expected Output |
|-----|-----------------|
| http://localhost:3000/ | `Hello World!` |
| http://localhost:3000/greet | `Hello World from Spring Boot!` |

---

### Output Screenshots

**Console Output:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

Hello World - Spring Boot Application Started!
```

**Browser Output (http://localhost:3000/):**
```
Hello World!
```

**Browser Output (http://localhost:3000/greet):**
```
Hello World from Spring Boot!
```

---

### To Stop the Application
Press `Ctrl + C` in the Command Prompt/Terminal

---

### MySQL Database Requirement
**Note:** This application does NOT require MySQL database. It is a simple REST API that returns text responses without any database connectivity.

---

### Conclusion
Successfully created and executed a Hello World web application using Spring Boot framework. The application demonstrates:
- Spring Boot project setup using Maven
- Creating a REST Controller
- Handling HTTP GET requests
- Running a Spring Boot application

---

### Viva Questions

1. **What is Spring Boot?**
   - Spring Boot is a framework that simplifies Spring application development by providing auto-configuration and embedded servers.

2. **What does @SpringBootApplication annotation do?**
   - It combines @Configuration, @EnableAutoConfiguration, and @ComponentScan annotations.

3. **What is @RestController?**
   - It marks a class as a REST API controller that returns data directly (not views).

4. **What is @GetMapping?**
   - It maps HTTP GET requests to specific handler methods.

5. **What is the default port for Spring Boot applications?**
   - Default port is 8080, but this application uses 3000 as configured in application.properties.

6. **What is Maven?**
   - Maven is a build automation tool used for managing project dependencies and building Java projects.

---

**Submitted By:** _______________  
**Roll No:** _______________  
**Date:** _______________
