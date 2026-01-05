package com.example.bankaccount.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.bankaccount.model.Account;
import com.example.bankaccount.service.AccountService;
import com.example.bankaccount.service.NotificationService;

/**
 * BankClient class demonstrating DEPENDENCY INJECTION VIA SETTER METHOD
 * 
 * In Setter Injection:
 * - Dependencies are injected through setter methods using @Autowired annotation
 * - The class provides setter methods for each dependency
 * - Spring calls these setter methods after instantiating the bean
 * - This allows for optional dependencies and reconfiguration at runtime
 * 
 * Advantages of Setter Injection:
 * 1. Dependencies can be optional (nullable)
 * 2. Dependencies can be changed after object creation
 * 3. More readable when there are many dependencies
 * 4. Follows JavaBean conventions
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
