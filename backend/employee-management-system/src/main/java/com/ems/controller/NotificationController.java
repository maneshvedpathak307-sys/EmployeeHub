package com.ems.controller;

import com.ems.entity.Notification;
import com.ems.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/admin/notifications")
    public ResponseEntity<Notification> saveNotification(
            @RequestBody Notification notification) {

        return ResponseEntity.ok(notificationService.saveNotification(notification));
    }

    @GetMapping("/employee/notifications/{employeeId}")
    public ResponseEntity<List<Notification>> getNotifications(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                notificationService.getEmployeeNotifications(employeeId));
    }

    @PutMapping("/employee/notifications/read/{id}")
    public ResponseEntity<Notification> markRead(@PathVariable Long id) {

        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    @DeleteMapping("/admin/notifications/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable Long id) {

        notificationService.deleteNotification(id);

        return ResponseEntity.ok("Notification Deleted Successfully");
    }
    
    @GetMapping("/admin/notifications")
    public ResponseEntity<List<Notification>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }
}