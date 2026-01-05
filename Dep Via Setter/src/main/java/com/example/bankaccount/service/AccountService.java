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
