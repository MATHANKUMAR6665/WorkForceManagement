package com.workforce.workforce_management.employee.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class EmployeeNotificationManager {

    private final NotificationService notificationService;

    public EmployeeNotificationManager(
            @Qualifier("smsNotificationService") NotificationService notificationService1) {

        this.notificationService = notificationService1;
    }
    public void notifyEmployee(String message) {
        notificationService.sendNotification(message);
    }
}