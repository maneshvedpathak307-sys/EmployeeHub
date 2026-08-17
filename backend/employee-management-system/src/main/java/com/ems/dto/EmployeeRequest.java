package com.ems.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeRequest {

    private String employeeCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String gender;
    private LocalDate dob;
    private String address;
    private LocalDate joiningDate;

    private Long departmentId;
    private Long designationId;

    private String status;
    private Long userId;
    
    // Login Details
    private String username;
    private String password;
}