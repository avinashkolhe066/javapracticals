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
