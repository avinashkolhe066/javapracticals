# 🏦 Bank Account Application - Dependency Injection via Setter Method

## 📋 Table of Contents
1. [What is This Project?](#what-is-this-project)
2. [What is Dependency Injection via Setter?](#what-is-dependency-injection-via-setter)
3. [Project Structure](#project-structure)
4. [Prerequisites](#prerequisites)
5. [Step-by-Step Setup Guide](#step-by-step-setup-guide)
6. [Understanding the Code](#understanding-the-code)
7. [How to Run the Application](#how-to-run-the-application)
8. [Expected Output](#expected-output)
9. [Key Concepts Explained](#key-concepts-explained)

---

## 🎯 What is This Project?

This is a **Spring Boot** application that demonstrates **Dependency Injection via Setter Method**. It simulates a simple bank account system where you can:
- Create a bank account
- Deposit money
- Withdraw money
- Check balance
- Receive notifications for transactions

> **Note:** This project does **NOT require MySQL database**. It uses in-memory objects to demonstrate the Setter Injection concept.

---

## 💉 What is Dependency Injection via Setter?

**Dependency Injection (DI)** is a design pattern where objects receive their dependencies from external sources rather than creating them internally.

### Setter Injection:
In **Setter Injection**, dependencies are provided through setter methods (methods that start with `set`) using the `@Autowired` annotation.

```java
// Example of Setter Injection
@Autowired
public void setAccountService(AccountService accountService) {
    this.accountService = accountService;
}
```

### Advantages of Setter Injection:
1. ✅ Dependencies can be **optional** (nullable)
2. ✅ Dependencies can be **changed after object creation**
3. ✅ More readable when there are **many dependencies**
4. ✅ Follows **JavaBean conventions**

---

## 📁 Project Structure

```
Dep Via Setter/
│
├── pom.xml                                    # Maven configuration file
├── README.md                                  # This file
│
└── src/main/java/com/example/bankaccount/
    │
    ├── BankAccountApplication.java            # Main class (Entry point)
    │
    ├── client/
    │   └── BankClient.java                    # Uses Setter Injection
    │
    ├── model/
    │   └── Account.java                       # Account data model
    │
    └── service/
        ├── AccountService.java                # Interface for account operations
        ├── AccountServiceImpl.java            # Implementation of AccountService
        ├── NotificationService.java           # Interface for notifications
        └── NotificationServiceImpl.java       # Implementation of NotificationService
```

---

## ✅ Prerequisites

Before running this project, make sure you have:

| Requirement | Version | How to Check |
|-------------|---------|--------------|
| Java JDK | 17 or higher | `java -version` |
| Maven | 3.6 or higher | `mvn -version` |
| IDE (Optional) | VS Code / IntelliJ / Eclipse | - |

### Installing Prerequisites:

#### 1. Install Java JDK 17
- Download from: https://www.oracle.com/java/technologies/downloads/#java17
- Or use OpenJDK: https://adoptium.net/

#### 2. Install Maven
- Download from: https://maven.apache.org/download.cgi
- Add Maven to your system PATH

---

## 📝 Step-by-Step Setup Guide

### Step 1: Open Terminal/Command Prompt
Navigate to the project folder:
```bash
cd "c:\Users\Avinash\Desktop\JAVA LAbs\Dep Via Setter"
```

### Step 2: Verify Project Files
Make sure you have these files in your project:

#### File 1: `pom.xml` (Maven Configuration)
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>
    
    <groupId>com.example</groupId>
    <artifactId>bank-account-setter-injection</artifactId>
    <version>1.0.0</version>
    <name>Bank Account Setter Injection Demo</name>
    <description>Demo project for Dependency Injection via Setter Method</description>
    
    <properties>
        <java.version>17</java.version>
    </properties>
    
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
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

#### File 2: `src/main/resources/application.properties`
```properties
# Bank Account Application - Setter Injection Demo
spring.application.name=BankAccountSetterInjection
```

#### File 3: `src/main/java/com/example/bankaccount/BankAccountApplication.java` (Main Class)
```java
package com.example.bankaccount;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.bankaccount.client.BankClient;

/**
 * Main Application class demonstrating Dependency Injection via Setter Method
 */
@SpringBootApplication
public class BankAccountApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BankAccountApplication.class, args);
        
        System.out.println("\n========================================");
        System.out.println("DEPENDENCY INJECTION VIA SETTER METHOD");
        System.out.println("       Bank Account Application");
        System.out.println("========================================\n");
        
        // Get the BankClient bean which uses setter injection
        BankClient bankClient = context.getBean(BankClient.class);
        
        // Demonstrate bank operations
        bankClient.performBankingOperations();
        
        System.out.println("\n========================================");
        System.out.println("        Application Completed");
        System.out.println("========================================\n");
    }
}
```

#### File 4: `src/main/java/com/example/bankaccount/model/Account.java` (Model)
```java
package com.example.bankaccount.model;

/**
 * Account model class representing a bank account
 */
public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    public Account() {
    }

    public Account(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return String.format("Account[Number=%s, Holder=%s, Type=%s, Balance=%.2f]",
                accountNumber, accountHolderName, accountType, balance);
    }
}
```

#### File 5: `src/main/java/com/example/bankaccount/service/AccountService.java` (Interface)
```java
package com.example.bankaccount.service;

import com.example.bankaccount.model.Account;

/**
 * Interface defining bank account operations
 */
public interface AccountService {
    
    Account createAccount(String accountNumber, String holderName, double initialDeposit, String accountType);
    
    void deposit(Account account, double amount);
    
    boolean withdraw(Account account, double amount);
    
    double checkBalance(Account account);
    
    void displayAccountDetails(Account account);
}
```

#### File 6: `src/main/java/com/example/bankaccount/service/AccountServiceImpl.java` (Implementation)
```java
package com.example.bankaccount.service;

import org.springframework.stereotype.Service;

import com.example.bankaccount.model.Account;

/**
 * Implementation of AccountService
 * This service handles core banking operations
 */
@Service
public class AccountServiceImpl implements AccountService {

    @Override
    public Account createAccount(String accountNumber, String holderName, double initialDeposit, String accountType) {
        System.out.println("[AccountService] Creating new account...");
        Account account = new Account(accountNumber, holderName, initialDeposit, accountType);
        System.out.println("[AccountService] Account created successfully!");
        return account;
    }

    @Override
    public void deposit(Account account, double amount) {
        if (amount > 0) {
            double newBalance = account.getBalance() + amount;
            account.setBalance(newBalance);
            System.out.printf("[AccountService] Deposited Rs. %.2f to account %s%n", 
                    amount, account.getAccountNumber());
            System.out.printf("[AccountService] New Balance: Rs. %.2f%n", newBalance);
        } else {
            System.out.println("[AccountService] Invalid deposit amount!");
        }
    }

    @Override
    public boolean withdraw(Account account, double amount) {
        if (amount > 0 && amount <= account.getBalance()) {
            double newBalance = account.getBalance() - amount;
            account.setBalance(newBalance);
            System.out.printf("[AccountService] Withdrawn Rs. %.2f from account %s%n", 
                    amount, account.getAccountNumber());
            System.out.printf("[AccountService] Remaining Balance: Rs. %.2f%n", newBalance);
            return true;
        } else if (amount > account.getBalance()) {
            System.out.println("[AccountService] Insufficient balance for withdrawal!");
            return false;
        } else {
            System.out.println("[AccountService] Invalid withdrawal amount!");
            return false;
        }
    }

    @Override
    public double checkBalance(Account account) {
        System.out.printf("[AccountService] Current Balance for account %s: Rs. %.2f%n", 
                account.getAccountNumber(), account.getBalance());
        return account.getBalance();
    }

    @Override
    public void displayAccountDetails(Account account) {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Account Holder : " + account.getAccountHolderName());
        System.out.println("Account Type   : " + account.getAccountType());
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
        System.out.println("-----------------------");
    }
}
```

#### File 7: `src/main/java/com/example/bankaccount/service/NotificationService.java` (Interface)
```java
package com.example.bankaccount.service;

/**
 * Interface for notification services
 */
public interface NotificationService {
    
    void sendNotification(String message);
    
    void sendTransactionAlert(String accountNumber, String transactionType, double amount);
}
```

#### File 8: `src/main/java/com/example/bankaccount/service/NotificationServiceImpl.java` (Implementation)
```java
package com.example.bankaccount.service;

import org.springframework.stereotype.Service;

/**
 * Implementation of NotificationService
 * This service handles sending notifications to customers
 */
@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("[NotificationService] Sending notification: " + message);
    }

    @Override
    public void sendTransactionAlert(String accountNumber, String transactionType, double amount) {
        String alertMessage = String.format(
            "ALERT: %s of Rs. %.2f on account %s completed successfully.",
            transactionType, amount, accountNumber
        );
        System.out.println("[NotificationService] " + alertMessage);
    }
}
```

#### File 9: `src/main/java/com/example/bankaccount/client/BankClient.java` (⭐ Setter Injection Here!)
```java
package com.example.bankaccount.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.bankaccount.model.Account;
import com.example.bankaccount.service.AccountService;
import com.example.bankaccount.service.NotificationService;

/**
 * BankClient class demonstrating DEPENDENCY INJECTION VIA SETTER METHOD
 */
@Component
public class BankClient {

    // Dependencies - NOT injected via constructor
    private AccountService accountService;
    private NotificationService notificationService;

    // Default constructor (no dependencies injected here)
    public BankClient() {
        System.out.println("[BankClient] Default constructor called - No dependencies yet!");
    }

    /**
     * SETTER INJECTION for AccountService
     * The @Autowired annotation tells Spring to inject the dependency via this setter
     */
    @Autowired
    public void setAccountService(AccountService accountService) {
        System.out.println("[BankClient] Setter Injection: AccountService is being injected!");
        this.accountService = accountService;
    }

    /**
     * SETTER INJECTION for NotificationService
     * The @Autowired annotation tells Spring to inject the dependency via this setter
     */
    @Autowired
    public void setNotificationService(NotificationService notificationService) {
        System.out.println("[BankClient] Setter Injection: NotificationService is being injected!");
        this.notificationService = notificationService;
    }

    /**
     * Demonstrates various banking operations using the injected services
     */
    public void performBankingOperations() {
        System.out.println("\n--- Starting Banking Operations ---\n");

        // 1. Create a new account
        System.out.println("STEP 1: Creating a new savings account");
        Account account = accountService.createAccount(
            "ACC-2026-001",
            "Rahul Sharma",
            10000.00,
            "Savings"
        );
        notificationService.sendNotification("Welcome! Your account has been created successfully.");

        // Display account details
        accountService.displayAccountDetails(account);

        // 2. Deposit money
        System.out.println("\nSTEP 2: Depositing Rs. 5000");
        accountService.deposit(account, 5000.00);
        notificationService.sendTransactionAlert(account.getAccountNumber(), "DEPOSIT", 5000.00);

        // 3. Withdraw money
        System.out.println("\nSTEP 3: Withdrawing Rs. 3000");
        if (accountService.withdraw(account, 3000.00)) {
            notificationService.sendTransactionAlert(account.getAccountNumber(), "WITHDRAWAL", 3000.00);
        }

        // 4. Check balance
        System.out.println("\nSTEP 4: Checking current balance");
        accountService.checkBalance(account);

        // 5. Attempt withdrawal with insufficient balance
        System.out.println("\nSTEP 5: Attempting to withdraw Rs. 20000 (Insufficient Balance Test)");
        accountService.withdraw(account, 20000.00);

        // Final account details
        System.out.println("\nFinal Account Status:");
        accountService.displayAccountDetails(account);

        System.out.println("\n--- Banking Operations Completed ---");
    }
}
```

---

## 🚀 How to Run the Application

### Method 1: Using Maven Command Line

**Step 1:** Open Terminal/Command Prompt

**Step 2:** Navigate to project folder
```bash
cd "c:\Users\Avinash\Desktop\JAVA LAbs\Dep Via Setter"
```

**Step 3:** Clean and compile the project
```bash
mvn clean compile
```

**Step 4:** Run the application
```bash
mvn spring-boot:run
```

### Method 2: Using IDE (VS Code / IntelliJ / Eclipse)

**Step 1:** Open the project folder in your IDE

**Step 2:** Right-click on `BankAccountApplication.java`

**Step 3:** Select "Run Java" or "Run as Java Application"

### Method 3: Build JAR and Run

**Step 1:** Build the JAR file
```bash
mvn clean package
```

**Step 2:** Run the JAR file
```bash
java -jar target/bank-account-setter-injection-1.0.0.jar
```

---

## 📺 Expected Output

When you run the application, you will see the following output:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

[BankClient] Default constructor called - No dependencies yet!
[BankClient] Setter Injection: AccountService is being injected!
[BankClient] Setter Injection: NotificationService is being injected!

========================================
DEPENDENCY INJECTION VIA SETTER METHOD
       Bank Account Application
========================================

--- Starting Banking Operations ---

STEP 1: Creating a new savings account
[AccountService] Creating new account...
[AccountService] Account created successfully!
[NotificationService] Sending notification: Welcome! Your account has been created successfully.

--- Account Details ---
Account Number : ACC-2026-001
Account Holder : Rahul Sharma
Account Type   : Savings
Current Balance: Rs. 10000.00
-----------------------

STEP 2: Depositing Rs. 5000
[AccountService] Deposited Rs. 5000.00 to account ACC-2026-001
[AccountService] New Balance: Rs. 15000.00
[NotificationService] ALERT: DEPOSIT of Rs. 5000.00 on account ACC-2026-001 completed successfully.

STEP 3: Withdrawing Rs. 3000
[AccountService] Withdrawn Rs. 3000.00 from account ACC-2026-001
[AccountService] Remaining Balance: Rs. 12000.00
[NotificationService] ALERT: WITHDRAWAL of Rs. 3000.00 on account ACC-2026-001 completed successfully.

STEP 4: Checking current balance
[AccountService] Current Balance for account ACC-2026-001: Rs. 12000.00

STEP 5: Attempting to withdraw Rs. 20000 (Insufficient Balance Test)
[AccountService] Insufficient balance for withdrawal!

Final Account Status:

--- Account Details ---
Account Number : ACC-2026-001
Account Holder : Rahul Sharma
Account Type   : Savings
Current Balance: Rs. 12000.00
-----------------------

--- Banking Operations Completed ---

========================================
        Application Completed
========================================
```

---

## 📚 Key Concepts Explained

### 1. @SpringBootApplication
This annotation marks the main class and enables:
- `@Configuration` - Allows bean definitions
- `@EnableAutoConfiguration` - Auto-configures Spring
- `@ComponentScan` - Scans for components in the package

### 2. @Component
Marks `BankClient` as a Spring-managed bean. Spring will create and manage its lifecycle.

### 3. @Service
Marks `AccountServiceImpl` and `NotificationServiceImpl` as service layer beans.

### 4. @Autowired (on Setter Methods) ⭐
This is the key to **Setter Injection**!
```java
@Autowired
public void setAccountService(AccountService accountService) {
    this.accountService = accountService;
}
```
Spring will:
1. First create the `BankClient` object using default constructor
2. Then call the setter methods to inject dependencies

### 5. How Setter Injection Works (Flow)

```
┌─────────────────────────────────────────────────────────────┐
│                     SPRING CONTAINER                         │
│                                                              │
│  Step 1: Create BankClient using default constructor         │
│          ↓                                                   │
│  [BankClient] Default constructor called - No dependencies!  │
│                                                              │
│  Step 2: Find setter methods with @Autowired                 │
│          ↓                                                   │
│  Step 3: Create AccountServiceImpl bean                      │
│          ↓                                                   │
│  Step 4: Call setAccountService(accountService)              │
│          ↓                                                   │
│  [BankClient] Setter Injection: AccountService is being      │
│               injected!                                      │
│                                                              │
│  Step 5: Create NotificationServiceImpl bean                 │
│          ↓                                                   │
│  Step 6: Call setNotificationService(notificationService)    │
│          ↓                                                   │
│  [BankClient] Setter Injection: NotificationService is being │
│               injected!                                      │
│                                                              │
│  Step 7: BankClient is now fully initialized with            │
│          all dependencies!                                   │
└─────────────────────────────────────────────────────────────┘
```

---

## ❓ MySQL Database - Not Required!

**This project does NOT require MySQL database.**

The application demonstrates Dependency Injection concept using in-memory Java objects. No database connection is needed.

If you want to add database functionality later, you would need to:
1. Add MySQL dependency in `pom.xml`
2. Configure database connection in `application.properties`
3. Create repository classes

---

## 🔄 Setter Injection vs Constructor Injection

| Feature | Setter Injection | Constructor Injection |
|---------|------------------|----------------------|
| When injected | After object creation | During object creation |
| Optional dependencies | ✅ Supported | ❌ Not recommended |
| Immutability | ❌ Dependencies can change | ✅ Dependencies are final |
| Readability | Better for many dependencies | Better for few dependencies |
| Null safety | Dependencies can be null | Dependencies guaranteed |

---

## 🎉 Congratulations!

You have successfully learned and run a Spring Boot application demonstrating **Dependency Injection via Setter Method**!

---

## 📞 Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| `java: command not found` | Install Java JDK and add to PATH |
| `mvn: command not found` | Install Maven and add to PATH |
| `Port 8080 already in use` | This app doesn't use a port (not a web app) |
| `Build failure` | Run `mvn clean` first, then try again |

---

**Author:** Spring Boot Learning Project  
**Last Updated:** January 2026
