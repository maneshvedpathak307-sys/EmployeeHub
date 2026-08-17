package com.ems.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id" , nullable = true )
    private Employee employee;

    private String title;

    @Column(length = 1000)
    private String message;

    @Column(name = "is_read")
    private boolean notificationRead = false;

    private LocalDateTime createdAt = LocalDateTime.now();
}