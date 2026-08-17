package com.ems.service;

import com.ems.entity.Notification;

import java.util.List;

public interface NotificationService {

    Notification saveNotification(Notification notification);

    List<Notification> getEmployeeNotifications(Long employeeId);

    Notification markAsRead(Long id);

    void deleteNotification(Long id);
    
    List<Notification> getAllNotifications();
}