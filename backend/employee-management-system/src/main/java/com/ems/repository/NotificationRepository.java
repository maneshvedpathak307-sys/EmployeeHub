package com.ems.repository;

import com.ems.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByEmployeeIdOrEmployeeIsNullOrderByCreatedAtDesc(Long employeeId);

    long countByEmployeeIdAndNotificationReadFalse(Long employeeId);

    @Query("""
            SELECT COUNT(n)
            FROM Notification n
            WHERE (n.employee.id = :employeeId OR n.employee IS NULL)
              AND n.notificationRead = false
            """)
    long countUnreadNotifications(@Param("employeeId") Long employeeId);
}