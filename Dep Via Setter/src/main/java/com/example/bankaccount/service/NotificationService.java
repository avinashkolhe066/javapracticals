package com.example.bankaccount.service;

/**
 * Interface for notification services
 */
public interface NotificationService {
    
    void sendNotification(String message);
    
    void sendTransactionAlert(String accountNumber, String transactionType, double amount);
}
