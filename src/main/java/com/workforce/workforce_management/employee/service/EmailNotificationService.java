package com.workforce.workforce_management.employee.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements NotificationService{


    @Override
    public void sendNotification(String message) {
        System.out.println("Email"+ message);
    }
}
