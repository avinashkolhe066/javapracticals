package com.example.bankaccount;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.bankaccount.client.BankClient;

/**
 * Main Application class demonstrating Dependency Injection via Setter Method
 * 
 * In Setter Injection, dependencies are injected through setter methods
 * rather than constructors. This allows for optional dependencies and
 * the ability to change dependencies at runtime.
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
