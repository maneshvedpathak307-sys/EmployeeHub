package com.ems.dto;

import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDashboardResponse {

    private Employee employee;

    private long totalAttendance;

    private long totalLeaves;

    private Payroll latestPayroll;

}