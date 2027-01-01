package com.workforce.workforce_management.employee.service;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Sms :"+message);
    }
}
