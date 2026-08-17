package com.ems.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDashboardDTO {

    private String employeeName;
    private String attendanceStatus;
    private int leaveBalance;
    private double latestSalary;
    private long unreadNotifications;
    
    

}