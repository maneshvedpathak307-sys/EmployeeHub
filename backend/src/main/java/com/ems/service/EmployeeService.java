package com.ems.service;

import com.ems.dto.EmployeeRequest;
import com.ems.entity.Employee;

import java.util.List;


public interface EmployeeService {


    // =====================================================
    // EMPLOYEE MANAGEMENT
    // =====================================================

    List<Employee> getAllEmployees();


    Employee getEmployeeById(Long id);


    Employee addEmployee(EmployeeRequest request);


    Employee updateEmployee(
            Long id,
            Employee employee
    );


    void deleteEmployee(Long id);


    List<Employee> searchEmployee(
            String keyword
    );


    // =====================================================
    // EMPLOYEE PROFILE
    // =====================================================

    Employee updateEmployeeProfile(
            Long id,
            Employee employee
    );


    Employee getEmployeeByUserId(
            Long userId
    );

}