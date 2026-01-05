# Simple Spring Boot Application

## Practical: Creating a Simple Spring Boot Web Application

### Objective
To create and run a simple Spring Boot application that displays a welcome message on a web page.

---

## Prerequisites

Before running this application, ensure you have the following installed:

| Software | Version | Download Link |
|----------|---------|---------------|
| Java JDK | 17 or higher | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) |
| Apache Maven | 3.6+ | [Maven Download](https://maven.apache.org/download.cgi) |
| IDE | Any (Eclipse/IntelliJ/VS Code) | - |

---

## Project Structure

```
Simple sring bootApp/
│
├── pom.xml                              # Maven configuration file
├── README.md                            # This file
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── demo/
        │               ├── DemoApplication.java      # Main Application Class
        │               └── controller/
        │                   └── HelloController.java  # REST Controller
        │
        └── resources/
            └── application.properties                # Application Configuration
```

---

## File Descriptions

### 1. DemoApplication.java (Main Class)
- This is the entry point of the Spring Boot application.
- Contains the `main()` method that starts the application.
- Uses `@SpringBootApplication` annotation which enables:
  - **@Configuration**: Marks the class as a configuration class
  - **@EnableAutoConfiguration**: Enables automatic configuration
  - **@ComponentScan**: Scans for components in the package

### 2. HelloController.java (REST Controller)
- Handles HTTP requests from the browser.
- Uses `@RestController` annotation to mark it as a REST API controller.
- Uses `@GetMapping("/")` to handle GET requests at the root URL.
- Returns a simple welcome message.

### 3. application.properties (Configuration File)
- Contains application configuration settings.
- Sets the server port to **8080**.
- Sets the application name to **demo**.

### 4. pom.xml (Maven Configuration)
- Defines project dependencies and build configuration.
- Uses Spring Boot version **3.3.0**.
- Includes **spring-boot-starter-web** dependency for web functionality.

---

## Does This Application Require MySQL?

**No**, this application does **NOT** require MySQL or any database.

This is a simple Spring Boot web application that only returns a text message. It does not store or retrieve any data from a database.

---

## Step-by-Step Instructions to Run the Application

### Step 1: Open Command Prompt/Terminal
Navigate to the project folder:
```
cd "C:\Users\Avinash\Desktop\JAVA LAbs\Simple sring bootApp"
```

### Step 2: Verify Java Installation
Run the following command to check if Java is installed:
```
java -version
```
You should see Java version 17 or higher.

### Step 3: Verify Maven Installation
Run the following command to check if Maven is installed:
```
mvn -version
```

### Step 4: Clean and Build the Project
Run the following command to compile the project:
```
mvn clean install
```
Wait for the build to complete. You should see **BUILD SUCCESS** message.

### Step 5: Run the Application
Run the following command to start the Spring Boot application:
```
mvn spring-boot:run
```

### Step 6: Access the Application
Once you see the message **"Spring Boot Application Started Successfully!"** in the console:

1. Open your web browser
2. Go to: **http://localhost:8080**
3. You will see the message: **"Spring Boot Application Running Successfully!"**

### Step 7: Stop the Application
To stop the application, press `Ctrl + C` in the terminal.

---

## Expected Output

### Console Output:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.3.0)

Spring Boot Application Started Successfully!
```

### Browser Output:
```
Spring Boot Application Running Successfully!
```

---

## Annotations Used

| Annotation | Description |
|------------|-------------|
| `@SpringBootApplication` | Main annotation to enable Spring Boot features |
| `@RestController` | Marks the class as a REST API controller |
| `@GetMapping("/")` | Maps HTTP GET requests to the specified URL path |

---

## Dependencies Used

| Dependency | Purpose |
|------------|---------|
| `spring-boot-starter-web` | Provides web functionality (embedded Tomcat server, REST support) |
| `spring-boot-starter-test` | Provides testing support (optional) |

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| Port 8080 already in use | Change port in `application.properties` to another port (e.g., `server.port=9090`) |
| Java not found | Install Java JDK 17 and set JAVA_HOME environment variable |
| Maven not found | Install Maven and add it to system PATH |
| Build fails | Run `mvn clean` first, then `mvn install` |

---

## Conclusion

This practical demonstrates how to create a simple Spring Boot web application with a REST controller. The application uses embedded Tomcat server and runs on port 8080 without requiring any external database.

---

**Submitted By:** ____________________

**Roll No:** ____________________

**Date:** ____________________
