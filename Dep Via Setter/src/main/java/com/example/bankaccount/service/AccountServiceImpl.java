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
